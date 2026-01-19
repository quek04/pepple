package quek.pepple;

import com.mojang.logging.LogUtils;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;
import quek.pepple.data.assets.ModItemModels;
import quek.pepple.data.assets.ModLang;
import quek.pepple.registry.ModBlocks;
import quek.pepple.registry.ModItems;

@Mod(Pepple.MODID)
public class Pepple {
    public static final String MODID = "pepple";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Pepple(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::gatherData);
        modEventBus.addListener(this::addModItemsToCreativeTab);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();

        generator.addProvider(event.includeClient(), new ModLang(output));
        generator.addProvider(event.includeClient(), new ModItemModels(output, helper));
    }

    private void addModItemsToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.NATURAL_BLOCKS)) {
            ModItems.ITEMS.getEntries().forEach(item -> event.accept(item.get()));
        }
    }
}