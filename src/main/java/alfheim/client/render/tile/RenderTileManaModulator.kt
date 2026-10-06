package alfheim.client.render.tile

import alexsocol.asjlib.mc
import alexsocol.asjlib.render.ASJRenderHelper
import alfheim.api.lib.LibResourceLocations
import alfheim.client.model.block.ModelManaModulator
import alfheim.common.block.tile.TileManaModulator
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.entity.passive.EntitySheep
import net.minecraft.tileentity.TileEntity
import org.lwjgl.opengl.GL11.*
import vazkii.botania.client.core.handler.ClientTickHandler
import kotlin.math.sin

object RenderTileManaModulator: TileEntitySpecialRenderer() {

	override fun renderTileEntityAt(tile: TileEntity?, x: Double, y: Double, z: Double, ticks: Float) {
		tile as TileManaModulator
		
		glPushMatrix()
		glTranslated(x + 0.5, y + 0.5 + sin(ClientTickHandler.total * 0.05) * 0.05, z + 0.5)
		glRotatef(tile.rotation, 0f, 1f, 0f)
		mc.renderEngine.bindTexture(LibResourceLocations.manaModulator)
		ModelManaModulator.renderFrame()
		
		ASJRenderHelper.setBlend()
		val (r, g, b) = EntitySheep.fleeceColorTable[tile.color]
		glColor4f(r, g, b, 1f)
		ModelManaModulator.renderGlass()
		glColor4f(1f, 1f, 1f, 1f)
		ASJRenderHelper.discard()
		
		glPopMatrix()
	}
}