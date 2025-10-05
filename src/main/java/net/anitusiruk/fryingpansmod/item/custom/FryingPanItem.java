package net.anitusiruk.fryingpansmod.item.custom;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.anitusiruk.fryingpansmod.entity.custom.FryingPanProjectileEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
public class FryingPanItem extends TridentItem {
    private final float SHOOT_POWER = 1.5F;
    private final float SHOOT_HEAVY = 1.0F;
    private final float SHOOT_COSMIC = 2.5F;

    private final String panType;
    private final Multimap<Attribute, AttributeModifier> defaultModifiers;
    public FryingPanItem(Properties pProperties, String type){
        super(pProperties);
        panType = type;

        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        if(panType.equals("heavy")){
            builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Tool modifier", 9.0D, AttributeModifier.Operation.ADDITION));
            builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", (double)-3.5F, AttributeModifier.Operation.ADDITION));

        }
        else if (panType.equals("normal")){
            builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Tool modifier", 5.0D, AttributeModifier.Operation.ADDITION));
            builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", (double)-2.8F, AttributeModifier.Operation.ADDITION));

        }
        else if (panType.equals("flame")){
            builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Tool modifier", 4.0D, AttributeModifier.Operation.ADDITION));
            builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", (double)-2.8F, AttributeModifier.Operation.ADDITION));

        }
        else if (panType.equals("frost")){
            builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Tool modifier", 4.0D, AttributeModifier.Operation.ADDITION));
            builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", (double)-2.8F, AttributeModifier.Operation.ADDITION));

        }
        else if (panType.equals("cosmic")){
            builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Tool modifier", 1000000.0D, AttributeModifier.Operation.ADDITION));
            builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", (double)-3.9F, AttributeModifier.Operation.ADDITION));

        }

         this.defaultModifiers = builder.build();

    }
    public boolean canAttackBlock(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer) {
        return !pPlayer.isCreative();
    }

    public UseAnim getUseAnimation(ItemStack pStack) {
        return UseAnim.SPEAR;
    }

    public int getUseDuration(ItemStack pStack) {
        return 72000;
    }
    @Override
    public void releaseUsing(ItemStack pStack, Level pLevel, LivingEntity pEntityLiving, int pTimeLeft) {
        if (pEntityLiving instanceof Player player) {
            int i = this.getUseDuration(pStack) - pTimeLeft;
            if (i >= 10) {
                    if (!pLevel.isClientSide) {
                        if(panType.equals("normal")){
                            ItemStack damagedStack = pStack.copy();
                            damagedStack.hurt(1, player.getRandom(), null);

                            FryingPanProjectileEntity projectile = new FryingPanProjectileEntity(pLevel, player, damagedStack,"normal");
                            projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, SHOOT_POWER, 1.0F);

                            if (!player.getAbilities().instabuild) {
                                player.getInventory().removeItem(pStack);
                            }
                            boolean breaking = pStack.getDamageValue() + 1 >= pStack.getMaxDamage();

                            if (breaking) {
                                projectile.setBreakOnLand(true);
                                pStack.shrink(1);
                            } else {
                                pStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(player.getUsedItemHand()));
                            }

                            pLevel.addFreshEntity(projectile);

                            pLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                                    SoundEvents.TRIDENT_THROW, player.getSoundSource(), 1.0F, 1.0F);

                        }
                        else if (panType.equals("heavy")){
                            ItemStack damagedStack = pStack.copy();
                            damagedStack.hurt(1, player.getRandom(), null);

                            FryingPanProjectileEntity projectile = new FryingPanProjectileEntity(pLevel, player, damagedStack,"heavy");
                            projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, SHOOT_HEAVY, 1.0F);

                            if (!player.getAbilities().instabuild) {
                                player.getInventory().removeItem(pStack);
                            }
                            boolean breaking = pStack.getDamageValue() + 1 >= pStack.getMaxDamage();

                            if (breaking) {
                                projectile.setBreakOnLand(true);
                                pStack.shrink(1);
                            } else {
                                pStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(player.getUsedItemHand()));
                            }

                            pLevel.addFreshEntity(projectile);

                            pLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                                    SoundEvents.TRIDENT_THROW, player.getSoundSource(), 1.0F, 1.0F);

                        }
                        else if (panType.equals("flame")){
                            ItemStack damagedStack = pStack.copy();
                            damagedStack.hurt(1, player.getRandom(), null);

                            FryingPanProjectileEntity projectile = new FryingPanProjectileEntity(pLevel, player, damagedStack,"flame");
                            projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, SHOOT_POWER, 1.0F);

                            if (!player.getAbilities().instabuild) {
                                player.getInventory().removeItem(pStack);
                            }
                            boolean breaking = pStack.getDamageValue() + 1 >= pStack.getMaxDamage();

                            if (breaking) {
                                projectile.setBreakOnLand(true);
                                pStack.shrink(1);
                            } else {
                                pStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(player.getUsedItemHand()));
                            }

                            pLevel.addFreshEntity(projectile);

                            pLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                                    SoundEvents.TRIDENT_THROW, player.getSoundSource(), 1.0F, 1.0F);

                        }
                        else if (panType.equals("frost")){
                            ItemStack damagedStack = pStack.copy();
                            damagedStack.hurt(1, player.getRandom(), null);

                            FryingPanProjectileEntity projectile = new FryingPanProjectileEntity(pLevel, player, damagedStack,"frost");
                            projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, SHOOT_POWER, 1.0F);

                            if (!player.getAbilities().instabuild) {
                                player.getInventory().removeItem(pStack);
                            }
                            boolean breaking = pStack.getDamageValue() + 1 >= pStack.getMaxDamage();

                            if (breaking) {
                                projectile.setBreakOnLand(true);
                                pStack.shrink(1);
                            } else {
                                pStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(player.getUsedItemHand()));
                            }

                            pLevel.addFreshEntity(projectile);

                            pLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                                    SoundEvents.TRIDENT_THROW, player.getSoundSource(), 1.0F, 1.0F);

                        }
                        else if (panType.equals("cosmic")){
                            ItemStack damagedStack = pStack.copy();
                            damagedStack.hurt(1, player.getRandom(), null);

                            FryingPanProjectileEntity projectile = new FryingPanProjectileEntity(pLevel, player, damagedStack,"cosmic");
                            projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, SHOOT_COSMIC, 1.0F);


                            if (!player.getAbilities().instabuild) {
                                player.getInventory().removeItem(pStack);
                            }
                            boolean breaking = pStack.getDamageValue() + 1 >= pStack.getMaxDamage();

                            if (breaking) {
                                projectile.setBreakOnLand(true);
                                pStack.shrink(1);
                            } else {
                                pStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(player.getUsedItemHand()));
                            }

                            pLevel.addFreshEntity(projectile);

                            pLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                                    SoundEvents.TRIDENT_THROW, player.getSoundSource(), 1.0F, 1.0F);

                        }
                    }

                    player.awardStat(Stats.ITEM_USED.get(this));


                }
            }
        }
        public boolean hurtEnemy(ItemStack pStack, LivingEntity pTarget, LivingEntity pAttacker) {
        pStack.hurtAndBreak(1, pAttacker, (p_43414_) -> {
            p_43414_.broadcastBreakEvent(EquipmentSlot.MAINHAND);
        });
            if (this.panType.equals("flame")) {
                pTarget.setSecondsOnFire(5);
            }
            if (this.panType.equals("frost")) {
                pTarget.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 3));
            }
        return true;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        pPlayer.startUsingItem(pHand);
        return InteractionResultHolder.consume(itemstack);

    }
    public boolean mineBlock(ItemStack pStack, Level pLevel, BlockState pState, BlockPos pPos, LivingEntity pEntityLiving) {
        if ((double)pState.getDestroySpeed(pLevel, pPos) != 0.0D) {
            pStack.hurtAndBreak(2, pEntityLiving, (p_43385_) -> {
                p_43385_.broadcastBreakEvent(EquipmentSlot.MAINHAND);
            });
        }

        return true;
    }
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot pEquipmentSlot) {
        return pEquipmentSlot == EquipmentSlot.MAINHAND ? this.defaultModifiers : super.getDefaultAttributeModifiers(pEquipmentSlot);
    }
    @Override
    public boolean isEnchantable(ItemStack stack) {
        return false;
    }
    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return false;
    }

    @Override
    public boolean isBookEnchantable(ItemStack stack, ItemStack book) {
        return false;
    }


}



