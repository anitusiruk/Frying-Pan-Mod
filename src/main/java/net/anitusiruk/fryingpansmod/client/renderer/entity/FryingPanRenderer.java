package net.anitusiruk.fryingpansmod.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.anitusiruk.fryingpansmod.FryingPanMod;
import net.anitusiruk.fryingpansmod.entity.custom.FryingPanProjectileEntity;
import net.anitusiruk.fryingpansmod.item.ModItems;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class FryingPanRenderer extends EntityRenderer<FryingPanProjectileEntity> {
    private final ItemRenderer itemRenderer;

    public FryingPanRenderer(EntityRendererProvider.Context context) {
        super(context);
        itemRenderer = context.getItemRenderer();
    }

    @Override

    public void render(FryingPanProjectileEntity entity, float entityYaw, float partialTicks,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        // Get velocity
        Vec3 motion = entity.getDeltaMovement();
        double vx = motion.x;
        double vy = motion.y;
        double vz = motion.z;

        if (Math.abs(vx) < 1e-6 && Math.abs(vy) < 1e-6 && Math.abs(vz) < 1e-6) {
            // Fallback to normal yaw/pitch
            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entity.yRotO, entity.getYRot()) - 90.0F));
            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTicks, entity.xRotO, entity.getXRot()) + 90.0F));
        } else {
            float yaw = (float) Math.toDegrees(Math.atan2(vx, vz));
            float pitch = (float) Math.toDegrees(Math.atan2(vy, Math.sqrt(vx * vx + vz * vz)));

            // Face direction of motion
            poseStack.mulPose(Axis.YP.rotationDegrees(yaw));
            poseStack.mulPose(Axis.XP.rotationDegrees(-pitch));


            // EXTRA: roll the pan so its "corner" leads the flight
            // 45° roll = top-left corner forward. Flip sign if wrong corner.
            poseStack.mulPose(Axis.XP.rotationDegrees(135.0F));
            poseStack.mulPose(Axis.YP.rotationDegrees(-90.0F));
        }

        if(!entity.hasLanded()) {
            float spin = (entity.tickCount + partialTicks) * (-20.0F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(spin));
        }

        // optional scale tweak
        poseStack.scale(2.0F, 2.0F, 2.0F);

        ItemStack stack;
        if ("heavy".equals(entity.getPanType())) {
            stack = new ItemStack(ModItems.HEAVY_PAN.get());
            poseStack.scale(1.4F, 1.4F, 1.4F);
        }
        else if("flame".equals(entity.getPanType())){
            stack = new ItemStack(ModItems.FLAME_PAN.get());
        }
        else if("frost".equals(entity.getPanType())){
            stack = new ItemStack(ModItems.FROST_PAN.get());
        }
        else if("cosmic".equals(entity.getPanType())){
            stack = new ItemStack(ModItems.COSMIC_PAN.get());
            poseStack.scale(15.0F, 15.0F, 15.0F);
        }
        else {
            stack = new ItemStack(ModItems.FRYING_PAN.get());
        }
        if (!stack.isEmpty()) {
            this.itemRenderer.renderStatic(stack,
                    ItemDisplayContext.GROUND, packedLight, OverlayTexture.NO_OVERLAY,
                    poseStack, buffer, entity.level(), 0);
        }


        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }



    @Override
    public ResourceLocation getTextureLocation(FryingPanProjectileEntity entity) {
        // Not really used because we render the item model directly
        return InventoryMenu.BLOCK_ATLAS;
    }
}
