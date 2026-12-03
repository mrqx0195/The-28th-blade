package net.mrqx.slashblade.teblade.data.loot;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.mrqx.slashblade.teblade.TEBlade;
import net.mrqx.slashblade.teblade.registry.TEBladeItemRegistry;

import java.util.function.BiConsumer;

public record TEBladeChestLoot(HolderLookup.Provider registries) implements LootTableSubProvider {
    public static final ResourceKey<LootTable> BLUE_ORB_APPEND_CHEST_LOOT = register("blue_orb_append_chest_loot");
    public static final ResourceKey<LootTable> PURPLE_ORB_APPEND_CHEST_LOOT = register("purple_orb_append_chest_loot");
    public static final ResourceKey<LootTable> GOLD_ORB_LOOT = register("gold_orb_loot");
    
    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
        output.accept(BLUE_ORB_APPEND_CHEST_LOOT, LootTable.lootTable()
            .withPool(
                LootPool.lootPool()
                    .setRolls(UniformGenerator.between(0, 2.8f))
                    .add(LootItem.lootTableItem(TEBladeItemRegistry.BLUE_ORB_FRAGMENT).setWeight(28))
                    .add(EmptyLootItem.emptyItem().setWeight(32))
            )
        );
        output.accept(PURPLE_ORB_APPEND_CHEST_LOOT, LootTable.lootTable()
            .withPool(
                LootPool.lootPool()
                    .setRolls(UniformGenerator.between(0, 2.8f))
                    .add(LootItem.lootTableItem(TEBladeItemRegistry.PURPLE_ORB_FRAGMENT).setWeight(28))
                    .add(EmptyLootItem.emptyItem().setWeight(32))
            )
        );
        output.accept(GOLD_ORB_LOOT, LootTable.lootTable()
            .withPool(
                LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .add(LootItem.lootTableItem(TEBladeItemRegistry.GOLD_ORB))
            )
        );
    }
    
    
    private static ResourceKey<LootTable> register(String name) {
        return ResourceKey.create(Registries.LOOT_TABLE, TEBlade.prefix(name));
    }
}
