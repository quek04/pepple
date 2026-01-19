package quek.pepple.data.assets;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import quek.pepple.Pepple;
import quek.pepple.registry.ModItems;

public class ModItemModels extends ItemModelProvider {

    public ModItemModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Pepple.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.STONE_PEBBLE.get());
        basicItem(ModItems.ANDESITE_PEBBLE.get());
        basicItem(ModItems.DIORITE_PEBBLE.get());
        basicItem(ModItems.GRANITE_PEBBLE.get());
    }
}
