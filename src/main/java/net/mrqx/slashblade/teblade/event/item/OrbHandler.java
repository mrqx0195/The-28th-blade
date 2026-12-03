package net.mrqx.slashblade.teblade.event.item;

import com.google.common.collect.Iterables;
import mods.flammpfeil.slashblade.capability.concentrationrank.CapabilityConcentrationRank;
import mods.flammpfeil.slashblade.capability.slashblade.BladeStateAccess;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.RegistryAccess;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.mrqx.slashblade.teblade.event.OrbEvent;
import net.mrqx.slashblade.teblade.registry.TEBladeItemRegistry;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;

@EventBusSubscriber
public final class OrbHandler {
    @SubscribeEvent
    public static void onItemEntityPickupEvent(ItemEntityPickupEvent.Pre event) {
        Player player = event.getPlayer();
        ItemStack blade = player.getMainHandItem();
        BladeStateAccess.of(blade).ifPresent(state -> {
            ItemEntity entity = event.getItemEntity();
            ItemStack itemStack = entity.getItem();
            if (itemStack.is(TEBladeItemRegistry.RED_ORB)) {
                OrbEvent.Red orbEvent = new OrbEvent.Red(player, itemStack, blade, state, 5 * itemStack.getCount(), event);
                NeoForge.EVENT_BUS.post(orbEvent);
                if (!orbEvent.isCanceled()) {
                    event.setCanPickup(TriState.FALSE);
                    entity.setItem(ItemStack.EMPTY);
                    state.setKillCount(state.getKillCount() + orbEvent.getKillCountAddition());
                }
            } else if (itemStack.is(TEBladeItemRegistry.GREEN_ORB)) {
                OrbEvent.Green orbEvent = new OrbEvent.Green(player, itemStack, blade, state, 5 * itemStack.getCount(), event);
                NeoForge.EVENT_BUS.post(orbEvent);
                if (!orbEvent.isCanceled()) {
                    event.setCanPickup(TriState.FALSE);
                    entity.setItem(ItemStack.EMPTY);
                    state.setKillCount(state.getKillCount() + orbEvent.getHealthAddition());
                }
            } else if (itemStack.is(TEBladeItemRegistry.WHITE_ORB)) {
                OrbEvent.White orbEvent = new OrbEvent.White(player, itemStack, blade, state, 500L * itemStack.getCount(), event);
                NeoForge.EVENT_BUS.post(orbEvent);
                if (!orbEvent.isCanceled()) {
                    event.setCanPickup(TriState.FALSE);
                    entity.setItem(ItemStack.EMPTY);
                    player.getData(CapabilityConcentrationRank.RANK_POINT).addRankPoint(player, orbEvent.getRankPointAddition());
                }
            }
        });
    }
    
    @SubscribeEvent
    public static void onLivingDeathEvent(LivingDeathEvent event) {
        orbDrop(event);
        LivingEntity entity = event.getEntity();
        ItemStack blade = entity.getMainHandItem();
        BladeStateAccess.of(blade).ifPresent(state -> {
            if (entity instanceof Player player) {
                Inventory inventory = player.getInventory();
                for (int i = 0; i < inventory.getContainerSize(); i++) {
                    ItemStack itemStack = inventory.getItem(i);
                    if (itemStack.is(TEBladeItemRegistry.GOLD_ORB)) {
                        OrbEvent.Gold orbEvent = new OrbEvent.Gold(player, itemStack, blade, state, event);
                        NeoForge.EVENT_BUS.post(orbEvent);
                        if (!orbEvent.isCanceled()) {
                            event.setCanceled(true);
                            player.setHealth(player.getMaxHealth());
                            FoodProperties foodProperties = Items.ENCHANTED_GOLDEN_APPLE.getFoodProperties(Items.ENCHANTED_GOLDEN_APPLE.getDefaultInstance(), player);
                            if (foodProperties != null) {
                                player.getFoodData().eat(foodProperties);
                            }
                            itemStack.setCount(itemStack.getCount() - 1);
                            player.removeEffectsCuredBy(EffectCures.PROTECTED_BY_TOTEM);
                            player.awardStat(Stats.ITEM_USED.get(Items.TOTEM_OF_UNDYING), 1);
                            if (player instanceof ServerPlayer serverplayer) {
                                CriteriaTriggers.USED_TOTEM.trigger(serverplayer, itemStack);
                            }
                        }
                        break;
                    }
                }
            } else {
                for (ItemStack itemStack : Iterables.concat(entity.getHandSlots(), entity.getArmorSlots())) {
                    if (itemStack.is(TEBladeItemRegistry.GOLD_ORB)) {
                        OrbEvent.Gold orbEvent = new OrbEvent.Gold(entity, itemStack, blade, state, event);
                        NeoForge.EVENT_BUS.post(orbEvent);
                        if (!orbEvent.isCanceled()) {
                            event.setCanceled(true);
                            entity.setHealth(entity.getMaxHealth());
                            itemStack.setCount(itemStack.getCount() - 1);
                            entity.removeEffectsCuredBy(EffectCures.PROTECTED_BY_TOTEM);
                        }
                        break;
                    }
                }
            }
        });
    }
    
    public static void orbDrop(LivingDeathEvent event) {
        if (!(event.getSource().getEntity() instanceof LivingEntity living)) {
            return;
        }
        ItemStack blade = living.getMainHandItem();
        BladeStateAccess.of(blade).ifPresent(state -> {
            Level level = living.level();
            LivingEntity entity = event.getEntity();
            RegistryAccess registryAccess = level.registryAccess();
            switch (level.random.nextInt(3)) {
                case 1:
                    int silkTouchLevel = blade.getEnchantmentLevel(registryAccess.holderOrThrow(Enchantments.SILK_TOUCH));
                    while (silkTouchLevel > 0) {
                        if (silkTouchLevel < 9 * level.random.nextDouble()) {
                            entity.spawnAtLocation(TEBladeItemRegistry.GREEN_ORB_FRAGMENT);
                        }
                        silkTouchLevel--;
                    }
                case 2:
                    int efficiencyLevel = blade.getEnchantmentLevel(registryAccess.holderOrThrow(Enchantments.EFFICIENCY));
                    while (efficiencyLevel > 0) {
                        if (efficiencyLevel < 9 * level.random.nextDouble()) {
                            entity.spawnAtLocation(TEBladeItemRegistry.WHITE_ORB);
                        }
                        efficiencyLevel--;
                    }
                default:
                    int killCount = state.getKillCount();
                    if (killCount >= 10000) {
                        entity.spawnAtLocation(TEBladeItemRegistry.RED_ORB);
                    } else {
                        while (killCount > 0) {
                            if (killCount < 1111 * level.random.nextDouble()) {
                                entity.spawnAtLocation(TEBladeItemRegistry.RED_ORB_FRAGMENT);
                            }
                            killCount -= 1111;
                        }
                    }
            }
        });
    }
}
