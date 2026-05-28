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

    public static final DeferredItem<Item> INCOMPLETE_NETHERITE_INGOT = ITEMS.register("incomplete_netherite_ingot",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> INCOMPLETE_SHULKER_SHELL = ITEMS.register("incomplete_shulker_shell",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> INCOMPLETE_SHULKER_SHELL2 = ITEMS.register("incomplete_shulker_shell_2",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> INCOMPLETE_TOTEM = ITEMS.register("incomplete_totem",
            () -> new Item(new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
