package net.anitusiruk.fryingpansmod.item;

import net.anitusiruk.fryingpansmod.FryingPanMod;
import net.anitusiruk.fryingpansmod.item.custom.FryingPanItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FryingPanMod.MOD_ID);
    public static final RegistryObject<Item> TEMPERED_IRON = ITEMS.register("tempered_iron",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<FryingPanItem> FRYING_PAN = ITEMS.register("frying_pan",
            () -> new FryingPanItem(new Item.Properties().durability(70),"normal"));
    public static final RegistryObject<FryingPanItem> HEAVY_PAN = ITEMS.register("heavy_pan",
            () -> new FryingPanItem(new Item.Properties().durability(100), "heavy"));
    public static final RegistryObject<FryingPanItem> FLAME_PAN = ITEMS.register("flame_pan",
            () -> new FryingPanItem(new Item.Properties().durability(70), "flame"));
    public static final RegistryObject<FryingPanItem> FROST_PAN = ITEMS.register("frost_pan",
            () -> new FryingPanItem(new Item.Properties().durability(70), "frost"));
    public static final RegistryObject<FryingPanItem> COSMIC_PAN = ITEMS.register("cosmic_pan",
            () -> new FryingPanItem(new Item.Properties().durability(2), "cosmic"));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
