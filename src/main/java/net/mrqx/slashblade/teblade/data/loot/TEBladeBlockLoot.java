package net.mrqx.slashblade.teblade.data.loot;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.mrqx.slashblade.teblade.registry.TEBladeBlockRegistry;

import java.util.List;
import java.util.Set;

public final class TEBladeBlockLoot extends BlockLootSubProvider {
    public TEBladeBlockLoot(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }
    
    @Override
    protected void generate() {
        modBlocks().forEach(this::dropSelf);
    }
    
    @Override
    protected Iterable<Block> getKnownBlocks() {
        return modBlocks();
    }
    
    private static List<Block> modBlocks() {
        return List.of(
            TEBladeBlockRegistry.LARGE_MANDARIN.get(),
            TEBladeBlockRegistry.RED_ORB_BLOCK.get(),
            TEBladeBlockRegistry.GREEN_ORB_BLOCK.get(),
            TEBladeBlockRegistry.WHITE_ORB_BLOCK.get()
        );
    }
}
