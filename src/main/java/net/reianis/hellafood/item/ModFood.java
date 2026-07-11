package net.reianis.hellafood.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.reianis.hellafood.HellaFood;

public class ModFood {
    public static final DeferredRegister.Items HEHEFOOD = DeferredRegister.createItems(HellaFood.MOD_ID);

    public static final DeferredItem<Item> BEAR = HEHEFOOD.register("raw_bear",
            () -> new Item(new Item.Properties()
                    .food(HellaFoodProperties.RAW_COMMON_MEAT)));
    public static final DeferredItem<Item> COOKED_BEAR = HEHEFOOD.register("cooked_bear",
            () -> new Item(new Item.Properties()
                    .food(HellaFoodProperties.COOKED_COMMON_MEAT)));

    public static final DeferredItem<Item> FOX = HEHEFOOD.register("raw_fox",
            () -> new Item(new Item.Properties()
                    .food(HellaFoodProperties.RAW_COMMON_MEAT)));
    public static final DeferredItem<Item> COOKED_FOX = HEHEFOOD.register("cooked_fox",
            () -> new Item(new Item.Properties()
                    .food(HellaFoodProperties.COOKED_COMMON_MEAT)));



    public static void register(IEventBus eventBus) {
        HEHEFOOD.register(eventBus);
    }
}
