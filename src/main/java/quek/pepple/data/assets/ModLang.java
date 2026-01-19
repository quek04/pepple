package quek.pepple.data.assets;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import quek.pepple.Pepple;
import quek.pepple.registry.ModBlocks;
import quek.pepple.registry.ModItems;

public class ModLang extends LanguageProvider {

    public ModLang(PackOutput output) {
        super(output, Pepple.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addBlock(ModBlocks.STONE_PEBBLES, "Stone Pebbles");
        addBlock(ModBlocks.ANDESITE_PEBBLES, "Andesite Pebbles");
        addBlock(ModBlocks.DIORITE_PEBBLES, "Diorite Pebbles");
        addBlock(ModBlocks.GRANITE_PEBBLES, "Granite Pebbles");

        addItem(ModItems.STONE_PEBBLE, "Stone Pebble");
        addItem(ModItems.ANDESITE_PEBBLE, "Andesite Pebble");
        addItem(ModItems.DIORITE_PEBBLE, "Diorite Pebble");
        addItem(ModItems.GRANITE_PEBBLE, "Granite Pebble");
    }
}
