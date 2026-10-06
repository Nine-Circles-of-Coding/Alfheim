package alfheim.client.render.entity

import alfheim.api.lib.LibResourceLocations
import alfheim.client.model.entity.ModelEntityWatcher
import alfheim.common.entity.*
import net.minecraft.client.renderer.entity.RenderLiving
import net.minecraft.entity.*
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11.*

object RenderEntityWatcher: RenderLiving(ModelEntityWatcher, 0.5f) {

	override fun getEntityTexture(entity: Entity?): ResourceLocation? {
		entity as EntityWatcher
		
		return when (EnumWatcherType.entries[entity.type]) {
			EnumWatcherType.NORMAL -> LibResourceLocations.watcherNormal
			EnumWatcherType.FIRE   -> LibResourceLocations.watcherFire
			EnumWatcherType.ICE    -> LibResourceLocations.watcherIce
		}
	}

	override fun preRenderCallback(entity: EntityLivingBase, ticks: Float) {
		glTranslatef(0f, 0.5f, 0f)

		glTranslatef(0f, -1.5f, 0f)
		glRotatef(entity.rotationPitch, 1f, 0f, 0f)
		glTranslatef(0f, 1.5f, 0f)
	}
}
