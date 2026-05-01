package net.mocraft.new_recipes.item;

import net.minecraft.world.item.Item;
import net.mocraft.new_recipes.NewRecipes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NewRecipes.MODID);

    public static final DeferredItem<Item> INCOMPLETE_BUDDING_AMETHYST = ITEMS.register("incomplete_budding_amethyst",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
