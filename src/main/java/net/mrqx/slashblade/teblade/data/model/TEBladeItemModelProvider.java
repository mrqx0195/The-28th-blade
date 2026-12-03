package net.mrqx.slashblade.teblade.data.model;

import net.minecraft.data.PackOutput;
import net.mrqx.slashblade.teblade.TEBlade;
import net.mrqx.slashblade.teblade.registry.TEBladeItemRegistry;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public final class TEBladeItemModelProvider extends ItemModelProvider {
    public TEBladeItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, TEBlade.MODID, existingFileHelper);
    }
    
    @Override
    protected void registerModels() {
        basicItem(TEBladeItemRegistry.MANDARIN.get());
        
        basicItem(TEBladeItemRegistry.RED_ORB_FRAGMENT.get());
        basicItem(TEBladeItemRegistry.GREEN_ORB_FRAGMENT.get());
        basicItem(TEBladeItemRegistry.BLUE_ORB_FRAGMENT.get());
        basicItem(TEBladeItemRegistry.PURPLE_ORB_FRAGMENT.get());
        
        basicItem(TEBladeItemRegistry.RED_ORB.get());
        basicItem(TEBladeItemRegistry.GREEN_ORB.get());
        basicItem(TEBladeItemRegistry.WHITE_ORB.get());
        basicItem(TEBladeItemRegistry.BLUE_ORB.get());
        basicItem(TEBladeItemRegistry.PURPLE_ORB.get());
        basicItem(TEBladeItemRegistry.GOLD_ORB.get());
    }
}
