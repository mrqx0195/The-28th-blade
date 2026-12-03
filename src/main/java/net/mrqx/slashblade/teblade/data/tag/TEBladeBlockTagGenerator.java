package net.mrqx.slashblade.teblade.data.tag;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.mrqx.slashblade.teblade.TEBlade;
import net.mrqx.slashblade.teblade.registry.TEBladeBlockRegistry;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public final class TEBladeBlockTagGenerator extends BlockTagsProvider {
    public TEBladeBlockTagGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, TEBlade.MODID, existingFileHelper);
    }
    
    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(BlockTags.MINEABLE_WITH_AXE)
            .add(TEBladeBlockRegistry.LARGE_MANDARIN.get());
        
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .add(TEBladeBlockRegistry.RED_ORB_BLOCK.get())
            .add(TEBladeBlockRegistry.GREEN_ORB_BLOCK.get())
            .add(TEBladeBlockRegistry.WHITE_ORB_BLOCK.get());
        
        this.tag(BlockTags.NEEDS_STONE_TOOL)
            .add(TEBladeBlockRegistry.RED_ORB_BLOCK.get())
            .add(TEBladeBlockRegistry.GREEN_ORB_BLOCK.get())
            .add(TEBladeBlockRegistry.WHITE_ORB_BLOCK.get());
    }
}
