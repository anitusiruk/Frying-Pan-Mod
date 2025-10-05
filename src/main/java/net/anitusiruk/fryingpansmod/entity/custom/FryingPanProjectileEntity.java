package net.anitusiruk.fryingpansmod.entity.custom;

import net.anitusiruk.fryingpansmod.entity.ModEntityType;
import net.anitusiruk.fryingpansmod.item.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

public class FryingPanProjectileEntity extends AbstractArrow {
    private ItemStack fryingpanItem = new ItemStack(ModItems.FRYING_PAN.get());
    private static final EntityDataAccessor<String> DATA_PAN_TYPE =
            SynchedEntityData.defineId(FryingPanProjectileEntity.class, EntityDataSerializers.STRING);

    private boolean dealtDamage;
    private boolean exploded;
    private boolean breakOnLand = false;
    private boolean landed = false;

    public void setBreakOnLand(boolean value) {
        this.breakOnLand = value;
    }

    public FryingPanProjectileEntity(EntityType<? extends FryingPanProjectileEntity> type, Level level) {
        super(type, level);
    }
    public FryingPanProjectileEntity(Level level, LivingEntity shooter, ItemStack stack, String type) {

        super(ModEntityType.FRYING_PAN.get(), shooter, level);

        this.fryingpanItem = stack.copy();
        this.entityData.set(DATA_PAN_TYPE, type);

    }





    public void tick() {
        if (this.inGroundTime > 4) {
            this.dealtDamage = true;
        }
        if ("flame".equals(getPanType())) {
            for (int i = 0; i < 2; i++) {
                double offsetX = this.random.nextGaussian() * 0.02;
                double offsetY = this.random.nextGaussian() * 0.02;
                double offsetZ = this.random.nextGaussian() * 0.02;
                this.level().addParticle(ParticleTypes.FLAME,
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        offsetX,
                        offsetY,
                        offsetZ);
            }
        }
        if ("frost".equals(getPanType())) {
            for (int i = 0; i < 2; i++) {
                double offsetX = this.random.nextGaussian() * 0.02;
                double offsetY = this.random.nextGaussian() * 0.02;
                double offsetZ = this.random.nextGaussian() * 0.02;
                this.level().addParticle(ParticleTypes.SNOWFLAKE,
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        offsetX,
                        offsetY,
                        offsetZ);
            }
        }



        super.tick();
    }


    public ItemStack getPickupItem() {
        return this.fryingpanItem.copy();

    }


    @Nullable
    protected EntityHitResult findHitEntity(Vec3 pStartVec, Vec3 pEndVec) {
        return this.dealtDamage ? null : super.findHitEntity(pStartVec, pEndVec);
    }

    protected void onHitEntity(EntityHitResult pResult) {
        Entity entity = pResult.getEntity();
        String type = getPanType();
        float f = switch (type) {
            case "heavy" -> 9.0F;
            case "flame", "frost" -> 4.0F;
            case "cosmic" -> 1000000.0F;
            default -> 5.0F;
        };

        Entity entity1 = this.getOwner();
        DamageSource damagesource = this.damageSources().trident(this, (Entity)(entity1 == null ? this : entity1));
        this.dealtDamage = true;
        SoundEvent soundevent = SoundEvents.ANVIL_LAND;
        if (entity.hurt(damagesource, f)) {
            if (entity.getType() == EntityType.ENDERMAN) {
                return;
            }
            if ("flame".equals(getPanType())) {
                entity.setSecondsOnFire(5);
            }
            if ("frost".equals(getPanType())&&entity instanceof LivingEntity living) {
                living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 3));
            }
        }
        if ("cosmic".equals(type) && !exploded) {
            exploded = true;

            if (!this.level().isClientSide) {
                this.level().explode(this, this.getX(), this.getY(), this.getZ(),
                        12.0F, Level.ExplosionInteraction.BLOCK);
            }
            if (!this.level().isClientSide) {
                if (breakOnLand) {
                    this.discard();
                }
            }

            return;
        }

        this.setDeltaMovement(this.getDeltaMovement().multiply(-0.01D, -0.1D, -0.01D));
        float f1 = 1.0F;

        this.playSound(soundevent, f1, 1.0F);
        if (breakOnLand) {
            this.discard();
        }
        landed=true;
    }
    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);

        String type = getPanType();
        if ("cosmic".equals(type) && !exploded) {
            exploded = true;

            if (!this.level().isClientSide) {
                this.level().explode(this, this.getX(), this.getY(), this.getZ(),
                        12.0F, Level.ExplosionInteraction.BLOCK);


            }
        }
        if (breakOnLand) {
            this.discard();
        }
        landed=true;
    }
    public boolean hasLanded(){
        return landed;
    }


    @Override

    protected boolean tryPickup(Player pPlayer) {
        return super.tryPickup(pPlayer) || this.isNoPhysics() && this.ownedBy(pPlayer) && pPlayer.getInventory().add(this.getPickupItem());
    }

    @Override
    protected SoundEvent getDefaultHitGroundSoundEvent() {
        return SoundEvents.ANVIL_LAND;
    }
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_PAN_TYPE, "normal");
    }
    public void playerTouch(Player pEntity) {
        if (this.ownedBy(pEntity) || this.getOwner() == null) {
            super.playerTouch(pEntity);
        }

    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (this.fryingpanItem != null && !this.fryingpanItem.isEmpty())
            tag.put("FryingPan", this.fryingpanItem.save(new CompoundTag()));
        tag.putString("PanType", getPanType());
        tag.putBoolean("BreakOnLand", this.breakOnLand);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("FryingPan", 10)) {
            this.fryingpanItem = ItemStack.of(tag.getCompound("FryingPan"));
        }
        if (tag.contains("PanType", 8)) {
            this.entityData.set(DATA_PAN_TYPE, tag.getString("PanType")); // sync properly
        }
        if (tag.contains("BreakOnLand")) {
            this.breakOnLand = tag.getBoolean("BreakOnLand");
        }
    }

    public void tickDespawn() {
        super.tickDespawn();


    }
    @Override
    public boolean ignoreExplosion() {
        return true;
    }


    protected float getWaterInertia() {
        return 0.99F;
    }

    public boolean shouldRender(double pX, double pY, double pZ) {
        return true;
    }

    @Override
    public boolean isPickable() {
        return !this.isRemoved();
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    public String getPanType() {
        return this.entityData.get(DATA_PAN_TYPE);
    }
}
