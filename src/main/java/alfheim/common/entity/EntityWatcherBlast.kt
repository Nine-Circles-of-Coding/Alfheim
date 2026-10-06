package alfheim.common.entity

import alexsocol.asjlib.*
import alfheim.common.core.handler.AlfheimConfigHandler
import alfheim.common.core.handler.SheerColdHandler.cold
import alfheim.common.core.helper.*
import alfheim.common.potion.PotionEternity
import net.minecraft.entity.*
import net.minecraft.entity.projectile.EntityThrowable
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.*
import net.minecraft.world.World

class EntityWatcherBlast: EntityThrowable {

	var type
		get() = dataWatcher.getWatchableObjectInt(2)
		set(value) = dataWatcher.updateObject(2, value)

	constructor(world: World): super(world)
	constructor(world: World, shooter: EntityLivingBase): super(world, shooter)
	
	override fun entityInit() {
		super.entityInit()
		dataWatcher.addObject(2, 0)
	}

	override fun readEntityFromNBT(nbt: NBTTagCompound) {
		super.readEntityFromNBT(nbt)
		type = nbt.getInteger("type")
	}

	override fun writeEntityToNBT(nbt: NBTTagCompound) {
		super.writeEntityToNBT(nbt)
		nbt.setInteger("type", type)
	}
	
	override fun onImpact(mop: MovingObjectPosition?) {
		(mop?.entityHit as? EntityLivingBase)?.let { target ->
			val dmg = thrower?.getEntityAttribute(SharedMonsterAttributes.attackDamage)?.attributeValue?.F ?: 6f
			val src = EntityDamageSourceIndirect("arrow", this, thrower)
			(thrower as? IElementalEntity)?.elements?.forEach(src::setTo)
			
			if (target.attackEntityFrom(src, dmg)) {
				target.addPotionEffect(PotionEffectU(AlfheimConfigHandler.potionIDEternity, 50, PotionEternity.STUN or PotionEternity.IRREMOVABLE))
				
				when (EnumWatcherType.entries[type]) {
					EnumWatcherType.FIRE -> {
						target.setFire(5)
						target.cold = -50f
					}
					EnumWatcherType.ICE -> {
						target.cold = 50f
					}
					else -> Unit
				}
			}
		}
		
		if (!worldObj.isRemote) setDead()
	}

	override fun getGravityVelocity() = 0.01f

	public override fun func_70182_d() = 2.5f // speed

	public override fun func_70183_g() = 0f // wtf ???

	override fun setThrowableHeading(x: Double, y: Double, z: Double, speed: Float, divergence: Float) {
		super.setThrowableHeading(x, y, z, speed, 0f)
	}

	fun shoot(entityThrower: Entity, rotationPitchIn: Float, rotationYawIn: Float, pitchOffset: Float, velocity: Float, inaccuracy: Float) {
		val f = -MathHelper.sin(rotationYawIn * 0.017453292f) * MathHelper.cos(rotationPitchIn * 0.017453292f)
		val f1 = -MathHelper.sin((rotationPitchIn + pitchOffset) * 0.017453292f)
		val f2 = MathHelper.cos(rotationYawIn * 0.017453292f) * MathHelper.cos(rotationPitchIn * 0.017453292f)
		setThrowableHeading(f.D, f1.D, f2.D, velocity, inaccuracy)
		motionX += entityThrower.motionX
		motionZ += entityThrower.motionZ

		if (!entityThrower.onGround) {
			motionY += entityThrower.motionY
		}
	}
}
