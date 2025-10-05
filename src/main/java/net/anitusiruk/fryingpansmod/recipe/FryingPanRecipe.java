package net.anitusiruk.fryingpansmod.recipe;

import com.google.gson.JsonObject;
import net.anitusiruk.fryingpansmod.item.ModItems;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class FryingPanRecipe extends CustomRecipe {
    private final ResourceLocation id;
    private ItemStack cachedResult = ItemStack.EMPTY;
    private ItemStack cachedPan = ItemStack.EMPTY;

    public FryingPanRecipe(ResourceLocation id) {
        super(id,CraftingBookCategory.MISC);
        this.id = id;
    }

    @Override
    public boolean matches(CraftingContainer inv, Level level) {
        ItemStack pan = ItemStack.EMPTY;
        ItemStack food = ItemStack.EMPTY;

        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack s = inv.getItem(i);
            if (s.isEmpty()) continue;

            if (s.getItem()== ModItems.FRYING_PAN.get()) {
                if (!pan.isEmpty()) return false;
                pan = s;
            } else {
                if (!food.isEmpty()) return false;
                food = s;
            }
        }

        if (pan.isEmpty() || food.isEmpty()) return false;
        Optional<? extends Recipe<?>> opt = level.getRecipeManager()
                .getRecipeFor(RecipeType.SMOKING, new SimpleContainer(food), level);

        if (opt.isPresent()) {
            cachedResult = opt.get().getResultItem(level.registryAccess()).copy();
            cachedPan = pan.copy();
            cachedPan.setDamageValue(cachedPan.getDamageValue() + 1);
            if (cachedPan.getDamageValue() >= cachedPan.getMaxDamage()) {
                cachedPan = ItemStack.EMPTY;
            }
            return true;
        }

        cachedResult = ItemStack.EMPTY;
        cachedPan = ItemStack.EMPTY;
        return false;
    }

    @Override
    public ItemStack assemble(CraftingContainer inv, RegistryAccess registryAccess) {
        return cachedResult.copy();
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingContainer inv) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(inv.getContainerSize(), ItemStack.EMPTY);

        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack s = inv.getItem(i);
            if (s.isEmpty()) continue;

            if (s.getItem()==ModItems.FRYING_PAN.get()) {
                remaining.set(i, cachedPan.copy());
            }
        }

        return remaining;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registryAccess) {
        return new ItemStack(Items.COOKED_BEEF);
    }
    @Override
    public boolean isSpecial() {
        return false;
    }


    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.FRYING_PAN_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return RecipeType.CRAFTING;
    }
    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(Ingredient.of(new ItemStack(net.anitusiruk.fryingpansmod.item.ModItems.FRYING_PAN.get())));
        list.add(Ingredient.of(Items.BEEF));

        return list;
    }


    public static class Serializer implements RecipeSerializer<FryingPanRecipe> {
        public static final Serializer INSTANCE = new Serializer();

        @Override
        public FryingPanRecipe fromJson(ResourceLocation id, JsonObject json) {
            return new FryingPanRecipe(id);
        }

        @Override
        public FryingPanRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            return new FryingPanRecipe(id);
        }

        @Override
        public void toNetwork(FriendlyByteBuf buf, FryingPanRecipe recipe) {

        }
    }
}
