package quek.pepple.registry;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import quek.pepple.Pepple;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Pepple.MODID);

    public static final DeferredItem<Item> STONE_PEBBLE = ITEMS.register("stone_pebble", () -> new ItemNameBlockItem(ModBlocks.STONE_PEBBLES.get(), new Item.Properties()));
    public static final DeferredItem<Item> ANDESITE_PEBBLE = ITEMS.register("andesite_pebble", () -> new ItemNameBlockItem(ModBlocks.ANDESITE_PEBBLES.get(), new Item.Properties()));
    public static final DeferredItem<Item> DIORITE_PEBBLE = ITEMS.register("diorite_pebble", () -> new ItemNameBlockItem(ModBlocks.DIORITE_PEBBLES.get(), new Item.Properties()));
    public static final DeferredItem<Item> GRANITE_PEBBLE = ITEMS.register("granite_pebble", () -> new ItemNameBlockItem(ModBlocks.GRANITE_PEBBLES.get(), new Item.Properties()));
}
