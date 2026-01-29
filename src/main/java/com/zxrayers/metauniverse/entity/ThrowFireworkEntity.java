package com.zxrayers.metauniverse.entity;

import com.zxrayers.metauniverse.ModItems.moditems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class ThrowFireworkEntity extends ThrownItemEntity {
    private float life = 0F;
    private float lifeTime = 0F;
    @Nullable
    private LivingEntity shooter;

    public ThrowFireworkEntity(EntityType<? extends ThrowFireworkEntity> entityType, World world){
        super(entityType,world);

    }
    public ThrowFireworkEntity(World world, LivingEntity owner, ItemStack stack){
        super (EntityRegistry.THROW_FIREWORK, owner, world, stack);
        int i = 0;
        FireworksComponent fireworksComponent = stack.get(DataComponentTypes.FIREWORKS);
        if(fireworksComponent != null){
            i += fireworksComponent.flightDuration();
            if (i == 1){ i = 0;}
        }
        this.lifeTime = 20F + i * 8;
        this.setOwner(owner);

    }

    public ThrowFireworkEntity(World world, double x, double y, double z, ItemStack stack){
        super(EntityRegistry.THROW_FIREWORK, x, y, z, world, stack);
    }

    @Override
    protected Item getDefaultItem() {
        return moditems.MOD_WILL_WORK;
    }


    private float SetDamage() {
        float damage = 5.0F;
        List<FireworkExplosionComponent> list = this.getExplosions();
        if(!list.isEmpty()){
            damage = 5.0F + list.size() * 2;
        }
        return damage;
    }




    //碰撞
    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getEntityWorld().isClient() && this.getEntityWorld() instanceof ServerWorld world) {
            this.setExplosions(world);
            this.discard();
        }
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);
        Entity entity = entityHitResult.getEntity();

        if(entity.getEntityWorld() instanceof ServerWorld world) {
            entity.damage(world, this.getDamageSources().thrown(this, this.getOwner()), SetDamage());
            this.setExplosions(world);
            this.discard();
        }
    }

    /**
    *设置爆炸，抛出事件
    *设置爆炸的范围伤害，投掷伤害已在OnEntityHit中部署
     */
    private void setExplosions(ServerWorld world){
        world.sendEntityStatus(this,EntityStatuses.EXPLODE_FIREWORK_CLIENT);
        Vec3d vec3d = this.getEntityPos();
        this.emitGameEvent(GameEvent.EXPLODE,this.getOwner());
        for (LivingEntity livingEntity : this.getEntityWorld().getNonSpectatingEntities(LivingEntity.class, this.getBoundingBox().expand(5.0))){
            if (livingEntity != this.shooter && !(this.squaredDistanceTo(livingEntity) > 25.0)){
                boolean bl = false;

                for (int i = 0; i <= 2; i++){
                    Vec3d vec3d2 = new Vec3d(livingEntity.getX(),livingEntity.getY(),livingEntity.getZ());
                        //判断条件是否为未击中生物
                    HitResult hitResult = this.getEntityWorld()
                            .raycast(new RaycastContext(vec3d, vec3d2, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this));
                    if (hitResult.getType() == HitResult.Type.MISS) {
                        bl = true;
                        break;
                    }
                }

                if (bl) {
                    float RealDamge = SetDamage() * (float)Math.sqrt((5.0 - this.distanceTo(livingEntity)) / 5.0);
                    livingEntity.damage(world, this.getDamageSources().explosion(this, this.getOwner()),RealDamge);
                }
            }
        }

    }

    private List<FireworkExplosionComponent> getExplosions() {
        ItemStack itemStack = this.getStack();
        FireworksComponent fireworksComponent = itemStack.get(DataComponentTypes.FIREWORKS);
        return fireworksComponent != null ? fireworksComponent.explosions() : List.of();
    }




    @Override
    public void tick(){
        super.tick();

        for(int i = 0; i <= 4; i ++){
            this.getEntityWorld().addParticleClient(ParticleTypes.FIREWORK,this.getX(),this.getY(),this.getZ(),0.0,0.0,0.0);
        }
        if(this.life >= this.lifeTime && this.getEntityWorld() instanceof ServerWorld world){
            this.setExplosions(world);
            this.discard();
        }
        this.life += 1F;
    }


    @Override
    public void handleStatus(byte status) {
        if(status == EntityStatuses.EXPLODE_FIREWORK_CLIENT){
            Vec3d vec3d = this.getVelocity();
            this.getEntityWorld().playSound(this, this.getX(),this.getY(),this.getZ(),
                    SoundEvents.ENTITY_FIREWORK_ROCKET_BLAST, SoundCategory.NEUTRAL);
            this.getEntityWorld().addFireworkParticle(this.getX(), this.getY(), this.getZ(), vec3d.x, vec3d.y, vec3d.z,
                    getExplosions());
        }
    }
}



