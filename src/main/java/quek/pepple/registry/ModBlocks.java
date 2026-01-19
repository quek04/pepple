package quek.pepple.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import quek.pepple.Pepple;
import quek.pepple.block.PebblesBlock;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Pepple.MODID);

    public static final DeferredBlock<Block> STONE_PEBBLES = BLOCKS.register("stone_pebble", () -> new PebblesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instabreak().pushReaction(PushReaction.DESTROY).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> ANDESITE_PEBBLES = BLOCKS.register("andesite_pebble", () -> new PebblesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instabreak().pushReaction(PushReaction.DESTROY).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> DIORITE_PEBBLES = BLOCKS.register("diorite_pebble", () -> new PebblesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).instabreak().pushReaction(PushReaction.DESTROY).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> GRANITE_PEBBLES = BLOCKS.register("granite_pebble", () -> new PebblesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).instabreak().pushReaction(PushReaction.DESTROY).noOcclusion().noCollission()));
}
