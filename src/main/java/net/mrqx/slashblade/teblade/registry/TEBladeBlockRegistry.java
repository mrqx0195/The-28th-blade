package net.mrqx.slashblade.teblade.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.mrqx.slashblade.teblade.TEBlade;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TEBladeBlockRegistry {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(TEBlade.MODID);
    
    public static final DeferredBlock<Block> RED_ORB_BLOCK = BLOCKS.registerSimpleBlock("red_orb_block", orbBlockProperties(MapColor.COLOR_RED));
    public static final DeferredBlock<Block> GREEN_ORB_BLOCK = BLOCKS.registerSimpleBlock("green_orb_block", orbBlockProperties(MapColor.COLOR_GREEN));
    public static final DeferredBlock<Block> WHITE_ORB_BLOCK = BLOCKS.registerSimpleBlock("white_orb_block", orbBlockProperties(MapColor.QUARTZ));
    
    public static final DeferredItem<BlockItem> RED_ORB_BLOCK_ITEM = TEBladeItemRegistry.ITEMS.registerSimpleBlockItem(RED_ORB_BLOCK);
    public static final DeferredItem<BlockItem> GREEN_ORB_BLOCK_ITEM = TEBladeItemRegistry.ITEMS.registerSimpleBlockItem(GREEN_ORB_BLOCK);
    public static final DeferredItem<BlockItem> WHITE_ORB_BLOCK_ITEM = TEBladeItemRegistry.ITEMS.registerSimpleBlockItem(WHITE_ORB_BLOCK);
    
    public static final DeferredBlock<Block> LARGE_MANDARIN = BLOCKS.registerSimpleBlock("large_mandarin", mandarinBlockProperties());
    public static final DeferredItem<BlockItem> LARGE_MANDARIN_ITEM = TEBladeItemRegistry.ITEMS.registerSimpleBlockItem(LARGE_MANDARIN);
    
    private static BlockBehaviour.Properties orbBlockProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
            .mapColor(mapColor)
            .strength(3.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.AMETHYST);
    }
    
    /**
     * 大桔子是类似西瓜、南瓜的装饰用果实方块：徒手即可破坏并掉落自身，落地手感偏木质。
     */
    private static BlockBehaviour.Properties mandarinBlockProperties() {
        return BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_ORANGE)
            .strength(1.0F)
            .sound(SoundType.WOOD);
    }
}
