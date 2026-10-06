package alfheim.client.render.tile

import alexsocol.asjlib.F
import alexsocol.asjlib.mc
import alexsocol.asjlib.render.ASJRenderHelper
import alfheim.api.lib.LibResourceLocations
import alfheim.client.model.block.ModelYggFlower
import alfheim.common.block.tile.TileYggFlower
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity
import org.lwjgl.opengl.GL11.*
import kotlin.math.sin

object RenderTileYggFlower: TileEntitySpecialRenderer() {
	
	override fun renderTileEntityAt(tile: TileEntity, x: Double, y: Double, z: Double, ticks: Float) {
		glPushMatrix()
		ASJRenderHelper.setBlend()
		ASJRenderHelper.setGlow()
		ASJRenderHelper.setTwoside()
		
		glTranslated(x + 0.5, y + 0.5, z + 0.99)
		glRotatef(90f, 1f, 0f, 0f)
		mc.renderEngine.bindTexture(LibResourceLocations.yggFlower)
		ModelYggFlower.renderFlower()

		if ((tile as? TileYggFlower)?.hasFruit == true) {
			val progress = (sin((tile.worldObj.totalWorldTime % 40 + ticks) / 40 * 2 * Math.PI.F) + 1f) / 2f
			val r = 0.85f + 0.15f * progress
			val g = 1f - 0.15f * progress
			glColor4f(r, g, 0f, 1f)
			ModelYggFlower.renderFruit()
			glColor4f(1f, 1f, 1f, 1f)
		}
		
		ASJRenderHelper.discard()
		glPopMatrix()
	}
}
