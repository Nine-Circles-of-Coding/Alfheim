package alfheim.common.entity

import alexsocol.asjlib.*
import alexsocol.asjlib.math.Vector3
import alfheim.api.ModInfo
import alfheim.api.entity.IAlfheimMob
import alfheim.common.block.AlfheimBlocks
import alfheim.common.core.handler.AlfheimConfigHandler
import alfheim.common.core.helper.*
import net.minecraft.entity.*
import net.minecraft.entity.monster.EntityMob
import net.minecraft.init.*
import net.minecraft.item.ItemStack
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.*
import net.minecraft.world.World
import vazkii.botania.common.Botania
import java.util.*

class EntityWatcher(world: World?): EntityMob(world), IAlfheimMob, IElementalEntity {

	/** Random offset used in floating behavior  */
	private var heightOffset = 0.5f
	/** ticks until heightOffset is randomized  */
	private var heightOffsetUpdateTime = 0
	/** No idea what this does and why is it needed */
	
	var type
		get() = dataWatcher.getWatchableObjectInt(2)
		set(value) = dataWatcher.updateObject(2, value)
	
	var angleBig = 0f
	var angleBigIncrement = 0
	var angleBigTarget = 0f
	var angleSmall = 0f
	var angleSmallIncrement = 0
	var angleSmallTarget = 0f

	init {
		experienceValue = 10
	}

	override fun entityInit() {
		super.entityInit()
		dataWatcher.addObject(2, 0)
	}
	
	override fun applyEntityAttributes() {
		super.applyEntityAttributes()
		getEntityAttribute(SharedMonsterAttributes.attackDamage).baseValue = 6.0
	}

	override fun getLivingSound() = "${ModInfo.MODID}:watcher.idle"
	override fun getHurtSound()   = "${ModInfo.MODID}:watcher.hurt"
	override fun getDeathSound()  = "${ModInfo.MODID}:watcher.death"

	override fun readEntityFromNBT(nbt: NBTTagCompound) {
		super.readEntityFromNBT(nbt)
		type = nbt.getInteger("type")
	}

	override fun writeEntityToNBT(nbt: NBTTagCompound) {
		super.writeEntityToNBT(nbt)
		nbt.setInteger("type", type)
	}

	override fun getCanSpawnHere(): Boolean {
		if (!super.getCanSpawnHere()) return false
		if (worldObj.provider.dimensionId.let { it == -1 || it == AlfheimConfigHandler.dimensionIDNiflheim }) return true
		
		val (i, j, k) = Vector3.fromEntity(this).mf()
		return worldObj.getBlock(i, j - 1, k) === Blocks.stone
	}

	override fun isValidLightLevel() = if (worldObj.provider.dimensionId.let { it == -1 || it == AlfheimConfigHandler.dimensionIDNiflheim }) true else super.isValidLightLevel()

	override fun onSpawnWithEgg(data: IEntityLivingData?): IEntityLivingData? {
		type = when (worldObj.provider.dimensionId) {
			-1                                       -> EnumWatcherType.FIRE
			AlfheimConfigHandler.dimensionIDNiflheim -> EnumWatcherType.ICE
			else                                     -> EnumWatcherType.NORMAL
		}.ordinal
		
		return super.onSpawnWithEgg(data)
	}

	override fun onLivingUpdate() {
		renderYawOffset = rotationYaw
		
		if (!worldObj.isRemote) {
			--heightOffsetUpdateTime

			if (heightOffsetUpdateTime <= 0) {
				heightOffsetUpdateTime = 100
				heightOffset = 0.5f + rand.nextGaussian().toFloat() * 3f
			}

			val target = getEntityToAttack()
			if (target != null) {
				if (target.posY + target.eyeHeight > posY + eyeHeight + heightOffset) motionY += (0.3 - motionY) * 0.3
				ASJUtilities.faceEntity(this, target, 360f, 360f)
			}
		} else {
			if (angleBig != angleBigTarget)
				angleBig += angleBigIncrement
			else {
				angleBigIncrement = 0
				
				if (rand.nextInt(100) == 0) {
					angleBigTarget = 45f * ASJUtilities.randInBounds(-8, 8, rand)
					angleBigIncrement = ((angleBigTarget - angleBig) / 45).I
				}
			} 
			
			if (angleSmall != angleSmallTarget)
				angleSmall += angleSmallIncrement
			else {
				angleSmallIncrement = 0
				
				if (rand.nextInt(100) == 0) {
					angleSmallTarget = 45f * ASJUtilities.randInBounds(-8, 8, rand)
					angleSmallIncrement = ((angleSmallTarget - angleSmall) / 45).I
				}
			} 
			
			// #### PARTICLES

			val v = Vector3()
			val l = lookVec
			val look = Vector3()
			val p = Vector3.fromEntity(this).add(0, 1, 0)
			val (r, g, b) = when (EnumWatcherType.entries[type]) {
				EnumWatcherType.NORMAL -> Vector3(0.1 , 0.85, 0.1 )
				EnumWatcherType.FIRE   -> Vector3(0.85, 0.25, 0.1 )
				EnumWatcherType.ICE    -> Vector3(0.1 , 0.1 , 0.85)
			}.F

			for (i in 1..36) {
				v.set(0.0, 0.5, 0.0)
				v.rotate(i * 10.0, Vector3.oZ).rotate(rotationPitch, Vector3.oX).rotate(-rotationYaw, Vector3.oY)
				v.add(look.set(l).mul(-0.25)).add(p)
				Botania.proxy.wispFX(worldObj, v.x, v.y, v.z, r, g, b, 0.1f, 0f, 0.1f)
			}
		}

		if (!onGround && motionY < 0.0)
			motionY *= 0.6

		super.onLivingUpdate()
	}

	override fun attackEntity(target: Entity, distance: Float) {
		if (distance < 2f && target.boundingBox.maxY > boundingBox.minY && target.boundingBox.minY < boundingBox.maxY) {
			hasAttacked = true
			attackEntityAsMob(target)
		} else if (distance < 30f && attackTime <= 0) {
			attackTime = if (distance < 15f) 100 else convertRange(distance, 15f, 30f, 100, 200).I
			
			playSoundAtEntity("${ModInfo.MODID}:watcher.shot", 1f, 1f)
			EntityWatcherBlast(worldObj, this).apply { type = this@EntityWatcher.type }.spawn()

			hasAttacked = true
		}
	}

	override fun fall(distance: Float) = Unit

	override fun getDropItem() = when (EnumWatcherType.entries[type]) {
		EnumWatcherType.NORMAL -> Blocks.diamond_ore.toItem()
		EnumWatcherType.FIRE -> Blocks.quartz_ore.toItem()
		EnumWatcherType.ICE -> AlfheimBlocks.niflheimBlock.toItem()
	}
	
	fun getDropMeta() = when (EnumWatcherType.entries[type]) {
		EnumWatcherType.NORMAL -> 0
		EnumWatcherType.FIRE -> 0
		EnumWatcherType.ICE -> 2
	}

	override fun dropFewItems(byPlayer: Boolean, looting: Int) {
		if (!byPlayer) return
		
		entityDropItem(ItemStack(dropItem, rand.nextInt(2 + looting), 0), 0f)
	}

	override val elements: EnumSet<ElementalDamage> get() = EnumSet.of(when (EnumWatcherType.entries[type]) {
		EnumWatcherType.NORMAL -> ElementalDamage.EARTH
		EnumWatcherType.FIRE   -> ElementalDamage.FIRE
		EnumWatcherType.ICE    -> ElementalDamage.ICE
	})

	override fun getCommandSenderName() = StatCollector.translateToLocal("entity.${EntityList.getEntityString(this)}${when (EnumWatcherType.entries[type]) {
		EnumWatcherType.NORMAL -> ""
		EnumWatcherType.FIRE -> ".fire"
		EnumWatcherType.ICE -> ".ice"
	}}.name")!!

	override fun getPickedResult(target: MovingObjectPosition?) = super<IAlfheimMob>.getPickedResult(target)
}

enum class EnumWatcherType {
	NORMAL, FIRE, ICE
}		