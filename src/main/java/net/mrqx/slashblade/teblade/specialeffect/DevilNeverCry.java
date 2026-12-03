package net.mrqx.slashblade.teblade.specialeffect;

import mods.flammpfeil.slashblade.capability.concentrationrank.CapabilityConcentrationRank;
import mods.flammpfeil.slashblade.event.SlashBladeEvent;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.mrqx.slashblade.teblade.registry.TEBladeSpecialEffectsRegistry;
import net.mrqx.slashblade.teblade.utils.AttackUtils;
import net.mrqx.truepower.util.RankManager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber
public final class DevilNeverCry extends SpecialEffect {
    public DevilNeverCry() {
        super(30, false, false);
    }
    
    @SubscribeEvent
    public static void onUpdateEvent(SlashBladeEvent.UpdateEvent event) {
        AttackUtils.checkAndPerformSpecialEffect(event.getEntity(), event.getSlashBladeState(), TEBladeSpecialEffectsRegistry.DEVIL_NEVER_CRY, (livingEntity, state) -> {
            livingEntity.getData(CapabilityConcentrationRank.RANK_POINT).addRankPoint(livingEntity, RankManager.getPreAddRank(livingEntity));
            RankManager.setPreAddRank(livingEntity, 0);
        });
    }
}
