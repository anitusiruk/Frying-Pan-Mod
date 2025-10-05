package net.anitusiruk.fryingpansmod.recipe;

import com.google.gson.JsonObject;
import net.anitusiruk.fryingpansmod.item.ModItems;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

public class HeavyPanRecipe extends CustomRecipe {
    private final ResourceLocation id;
    private final Ingredient ingredient;
    private final ItemStack result;

    public HeavyPanRecipe(ResourceLocation id, Ingredient ingredient, ItemStack result) {
        super(id, CraftingBookCategory.MISC);
        this.id = id;
        this.ingredient = ingredient;
        this.result = result;
    }

    @Override
    public boolean matches(CraftingContainer inv, Level level) {
        boolean hasPan = false;
        boolean hasIngredient = false;

        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (stack.isEmpty()) continue;

            if (stack.is(ModItems.HEAVY_PAN.get())) {
                if (hasPan) return false;
                hasPan = true;
            } else if (ingredient.test(stack)) {
                if (hasIngredient) return false;
                hasIngredient = true;
            } else {
                return false;
            }
        }

        return hasPan && hasIngredient;
    }

    @Override
    public ItemStack assemble(CraftingContainer inv, RegistryAccess registryAccess) {
        return result.copy();
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingContainer inv) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(inv.getContainerSize(), ItemStack.EMPTY);

        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack s = inv.getItem(i);
            if (s.is(ModItems.HEAVY_PAN.get())) {
                ItemStack pan = s.copy();
                pan.setDamageValue(pan.getDamageValue() + 1);
                if (pan.getDamageValue() < pan.getMaxDamage()) {
                    remaining.set(i, pan);
                }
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
        return new ItemStack(Items.COBBLESTONE);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.HEAVY_PAN_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return RecipeType.CRAFTING;
    }

    @Override
    public boolean isSpecial() {
        return !this.id.equals(new ResourceLocation("fryingpansmod", "heavy_pan_stone"));
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(Ingredient.of(new ItemStack(net.anitusiruk.fryingpansmod.item.ModItems.HEAVY_PAN.get())));
        list.add(Ingredient.of(Items.STONE));

        return list;
    }

    // 🔧 Serializer
    public static class Serializer implements RecipeSerializer<HeavyPanRecipe> {
        public static final Serializer INSTANCE = new Serializer();

        @Override
        public HeavyPanRecipe fromJson(ResourceLocation id, JsonObject json) {
            Ingredient ingredient = Ingredient.fromJson(json.get("ingredient"));
            ItemStack result = ShapedRecipe.itemStackFromJson(json.getAsJsonObject("result"));
            return new HeavyPanRecipe(id, ingredient, result);
        }

        @Override
        public HeavyPanRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            Ingredient ingredient = Ingredient.fromNetwork(buf);
            ItemStack result = buf.readItem();
            return new HeavyPanRecipe(id, ingredient, result);
        }

        @Override
        public void toNetwork(FriendlyByteBuf buf, HeavyPanRecipe recipe) {
            recipe.ingredient.toNetwork(buf);
            buf.writeItem(recipe.result);
        }
    }
}
