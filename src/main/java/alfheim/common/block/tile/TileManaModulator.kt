package alfheim.common.block.tile

import alexsocol.asjlib.I
import alexsocol.asjlib.extendables.block.ASJTile
import alexsocol.asjlib.math.Vector3
import net.minecraft.entity.passive.EntitySheep
import net.minecraft.nbt.NBTTagCompound
import vazkii.botania.api.internal.IManaBurst
import vazkii.botania.api.mana.IManaCollisionGhost
import vazkii.botania.common.entity.EntityManaBurst

class TileManaModulator: ASJTile(), IManaCollisionGhost {

    var color = 0
    var rotation = 0f

    override fun writeCustomNBT(nbt: NBTTagCompound) {
        nbt.setInteger(TAG_COLOR, color)
        nbt.setFloat(TAG_ROTATION, rotation)
    }
    
    override fun readCustomNBT(nbt: NBTTagCompound) {
        color = nbt.getInteger(TAG_COLOR)
        rotation = nbt.getFloat(TAG_ROTATION)
    }

    fun redirect(burst: IManaBurst) {
        burst as EntityManaBurst
        if (burst.isFake) return burst.setDead()
        
        // can't check because of burst speed
//        if (!OrientedBB(6 / 16f, 6 / 16f, 1 / 16f).rotateOY(rotation).translate(xCoord + 0.5, yCoord + 0.5, zCoord + 0.5).intersectsWith(Vector3.fromEntityCenter(burst))) return
        
        if (burst.hasAlreadyCollidedAt(xCoord, yCoord, zCoord)) return
        
        burst.alreadyCollidedAt.lastOrNull()?.let { lastCollision ->
            val (cx, cy, cz) = lastCollision.split(':')
            val prevColor = if (color == 0) 15 else color - 1
            val tile = worldObj.getTileEntity(cx.toInt(), cy.toInt(), cz.toInt()) as? TileManaModulator ?: return@let
            if (tile.color == prevColor) burst.alreadyCollidedAt.remove(lastCollision)
        }
        
        burst.setCollidedAt(xCoord, yCoord, zCoord)
        
        val (x, y, z) = Vector3.fromTileEntityCenter(this)
        burst.setPosition(x, y, z)

        val speed = Vector3(burst.motionX, burst.motionY, burst.motionZ).length()
        val (mx, my, mz) = Vector3.oZ.copy().rotateOY(rotation).mul(speed)
        burst.setMotion(mx, my, mz)
        
        val (r, g, b) = EntitySheep.fleeceColorTable[color]
		burst.color = ((r * 255).I shl 16) or ((g * 255).I shl 8) or (b * 255).I

//        if (ASJUtilities.isServer && !burst.isFake) ASJUtilities.chatLog("Speed up #$color %.3f".format(speed + 0.005))
    }

    override fun isGhost() = true

    companion object {
        const val TAG_COLOR = "color"
        const val TAG_ROTATION = "rotation"
    }
}
