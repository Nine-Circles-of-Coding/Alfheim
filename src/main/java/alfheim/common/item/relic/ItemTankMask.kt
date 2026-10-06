package alfheim.common.item.relic

import alexsocol.asjlib.*
import alfheim.client.core.handler.CardinalSystemClient
import alfheim.client.core.helper.IconHelper
import alfheim.common.achievement.AlfheimAchievements
import alfheim.common.core.handler.*
import alfheim.common.core.util.*
import alfheim.common.integration.ModdedDimensionsIntegration
import alfheim.common.item.AlfheimItems
import alfheim.common.network.*
import alfheim.common.network.packet.*
import baubles.api.*
import baubles.common.lib.PlayerHandler
import cpw.mods.fml.common.eventhandler.*
import net.minecraft.client.renderer.*
import net.minecraft.client.renderer.texture.*
import net.minecraft.entity.*
import net.minecraft.entity.player.*
import net.minecraft.item.ItemStack
import net.minecraft.potion.Potion
import net.minecraft.server.MinecraftServer
import net.minecraft.util.*
import net.minecraft.world.World
import net.minecraftforge.client.event.RenderPlayerEvent
import net.minecraftforge.event.entity.living.*
import org.dimdev.dimdoors.config.DDProperties
import org.dimdev.dimdoors.core.DDTeleporter
import org.dimdev.dimdoors.world.LimboProvider
import org.lwjgl.opengl.GL11.*
import vazkii.botania.api.item.IBaubleRender
import vazkii.botania.api.mana.*
import vazkii.botania.common.core.helper.ItemNBTHelper.*
import vazkii.botania.common.item.relic.ItemRelicBauble
import kotlin.math.*

class ItemTankMask: ItemRelicBauble("TankMask"), IBaubleRender, IManaUsingItem {
	
	lateinit var jojocon: IIcon
	
	init {
		creativeTab = AlfheimTab
	}
	
	override fun getBaubleType(stack: ItemStack) = BaubleType.AMULET
	
	override fun onItemRightClick(stack: ItemStack, world: World?, player: EntityPlayer): ItemStack {
		if (!player.isSneaking) return stack
		setBoolean(stack, TAG_ACTIVATED, !getBoolean(stack, TAG_ACTIVATED, false))
		return stack
	}
	
	override fun onUpdate(stack: ItemStack, world: World, entity: Entity?, slotID: Int, inHand: Boolean) {
		super.onUpdate(stack, world, entity, slotID, inHand)
		setInt(stack, TAG_POSSESSION, 0)
		if (entity !is EntityPlayer || stack.cooldown <= 0) return
		
		if (entity.capabilities.isCreativeMode)
			stack.cooldown = 0
		else if (ManaItemHandler.requestManaExact(stack, entity, 1, world.isRemote))
			stack.cooldown--
	}
	
	override fun onWornTick(stack: ItemStack, player: EntityLivingBase) {
		if (player.worldObj.isRemote || player !is EntityPlayer) return
		
		val baubles = PlayerHandler.getPlayerBaubles(player)
		val inSlot: ItemStack? = baubles[0]
		
		// Multibauble exploit fix
		if (inSlot?.item !is ItemTankMask) return
		
		setInt(stack, TAG_POSSESSION, getInt(stack, TAG_POSSESSION, 0) + 1)
		player.addPotionEffect(PotionEffectU(Potion.damageBoost.id, 20, 4))
		player.addPotionEffect(PotionEffectU(Potion.resistance.id, 20, 4))
		val time = getInt(stack, TAG_POSSESSION, 1)
		player.addPotionEffect(PotionEffectU(AlfheimConfigHandler.potionIDPossession, time))
		if (time >= 1200 && time % 20 == 0) player.attackEntityFrom(DamageSourceSpell.possession, (time - 1200) / 400f)
		
		if (time >= 3600) {
			(inSlot.item as IBauble).onUnequipped(inSlot, player)
			val copy = inSlot.copy()
			baubles[0] = null
			
			copy.cooldown = MAX_COOLDOWN * 3
			player.triggerAchievement(AlfheimAchievements.outstander)
			
			player.removePotionEffect(Potion.damageBoost.id)
			player.removePotionEffect(Potion.resistance.id)
			
			if (!player.inventory.addItemStackToInventory(copy))
				player.dropPlayerItemWithRandomChoice(copy, true)
		}
	}
	
	override fun onEquipped(stack: ItemStack, entity: EntityLivingBase) {
		if (entity.worldObj.isRemote) return
		setInt(stack, TAG_POSSESSION, 0)
		stack.cooldown = MAX_COOLDOWN
		entity.addPotionEffect(PotionEffectU(AlfheimConfigHandler.potionIDPossession, 2))
	}
	
	override fun onUnequipped(stack: ItemStack, entity: EntityLivingBase) {
		//if (entity.worldObj.isRemote) return;
		setInt(stack, TAG_POSSESSION, 0)
		if (entity.isPotionActive(AlfheimConfigHandler.potionIDPossession)) entity.removePotionEffect(AlfheimConfigHandler.potionIDPossession)
	}
	
	override fun canEquip(stack: ItemStack?, player: EntityLivingBase?) = false
	
	override fun canUnequip(stack: ItemStack?, player: EntityLivingBase?) = getInt(stack, TAG_POSSESSION, 0) < 1800
	
	override fun addInformation(stack: ItemStack, player: EntityPlayer?, list: MutableList<Any?>, adv: Boolean) {
		if (stack.displayName.lowercase().trim() == "kono dio da") list.also {
			it.add("${EnumChatFormatting.DARK_RED}${EnumChatFormatting.BOLD}${EnumChatFormatting.UNDERLINE}SONO CHI NO SADAME")
			it.add("")
		}
		super.addInformation(stack, player, list, adv)
	}
	
	override fun addHiddenTooltip(stack: ItemStack, player: EntityPlayer?, list: MutableList<Any?>, advTT: Boolean) {
		super.addHiddenTooltip(stack, player, list, advTT)
		val e = if (stack.cooldown > 0) EnumChatFormatting.DARK_GRAY else if (getBoolean(stack, TAG_ACTIVATED, false)) EnumChatFormatting.GREEN else EnumChatFormatting.DARK_RED
		list.add("")
		list.add("$e${StatCollector.translateToLocal("$unlocalizedName.${if (getBoolean(stack, TAG_ACTIVATED, false)) "" else "in"}active")}")
	}
	
	override fun onPlayerBaubleRender(stack: ItemStack, e: RenderPlayerEvent, type: IBaubleRender.RenderType) {
		if (type != IBaubleRender.RenderType.HEAD) return
		mc.renderEngine.bindTexture(TextureMap.locationItemsTexture)
		val stone = stack.displayName.lowercase().trim() == "kono dio da"
		val icon = if (stone) jojocon else itemIcon
		glPushMatrix()
		
		glTranslated(0.0, (if (e.entityPlayer !== mc.thePlayer) 1.68 else 0.0) - e.entityPlayer.defaultEyeHeight + if (e.entityPlayer.isSneaking) 0.0625 else 0.0, 0.0)
		glRotated(90.0, 0.0, 1.0, 0.0)
		glRotated(180.0, 1.0, 0.0, 0.0)
		glTranslated(-0.25 * 7.75 / 7 + if (stone) 0.1 / 6 else 0.0, -1 / 6.5, -0.2 * 8 / 7)
		glScaled(0.5 * 7.75 / 7)
		
		ItemRenderer.renderItemIn2D(Tessellator.instance, icon.maxU, icon.minV, icon.minU, icon.maxV, icon.iconWidth, icon.iconHeight, 1f / 16f)
		
		//glEnable(GL_CULL_FACE)
		glPopMatrix()
	}
	
	override fun usesMana(stack: ItemStack) = stack.cooldown > 0
	
	override fun registerIcons(reg: IIconRegister) {
		itemIcon = IconHelper.forItem(reg, this)
		jojocon = IconHelper.forItem(reg, this, "Stone")
	}
	
	override fun getIconIndex(stack: ItemStack) =
		if (stack.displayName.lowercase().trim() == "kono dio da") jojocon else super.getIconIndex(stack)!!
	
	override fun getIcon(stack: ItemStack, pass: Int) = getIconIndex(stack)
	
	companion object {
		
		const val MAX_CORRUPTION = 5
		
		const val TAG_POSSESSION = "possession"
		const val TAG_ACTIVATED = "activated"
		const val MAX_COOLDOWN = 12000
		
		val limboIDs by lazy { listOfNotNull(AlfheimConfigHandler.dimensionIDHelheim, ModdedDimensionsIntegration.limboID) }
		
		var EntityPlayer.limboCounter
			get() = if (worldObj.isRemote) CardinalSystemClient.PlayerSegmentClient.limbo else CardinalSystem.forPlayer(this).limbo
			set(value) =
				if (this is EntityPlayerMP) {
					CardinalSystem.forPlayer(this).limbo = value
					NetworkService.sendTo(Message1d(M1d.LIMBO, value.D), this)
				} else {
					CardinalSystemClient.PlayerSegmentClient.limbo = value
				}
		
		init {
			eventForge()
		}
		
		@SubscribeEvent(priority = EventPriority.LOWEST)
		fun onEntityDeath(e: LivingDeathEvent) {
			val player = e.entityLiving as? EntityPlayer ?: return
			val baubles = PlayerHandler.getPlayerBaubles(player)
			
			val amulet = baubles[0]
			if (e.source.damageType == DamageSourceSpell.possession.damageType) {
				player.limboCounter = MAX_CORRUPTION
				
				if (amulet?.item === AlfheimItems.mask) {
					(amulet.item as IBauble).onUnequipped(amulet, player)
					if (!player.inventory.addItemStackToInventory(amulet.copy()))
						player.dropPlayerItemWithRandomChoice(amulet.copy(), false)
					
					baubles[0] = null
				}
				
				return
			}
			
			if (amulet?.item === AlfheimItems.mask) ++player.limboCounter
			
			if (player.isPotionActive(AlfheimConfigHandler.potionIDLeftFlame))
				return
			
			if (canBeSaved(player)) {
				if (amulet != null) {
					(amulet.item as IBauble).onUnequipped(amulet, player)
					
					if (!player.inventory.addItemStackToInventory(amulet.copy()))
						player.dropPlayerItemWithRandomChoice(amulet.copy(), false)
				}
				
				val slot = ASJUtilities.getSlotWithItem(AlfheimItems.mask, player.inventory)
				baubles[0] = player.inventory[slot]!!.copy()
				player.inventory[slot] = null
				e.isCanceled = true
				val h = max(0f, min(max(player.health, player.maxHealth / 4f), player.maxHealth))
				player.health = h
			}
		}
		
		@SubscribeEvent
		fun onEntityUpdate(e: LivingEvent.LivingUpdateEvent) {
			val player = e.entityLiving as? EntityPlayerMP ?: return
			
			if (!player.capabilities.isCreativeMode && player.isEntityAlive && player.ticksExisted % 20 == 0 && player.limboCounter >= MAX_CORRUPTION && player.dimension !in limboIDs) {
				if (ModdedDimensionsIntegration.limboID != null && player.rng.nextBoolean()) {
					DDTeleporter.teleportEntity(player, LimboProvider.getLimboSkySpawn(player, DDProperties.instance()), false)
				} else {
					sendToHelheim(player)
					CardinalSystem.CommonSystem.loseHearts(player, 1)
				}
			}
			
			if (!player.hasAchievement(AlfheimAchievements.outstander)) return
			
			player.getActivePotionEffect(Potion.damageBoost.id)?.let { if (it.amplifier == 0) it.duration = max(it.duration, 20) } ?: player.addPotionEffect(PotionEffectU(Potion.damageBoost.id, 20))
			player.getActivePotionEffect(Potion.resistance.id)?.let { if (it.amplifier == 0) it.duration = max(it.duration, 20) } ?: player.addPotionEffect(PotionEffectU(Potion.resistance.id, 20))
		}
		
		fun sendToHelheim(player: EntityPlayer) {
			val (x, y, z) = MinecraftServer.getServer().worldServerForDimension(AlfheimConfigHandler.dimensionIDHelheim).provider.randomizedSpawnPoint
			ASJUtilities.sendToDimensionWithoutPortal(player, AlfheimConfigHandler.dimensionIDHelheim, x + 0.5, y + 0.5, z + 0.5)
		}
		
		fun canBeSaved(player: EntityPlayer): Boolean {
			if (ASJUtilities.getAmount(player.inventory, ItemStack(AlfheimItems.mask)) > 1) return false
			
			val slot = ASJUtilities.getSlotWithItem(AlfheimItems.mask, player.inventory)
			if (slot == -1) return false
			val mask = player.inventory[slot] ?: return false
			
			if (!getBoolean(mask, TAG_ACTIVATED, false) || mask.cooldown > 0) return false
			
			val amulet = PlayerHandler.getPlayerBaubles(player)[0]
			if (amulet?.item === AlfheimItems.mask) return false
			
			if ((amulet?.item as? IBauble)?.canUnequip(amulet, player) == false) return false
			
			return true
		}
	}
}