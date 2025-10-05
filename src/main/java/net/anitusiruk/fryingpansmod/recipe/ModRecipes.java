package net.anitusiruk.fryingpansmod.recipe;

import net.anitusiruk.fryingpansmod.FryingPanMod;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, FryingPanMod.MOD_ID);

    public static final RegistryObject<RecipeSerializer<FryingPanRecipe>> FRYING_PAN_SERIALIZER =
            SERIALIZERS.register("frying_pan", () -> FryingPanRecipe.Serializer.INSTANCE);

    public static final RegistryObject<RecipeSerializer<FrostPanRecipe>> FROST_PAN_SERIALIZER =
            SERIALIZERS.register("frost_pan", () -> FrostPanRecipe.Serializer.INSTANCE);

    public static final RegistryObject<RecipeSerializer<FlamePanRecipe>> FLAME_PAN_SERIALIZER =
            SERIALIZERS.register("flame_pan", () -> FlamePanRecipe.Serializer.INSTANCE);

    public static final RegistryObject<RecipeSerializer<HeavyPanRecipe>> HEAVY_PAN_SERIALIZER =
            SERIALIZERS.register("heavy_pan", () -> HeavyPanRecipe.Serializer.INSTANCE);

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}
