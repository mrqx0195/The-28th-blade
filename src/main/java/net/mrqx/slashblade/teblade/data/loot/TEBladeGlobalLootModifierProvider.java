package net.mrqx.slashblade.teblade.data.loot;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.mrqx.slashblade.teblade.TEBlade;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public class TEBladeGlobalLootModifierProvider extends GlobalLootModifierProvider {
    public TEBladeGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, TEBlade.MODID);
    }
    
    @Override
    protected void start() {
        LootItemCondition[] orbTargets = {anyOf(
            BuiltInLootTables.SIMPLE_DUNGEON,
            BuiltInLootTables.JUNGLE_TEMPLE,
            BuiltInLootTables.DESERT_PYRAMID,
            BuiltInLootTables.ABANDONED_MINESHAFT,
            BuiltInLootTables.STRONGHOLD_CORRIDOR,
            BuiltInLootTables.STRONGHOLD_CROSSING,
            BuiltInLootTables.STRONGHOLD_LIBRARY,
            BuiltInLootTables.WOODLAND_MANSION,
            BuiltInLootTables.RUINED_PORTAL,
            BuiltInLootTables.END_CITY_TREASURE,
            BuiltInLootTables.ANCIENT_CITY,
            BuiltInLootTables.TRIAL_CHAMBERS_REWARD_RARE,
            BuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_RARE
        )};
        LootItemCondition[] bosses = {anyOf(
            EntityType.WARDEN.getDefaultLootTable(),
            EntityType.WITHER.getDefaultLootTable(),
            EntityType.ENDER_DRAGON.getDefaultLootTable()
        )};
        
        addAddTableLoot(new AddTableLootModifier(orbTargets, TEBladeChestLoot.BLUE_ORB_APPEND_CHEST_LOOT));
        addAddTableLoot(new AddTableLootModifier(orbTargets, TEBladeChestLoot.PURPLE_ORB_APPEND_CHEST_LOOT));
        addAddTableLoot(new AddTableLootModifier(bosses, TEBladeChestLoot.GOLD_ORB_LOOT));
    }
    
    public void addAddTableLoot(AddTableLootModifier instance, ICondition... conditions) {
        add(instance.table().location().getPath(), instance, Arrays.asList(conditions));
    }
    
    @SuppressWarnings("all")
    @SafeVarargs
    private static LootItemCondition anyOf(ResourceKey<LootTable>... targets) {
        AnyOfCondition.Builder builder = null;
        for (ResourceKey<LootTable> target : targets) {
            LootTableIdCondition.Builder condition = LootTableIdCondition.builder(target.location());
            builder = builder == null ? AnyOfCondition.anyOf(condition) : builder.or(condition);
        }
        return builder.build();
    }
}
