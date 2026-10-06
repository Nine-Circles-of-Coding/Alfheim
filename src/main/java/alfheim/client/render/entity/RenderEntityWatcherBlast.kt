package alfheim.client.render.entity

import alexsocol.asjlib.glScalef
import alfheim.api.lib.LibResourceLocations
import alfheim.common.entity.EntityWatcherBlast
import alfheim.common.entity.EnumWatcherType
import net.minecraft.client.renderer.Tessellator
import net.minecraft.client.renderer.entity.Render
import net.minecraft.entity.Entity
import org.lwjgl.opengl.*
import org.lwjgl.opengl.GL11.*

object RenderEntityWatcherBlast: Render() {

	override fun doRender(entity: Entity, x: Double, y: Double, z: Double, wtf: Float, ticks: Float) {
		entity as EntityWatcherBlast
		
		glPushMatrix()
		glTranslated(x, y, z)
		glRotatef(entity.prevRotationYaw + (entity.rotationYaw - entity.prevRotationYaw) * ticks - 90f, 0f, 1f, 0f)
		glRotatef(entity.prevRotationPitch + (entity.rotationPitch - entity.prevRotationPitch) * ticks, 0f, 0f, 1f)
		
		glEnable(GL12.GL_RESCALE_NORMAL)
		glRotatef(45f, 1f, 0f, 0f)
		glScalef(0.0625f)
		glTranslatef(-4f, 0f, 0f)
		glNormal3f(0f, 0f, 1f)

		when (EnumWatcherType.entries[entity.type]) {
			EnumWatcherType.NORMAL -> glColor3d(0.1, 0.1, 1.0)
			EnumWatcherType.FIRE -> glColor3d(1.0, 0.1, 0.1)
			EnumWatcherType.ICE -> glColor3d(0.25, 0.75, 1.0)
		}
		
		bindEntityTexture(entity)
		val tes = Tessellator.instance
		for (i in 0..3) {
			glRotatef(90f, 1f, 0f, 0f)
			tes.startDrawingQuads()
			tes.addVertexWithUV(-8.0, -2.0, 0.0, 0.0, 0.0)
			tes.addVertexWithUV(8.0, -2.0, 0.0, 1.0, 0.0)
			tes.addVertexWithUV(8.0, 2.0, 0.0, 1.0, 1.0)
			tes.addVertexWithUV(-8.0, 2.0, 0.0, 0.0, 1.0)
			tes.draw()
		}

		glColor3f(1f, 1f, 1f)
		glDisable(GL12.GL_RESCALE_NORMAL)
		glPopMatrix()
	}

	override fun getEntityTexture(entity: Entity?) = LibResourceLocations.watcherBlast
}