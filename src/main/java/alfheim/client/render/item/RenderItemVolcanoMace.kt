package alfheim.client.render.item

import alexsocol.asjlib.*
import alfheim.api.ModInfo
import alfheim.api.lib.LibResourceLocations
import alfheim.client.render.item.RenderEntityItemImmortal.RES_ITEM_GLINT
import alfheim.common.core.handler.AlfheimConfigHandler
import net.minecraft.client.Minecraft
import net.minecraft.item.ItemStack
import net.minecraft.util.ResourceLocation
import net.minecraftforge.client.IItemRenderer
import net.minecraftforge.client.IItemRenderer.ItemRenderType
import net.minecraftforge.client.IItemRenderer.ItemRenderType.*
import net.minecraftforge.client.model.AdvancedModelLoader
import org.lwjgl.opengl.GL11.*

object RenderItemVolcanoMace: IItemRenderer {

	val model = if (AlfheimConfigHandler.minimalGraphics) null else AdvancedModelLoader.loadModel(ResourceLocation(ModInfo.MODID, "model/VolcanoMace.obj"))

	override fun renderItem(type: ItemRenderType, stack: ItemStack, vararg data: Any?) {
		if (model == null) return // renderer won't be registered at all

		glPushMatrix()

		if (type == EQUIPPED_FIRST_PERSON || type == EQUIPPED) {
			glRotatef(135f, 0f, 1f, 0f)
			glTranslated(-0.7, if (type == EQUIPPED) 1.1 else 0.4, -0.25)
			glRotatef(if (type == EQUIPPED_FIRST_PERSON) -5f else -10f, 1f, 0f, 0f)
		}

		if (type == INVENTORY) {
			glRotatef(-45f, 1f, 1f, 1f)
			glTranslatef(0f, -0.25f, 0f)
			glScaled(0.625)
		}
		
		if (type == ENTITY) {
			glTranslatef(0f, 1f, 0f)
		}

		mc.renderEngine.bindTexture(LibResourceLocations.volcanoMace)

		model.renderAll()

		if (stack.hasEffect(0)) {
			mc.renderEngine.bindTexture(RES_ITEM_GLINT)
			glDepthFunc(GL_EQUAL)
			glDisable(GL_LIGHTING)
			glEnable(GL_BLEND)
			glBlendFunc(GL_SRC_COLOR, GL_ONE)
			val f11 = 0.76f
			glColor4f(0.5f * f11, 0.25f * f11, 0.8f * f11, 1f)
			glMatrixMode(GL_TEXTURE)
			glPushMatrix()
			val f12 = 0.125f
			glScalef(f12)
			var f13 = (Minecraft.getSystemTime() % 3000L).F / 3000f * 8f
			glTranslatef(f13, 0f, 0f)
			glRotatef(-50f, 0f, 0f, 1f)
			model.renderAll()
			glPopMatrix()
			glPushMatrix()
			glScalef(f12)
			f13 = (Minecraft.getSystemTime() % 4873L).F / 4873f * 8f
			glTranslatef(-f13, 0f, 0f)
			glRotatef(10f, 0f, 0f, 1f)
			model.renderAll()
			glPopMatrix()
			glMatrixMode(GL_MODELVIEW)
			glDisable(GL_BLEND)
			glEnable(GL_LIGHTING)
			glDepthFunc(GL_LEQUAL)
			glColor4f(1f, 1f, 1f, 1f)
		}

		glPopMatrix()
	}

	override fun handleRenderType(item: ItemStack?, type: ItemRenderType?) = true
	override fun shouldUseRenderHelper(type: ItemRenderType?, item: ItemStack?, helper: IItemRenderer.ItemRendererHelper?) = helper != IItemRenderer.ItemRendererHelper.BLOCK_3D
}
