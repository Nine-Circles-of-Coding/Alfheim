package alfheim.common.block.mana

import alexsocol.asjlib.ItemNBTHelper
import alexsocol.asjlib.spawn
import alfheim.api.lib.LibRenderIDs
import alfheim.common.block.base.BlockContainerMod
import alfheim.common.block.tile.TileManaModulator
import net.minecraft.block.Block
import net.minecraft.block.material.Material
import net.minecraft.client.renderer.texture.IIconRegister
import net.minecraft.entity.EntityLivingBase
import net.minecraft.entity.item.EntityItem
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.ItemStack
import net.minecraft.util.MovingObjectPosition
import net.minecraft.world.World
import vazkii.botania.api.internal.IManaBurst
import vazkii.botania.api.mana.IManaTrigger
import vazkii.botania.common.block.ModBlocks

class BlockManaModulator: BlockContainerMod(Material.iron), IManaTrigger {

	init {
		val f = 1/16f
		setBlockBounds(f, f, f, 1 - f, 1 - f, 1 - f)
		setBlockName("ManaModulator")
		setLightOpacity(0)
		setHardness(5f)
		setResistance(10f)
		setStepSound(soundTypeGlass)
	}

	override fun onBlockPlacedBy(world: World, x: Int, y: Int, z: Int, placer: EntityLivingBase?, stack: ItemStack) {
		val tile = world.getTileEntity(x, y, z) as? TileManaModulator ?: return
		tile.readCustomNBT(ItemNBTHelper.getNBT(stack))
	}

	override fun breakBlock(world: World, x: Int, y: Int, z: Int, block: Block, meta: Int) {
		val tile = world.getTileEntity(x, y, z) as? TileManaModulator ?: return
		val stack = ItemStack(block)
		tile.writeCustomNBT(ItemNBTHelper.getNBT(stack))
		EntityItem(world, x + 0.5, y + 0.5, z + 0.5, stack).spawn()
		
		super.breakBlock(world, x, y, z, block, meta)
	}

	override fun onBurstCollision(burst: IManaBurst, world: World, x: Int, y: Int, z: Int) {
		val tile = world.getTileEntity(x, y, z) as? TileManaModulator ?: return
		tile.redirect(burst)
	}

	override fun getPickBlock(target: MovingObjectPosition?, world: World, x: Int, y: Int, z: Int, player: EntityPlayer?): ItemStack? {
		val result = super.getPickBlock(target, world, x, y, z, player)
		
		val tile = world.getTileEntity(x, y, z) as? TileManaModulator ?: return result
		tile.writeCustomNBT(ItemNBTHelper.getNBT(result))
		
		return result
	}
	
	override fun getDrops(world: World, x: Int, y: Int, z: Int, metadata: Int, fortune: Int) = ArrayList<ItemStack>()
	override fun registerBlockIcons(reg: IIconRegister) = Unit
	override fun getIcon(side: Int, meta: Int) = ModBlocks.manaGlass.getIcon(side, 0)!!
	override fun createNewTileEntity(world: World?, meta: Int) = TileManaModulator()
	override fun isOpaqueCube() = false
	override fun renderAsNormalBlock() = false
	override fun getRenderType() = LibRenderIDs.idManaModulator
}
