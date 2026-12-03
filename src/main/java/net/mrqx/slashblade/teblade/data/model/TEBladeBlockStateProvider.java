package net.mrqx.slashblade.teblade.data.model;

import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.mrqx.slashblade.teblade.TEBlade;
import net.mrqx.slashblade.teblade.registry.TEBladeBlockRegistry;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public final class TEBladeBlockStateProvider extends BlockStateProvider {
    public TEBladeBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, TEBlade.MODID, exFileHelper);
    }
    
    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(TEBladeBlockRegistry.RED_ORB_BLOCK.get());
        simpleBlockWithItem(TEBladeBlockRegistry.GREEN_ORB_BLOCK.get());
        simpleBlockWithItem(TEBladeBlockRegistry.WHITE_ORB_BLOCK.get());
        
        simpleBlockWithItem(TEBladeBlockRegistry.LARGE_MANDARIN.get(), models()
            .cubeBottomTop("large_mandarin", modLoc("block/large_mandarin_side"), modLoc("block/large_mandarin_bottom"), modLoc("block/large_mandarin_top")));
    }
    
    public void simpleBlockWithItem(Block block) {
        simpleBlock(block, cubeAll(block));
        simpleBlockItem(block, cubeAll(block));
    }
}
