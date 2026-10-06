package alfheim.client.model.block

import net.minecraft.client.model.ModelBase
import net.minecraft.client.model.ModelRenderer

/**
 * ModelManaModulator - AlexSocol
 * Created using Tabula 4.1.1
 */
object ModelManaModulator : ModelBase() {
    
    var Glass: ModelRenderer
    var FrameTop: ModelRenderer
    var FrameBottom: ModelRenderer
    var FrameRight: ModelRenderer
    var FrameLeft: ModelRenderer
    var GemTop: ModelRenderer
    var GemBottom: ModelRenderer
    var GemLeft: ModelRenderer
    var GemRight: ModelRenderer
    var GemTopRight: ModelRenderer
    var GemTopLeft: ModelRenderer
    var GemBottomRight: ModelRenderer
    var GemBottomLeft: ModelRenderer

    init {
        textureWidth = 32
        textureHeight = 16
        GemBottomLeft = ModelRenderer(this, 18, 7)
        GemBottomLeft.addBox(-7.0f, -1.0f, -1.5f, 2, 2, 3, 0.0f)
        setRotateAngle(GemBottomLeft, 0.0f, 0.0f, -2.3561945f)
        FrameRight = ModelRenderer(this, 0, 0)
        FrameRight.addBox(-4.0f, 4.0f, -1.0f, 8, 2, 2, 0.0f)
        setRotateAngle(FrameRight, 0.0f, 0.0f, 1.5707964f)
        GemRight = ModelRenderer(this, 18, 1)
        GemRight.addBox(-5.0f, -5.0f, -1.5f, 3, 3, 3, 0.0f)
        setRotateAngle(GemRight, 0.0f, 0.0f, -0.7853982f)
        FrameBottom = ModelRenderer(this, 0, 0)
        FrameBottom.addBox(-4.0f, 4.0f, -1.0f, 8, 2, 2, 0.0f)
        FrameLeft = ModelRenderer(this, 0, 0)
        FrameLeft.addBox(-4.0f, -6.0f, -1.0f, 8, 2, 2, 0.0f)
        setRotateAngle(FrameLeft, 0.0f, 0.0f, 1.5707964f)
        GemTopRight = ModelRenderer(this, 18, 7)
        GemTopRight.addBox(-7.0f, -1.0f, -1.5f, 2, 2, 3, 0.0f)
        setRotateAngle(GemTopRight, 0.0f, 0.0f, 0.7853982f)
        GemTop = ModelRenderer(this, 18, 1)
        GemTop.addBox(-5.0f, -5.0f, -1.5f, 3, 3, 3, 0.0f)
        setRotateAngle(GemTop, 0.0f, 0.0f, 0.7853982f)
        Glass = ModelRenderer(this, 0, 4)
        Glass.addBox(-4.0f, -4.0f, -0.5f, 8, 8, 1, 0.0f)
        FrameTop = ModelRenderer(this, 0, 0)
        FrameTop.addBox(-4.0f, -6.0f, -1.0f, 8, 2, 2, 0.0f)
        GemLeft = ModelRenderer(this, 18, 1)
        GemLeft.addBox(-5.0f, -5.0f, -1.5f, 3, 3, 3, 0.0f)
        setRotateAngle(GemLeft, 0.0f, 0.0f, 2.3561945f)
        GemBottomRight = ModelRenderer(this, 18, 7)
        GemBottomRight.addBox(-7.0f, -1.0f, -1.5f, 2, 2, 3, 0.0f)
        setRotateAngle(GemBottomRight, 0.0f, 0.0f, -0.7853982f)
        GemBottom = ModelRenderer(this, 18, 1)
        GemBottom.addBox(-5.0f, -5.0f, -1.5f, 3, 3, 3, 0.0f)
        setRotateAngle(GemBottom, 0.0f, 0.0f, -2.3561945f)
        GemTopLeft = ModelRenderer(this, 18, 7)
        GemTopLeft.addBox(-7.0f, -1.0f, -1.5f, 2, 2, 3, 0.0f)
        setRotateAngle(GemTopLeft, 0.0f, 0.0f, 2.3561945f)
    }

    private const val f5 = 0.0625f
    
    fun renderFrame() {
        GemBottomLeft.render(f5)
        FrameRight.render(f5)
        GemRight.render(f5)
        FrameBottom.render(f5)
        FrameLeft.render(f5)
        GemTopRight.render(f5)
        GemTop.render(f5)
        FrameTop.render(f5)
        GemLeft.render(f5)
        GemBottomRight.render(f5)
        GemBottom.render(f5)
        GemTopLeft.render(f5)
    }
    
    fun renderGlass() {
        Glass.render(f5)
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
