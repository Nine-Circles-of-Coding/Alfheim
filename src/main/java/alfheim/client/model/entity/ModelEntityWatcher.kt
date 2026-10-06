package alfheim.client.model.entity

import alexsocol.asjlib.D
import alexsocol.asjlib.F
import alexsocol.asjlib.mc
import alfheim.common.entity.EntityWatcher
import net.minecraft.client.model.*
import net.minecraft.entity.Entity
import kotlin.math.sign

/**
 * ModelEntityWatcher - AlexSocol
 * Created using Tabula 4.1.1
 */
object ModelEntityWatcher: ModelBase() {

	var Core: ModelRenderer
	var Frame1: ModelRenderer
	var Frame2: ModelRenderer
	var Frame3: ModelRenderer
	var Frame4: ModelRenderer
	var SpikesBigRoot: ModelRenderer
	var SpikesSmallRoot: ModelRenderer
	var Backplate: ModelRenderer
	var SpikeBigTopBase: ModelRenderer
	var SpikeBigTopMid: ModelRenderer
	var SpikeBigTopEnd: ModelRenderer
	var SpikeBigLeftBase: ModelRenderer
	var SpikeBigLeftMid: ModelRenderer
	var SpikeBigLeftEnd: ModelRenderer
	var SpikeBigRightBase: ModelRenderer
	var SpikeBigRightMid: ModelRenderer
	var SpikeBigRightEnd: ModelRenderer
	var SpikeBigBottomBase: ModelRenderer
	var SpikeBigBottomMid: ModelRenderer
	var SpikeBigBottomEnd: ModelRenderer
	var SpikeSmallTopLeftBase: ModelRenderer
	var SpikeSmallTopLeftEnd: ModelRenderer
	var SpikeSmallTopRightBase: ModelRenderer
	var SpikeSmallTopRightEnd: ModelRenderer
	var SpikeSmallBottomLeftBase: ModelRenderer
	var SpikeSmallBottomLeftEnd: ModelRenderer
	var SpikeSmallBottomRightBase: ModelRenderer
	var SpikeSmallBottomRightEnd: ModelRenderer

	init {
		textureWidth = 32
		textureHeight = 32
		Backplate = ModelRenderer(this, 8, 12)
		Backplate.setRotationPoint(0.0f, 0.0f, 0.0f)
		Backplate.addBox(-2.5f, -2.5f, 2.0f, 5, 5, 2, 0.0f)
		SpikeBigTopEnd = ModelRenderer(this, 0, 17)
		SpikeBigTopEnd.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigTopEnd.addBox(-0.5f, -14.5f, -0.5f, 1, 4, 1, 0.0f)
		SpikeBigBottomBase = ModelRenderer(this, 0, 6)
		SpikeBigBottomBase.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigBottomBase.addBox(-1.5f, -7.5f, -1.5f, 3, 3, 3, 0.0f)
		setRotateAngle(SpikeBigBottomBase, 0.0f, 0.0f, 3.1415927f)
		Frame4 = ModelRenderer(this, 0, 0)
		Frame4.setRotationPoint(0.0f, 0.0f, 0.0f)
		Frame4.addBox(-3.0f, 2.0f, 0.0f, 6, 1, 1, 0.0f)
		setRotateAngle(Frame4, 0.0f, 0.0f, -2.3561945f)
		SpikeSmallTopRightBase = ModelRenderer(this, 9, 2)
		SpikeSmallTopRightBase.setRotationPoint(0.0f, 0.0f, -1.5f)
		SpikeSmallTopRightBase.addBox(-1.0f, -4.5f, -1.0f, 2, 3, 2, 0.0f)
		setRotateAngle(SpikeSmallTopRightBase, 0.0f, 0.0f, -0.7853982f)
		Frame2 = ModelRenderer(this, 0, 0)
		Frame2.setRotationPoint(0.0f, 0.0f, 0.0f)
		Frame2.addBox(-2.0f, 2.0f, 0.0f, 4, 1, 1, 0.0f)
		setRotateAngle(Frame2, 0.0f, 0.0f, -0.7853982f)
		SpikeSmallTopLeftBase = ModelRenderer(this, 9, 2)
		SpikeSmallTopLeftBase.setRotationPoint(0.0f, 0.0f, -1.5f)
		SpikeSmallTopLeftBase.addBox(-1.0f, -4.5f, -1.0f, 2, 3, 2, 0.0f)
		setRotateAngle(SpikeSmallTopLeftBase, 0.0f, 0.0f, 0.7853982f)
		SpikeBigLeftBase = ModelRenderer(this, 0, 6)
		SpikeBigLeftBase.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigLeftBase.addBox(-1.5f, -7.5f, -1.5f, 3, 3, 3, 0.0f)
		setRotateAngle(SpikeBigLeftBase, 0.0f, 0.0f, 1.5707964f)
		Frame1 = ModelRenderer(this, 0, 0)
		Frame1.setRotationPoint(0.0f, 0.0f, 0.0f)
		Frame1.addBox(-3.0f, 2.0f, 0.0f, 6, 1, 1, 0.0f)
		setRotateAngle(Frame1, 0.0f, 0.0f, 0.7853982f)
		SpikeBigTopMid = ModelRenderer(this, 0, 12)
		SpikeBigTopMid.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigTopMid.addBox(-1.0f, -10.5f, -1.0f, 2, 3, 2, 0.0f)
		SpikeSmallTopRightEnd = ModelRenderer(this, 12, 7)
		SpikeSmallTopRightEnd.setRotationPoint(0.0f, 0.0f, -1.5f)
		SpikeSmallTopRightEnd.addBox(-0.5f, -6.5f, -0.5f, 1, 2, 1, 0.0f)
		setRotateAngle(SpikeSmallTopRightEnd, 0.0f, 0.0f, -0.7853982f)
		SpikeSmallBottomLeftBase = ModelRenderer(this, 9, 2)
		SpikeSmallBottomLeftBase.setRotationPoint(0.0f, 0.0f, -1.5f)
		SpikeSmallBottomLeftBase.addBox(-1.0f, -4.5f, -1.0f, 2, 3, 2, 0.0f)
		setRotateAngle(SpikeSmallBottomLeftBase, 0.0f, 0.0f, 2.3561945f)
		SpikeBigRightMid = ModelRenderer(this, 0, 12)
		SpikeBigRightMid.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigRightMid.addBox(-1.0f, -10.5f, -1.0f, 2, 3, 2, 0.0f)
		setRotateAngle(SpikeBigRightMid, 0.0f, 0.0f, -1.5707964f)
		SpikeSmallBottomRightEnd = ModelRenderer(this, 12, 7)
		SpikeSmallBottomRightEnd.setRotationPoint(0.0f, 0.0f, -1.5f)
		SpikeSmallBottomRightEnd.addBox(-0.5f, -6.5f, -0.5f, 1, 2, 1, 0.0f)
		setRotateAngle(SpikeSmallBottomRightEnd, 0.0f, 0.0f, -2.3561945f)
		SpikeBigLeftMid = ModelRenderer(this, 0, 12)
		SpikeBigLeftMid.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigLeftMid.addBox(-1.0f, -10.5f, -1.0f, 2, 3, 2, 0.0f)
		setRotateAngle(SpikeBigLeftMid, 0.0f, 0.0f, 1.5707964f)
		SpikeBigBottomMid = ModelRenderer(this, 0, 12)
		SpikeBigBottomMid.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigBottomMid.addBox(-1.0f, -10.5f, -1.0f, 2, 3, 2, 0.0f)
		setRotateAngle(SpikeBigBottomMid, 0.0f, 0.0f, 3.1415927f)
		SpikeSmallTopLeftEnd = ModelRenderer(this, 12, 7)
		SpikeSmallTopLeftEnd.setRotationPoint(0.0f, 0.0f, -1.5f)
		SpikeSmallTopLeftEnd.addBox(-0.5f, -6.5f, -0.5f, 1, 2, 1, 0.0f)
		setRotateAngle(SpikeSmallTopLeftEnd, 0.0f, 0.0f, 0.7853982f)
		SpikeBigBottomEnd = ModelRenderer(this, 0, 17)
		SpikeBigBottomEnd.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigBottomEnd.addBox(-0.5f, -14.5f, -0.5f, 1, 4, 1, 0.0f)
		setRotateAngle(SpikeBigBottomEnd, 0.0f, 0.0f, 3.1415927f)
		SpikeBigRightBase = ModelRenderer(this, 0, 6)
		SpikeBigRightBase.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigRightBase.addBox(-1.5f, -7.5f, -1.5f, 3, 3, 3, 0.0f)
		setRotateAngle(SpikeBigRightBase, 0.0f, 0.0f, -1.5707964f)
		SpikeSmallBottomLeftEnd = ModelRenderer(this, 12, 7)
		SpikeSmallBottomLeftEnd.setRotationPoint(0.0f, 0.0f, -1.5f)
		SpikeSmallBottomLeftEnd.addBox(-0.5f, -6.5f, -0.5f, 1, 2, 1, 0.0f)
		setRotateAngle(SpikeSmallBottomLeftEnd, 0.0f, 0.0f, 2.3561945f)
		SpikesSmallRoot = ModelRenderer(this, 0, 0)
		SpikesSmallRoot.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikesSmallRoot.addBox(0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f)
		SpikeSmallBottomRightBase = ModelRenderer(this, 9, 2)
		SpikeSmallBottomRightBase.setRotationPoint(0.0f, 0.0f, -1.5f)
		SpikeSmallBottomRightBase.addBox(-1.0f, -4.5f, -1.0f, 2, 3, 2, 0.0f)
		setRotateAngle(SpikeSmallBottomRightBase, 0.0f, 0.0f, -2.3561945f)
		SpikeBigTopBase = ModelRenderer(this, 0, 6)
		SpikeBigTopBase.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigTopBase.addBox(-1.5f, -7.5f, -1.5f, 3, 3, 3, 0.0f)
		SpikeBigLeftEnd = ModelRenderer(this, 0, 17)
		SpikeBigLeftEnd.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigLeftEnd.addBox(-0.5f, -14.5f, -0.5f, 1, 4, 1, 0.0f)
		setRotateAngle(SpikeBigLeftEnd, 0.0f, 0.0f, 1.5707964f)
		SpikeBigRightEnd = ModelRenderer(this, 0, 17)
		SpikeBigRightEnd.setRotationPoint(0.0f, 0.0f, 0.0f)
		SpikeBigRightEnd.addBox(-0.5f, -14.5f, -0.5f, 1, 4, 1, 0.0f)
		setRotateAngle(SpikeBigRightEnd, 0.0f, 0.0f, -1.5707964f)
		Frame3 = ModelRenderer(this, 0, 0)
		Frame3.setRotationPoint(0.0f, 0.0f, 0.0f)
		Frame3.addBox(-2.0f, 2.0f, 0.0f, 4, 1, 1, 0.0f)
		setRotateAngle(Frame3, 0.0f, 0.0f, 2.3561945f)
		SpikesBigRoot = ModelRenderer(this, 0, 0)
		SpikesBigRoot.setRotationPoint(0.0f, 0.0f, 1.5f)
		SpikesBigRoot.addBox(0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f)
		Core = ModelRenderer(this, 0, 2)
		Core.setRotationPoint(0.0f, 0.0f, 0.0f)
		Core.addBox(-1.0f, -1.0f, -1.0f, 2, 2, 2, 0.0f)
		SpikesBigRoot.addChild(SpikeBigTopEnd)
		SpikesBigRoot.addChild(SpikeBigBottomBase)
		SpikesSmallRoot.addChild(SpikeSmallTopRightBase)
		SpikesSmallRoot.addChild(SpikeSmallTopLeftBase)
		SpikesBigRoot.addChild(SpikeBigLeftBase)
		SpikesBigRoot.addChild(SpikeBigTopMid)
		SpikesSmallRoot.addChild(SpikeSmallTopRightEnd)
		SpikesSmallRoot.addChild(SpikeSmallBottomLeftBase)
		SpikesBigRoot.addChild(SpikeBigRightMid)
		SpikesSmallRoot.addChild(SpikeSmallBottomRightEnd)
		SpikesBigRoot.addChild(SpikeBigLeftMid)
		SpikesBigRoot.addChild(SpikeBigBottomMid)
		SpikesSmallRoot.addChild(SpikeSmallTopLeftEnd)
		SpikesBigRoot.addChild(SpikeBigBottomEnd)
		SpikesBigRoot.addChild(SpikeBigRightBase)
		SpikesSmallRoot.addChild(SpikeSmallBottomLeftEnd)
		SpikesSmallRoot.addChild(SpikeSmallBottomRightBase)
		SpikesBigRoot.addChild(SpikeBigTopBase)
		SpikesBigRoot.addChild(SpikeBigLeftEnd)
		SpikesBigRoot.addChild(SpikeBigRightEnd)
	}

	override fun render(entity: Entity?, f: Float, f1: Float, f2: Float, f3: Float, f4: Float, f5: Float) {
		entity as EntityWatcher
		
		SpikesBigRoot.rotateAngleZ = Math.toRadians(entity.angleBig + mc.timer.renderPartialTicks * sign(entity.angleBigIncrement.D)).F
		SpikesSmallRoot.rotateAngleZ = Math.toRadians(entity.angleSmall.D + mc.timer.renderPartialTicks * sign(entity.angleSmallIncrement.D)).F
		
		Core.render(f5)
		Frame1.render(f5)
		Frame2.render(f5)
		Frame3.render(f5)
		Frame4.render(f5)
		SpikesSmallRoot.render(f5)
		SpikesBigRoot.render(f5)
		Backplate.render(f5)
	}

	/**
	 * This is a helper function from Tabula to set the rotation of model parts
	 */
	fun setRotateAngle(modelRenderer: ModelRenderer, x: Float, y: Float, z: Float) {
		modelRenderer.rotateAngleX = x
		modelRenderer.rotateAngleY = y
		modelRenderer.rotateAngleZ = z
	}
}
