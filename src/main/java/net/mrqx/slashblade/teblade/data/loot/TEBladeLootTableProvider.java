package net.mrqx.slashblade.teblade.data.loot;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public final class TEBladeLootTableProvider extends LootTableProvider {
    public TEBladeLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Set.of(), List.of(
            new SubProviderEntry(TEBladeBlockLoot::new, LootContextParamSets.BLOCK),
            new SubProviderEntry(TEBladeChestLoot::new, LootContextParamSets.CHEST)
        ), registries);
    }
}
