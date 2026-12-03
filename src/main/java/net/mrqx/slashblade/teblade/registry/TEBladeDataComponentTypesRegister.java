package net.mrqx.slashblade.teblade.registry;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.mrqx.slashblade.teblade.TEBlade;
import net.mrqx.slashblade.teblade.utils.ItemStackRecorder;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TEBladeDataComponentTypesRegister {
    public static final DeferredRegister.DataComponents DATA_COMPONENT_TYPES = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, TEBlade.MODID);
    
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<ItemStackRecorder>> BOUND_ITEM_STACK = DATA_COMPONENT_TYPES.register("bound_item_stack",
        () -> DataComponentType.<ItemStackRecorder>builder()
            .persistent(ItemStackRecorder.CODEC)
            .networkSynchronized(ItemStackRecorder.STREAM_CODEC)
            .build());
}
