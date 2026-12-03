package net.mrqx.slashblade.teblade.event.slashblade;

import mods.flammpfeil.slashblade.event.SlashBladeEvent;
import mods.flammpfeil.slashblade.registry.SlashBladeItems;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.mrqx.slashblade.teblade.data.slashblade.TEBladeDefinitionsProvider;
import net.mrqx.slashblade.teblade.registry.TEBladeDataComponentTypesRegister;
import net.mrqx.slashblade.teblade.utils.ItemStackRecorder;
import net.mrqx.slashblade.teblade.utils.ItemUtils;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber
public final class BladeStandEventHandler {
    @SubscribeEvent
    public static void onBladeStandAttackEvent(SlashBladeEvent.BladeStandAttackEvent event) {
        if (ItemUtils.isBlade(TEBladeDefinitionsProvider.DMC3_REBELLION, event.getBlade())) {
            if (event.getDamageSource().getEntity() instanceof LivingEntity living) {
                ItemStack itemStack = living.getMainHandItem();
                if (!itemStack.isEmpty()) {
                    if (itemStack.is(ItemTags.SWORDS)) {
                        event.getBlade().set(TEBladeDataComponentTypesRegister.BOUND_ITEM_STACK.get(), new ItemStackRecorder(itemStack.copy()));
                        event.setCanceled(true);
                    } else if (itemStack.is(SlashBladeItems.PROUDSOUL)) {
                        event.getBlade().remove(TEBladeDataComponentTypesRegister.BOUND_ITEM_STACK.get());
                        event.setCanceled(true);
                    }
                }
            }
        }
    }
}
