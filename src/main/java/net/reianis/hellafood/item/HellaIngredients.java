package net.reianis.hellafood.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.reianis.hellafood.HellaFood;

public class HellaIngredients {
    public static final DeferredRegister.Items HEHEINGREDIENT = DeferredRegister.createItems(HellaFood.MOD_ID);

    public static final DeferredItem<Item> SALT = HEHEINGREDIENT.register("salt",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PEPPER = HEHEINGREDIENT.register("pepper",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        HEHEINGREDIENT.register(eventBus);
    }
}
