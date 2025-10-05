package net.anitusiruk.fryingpansmod.entity;

import net.anitusiruk.fryingpansmod.FryingPanMod;
import net.anitusiruk.fryingpansmod.entity.custom.FryingPanProjectileEntity;
import net.anitusiruk.fryingpansmod.item.custom.FryingPanItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntityType {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, FryingPanMod.MOD_ID);

    public static final RegistryObject<EntityType<FryingPanProjectileEntity>> FRYING_PAN = ENTITIES.register("frying_pan",
            () -> EntityType.Builder.<FryingPanProjectileEntity>of(FryingPanProjectileEntity::new, MobCategory.MISC).sized(0.5F, 0.5f).clientTrackingRange(4).updateInterval(20).build(new ResourceLocation(FryingPanMod.MOD_ID, "frying_pan").toString()));
    public static final RegistryObject<EntityType<FryingPanProjectileEntity>> COSMIC_PAN = ENTITIES.register("cosmic_pan",
            () -> EntityType.Builder.<FryingPanProjectileEntity>of(FryingPanProjectileEntity::new, MobCategory.MISC).sized(5.0F, 5.0f).clientTrackingRange(4).updateInterval(20).build(new ResourceLocation(FryingPanMod.MOD_ID, "cosmic_pan").toString()));




    public static void register(IEventBus eventBus){
        ENTITIES.register(eventBus);
    }
}
