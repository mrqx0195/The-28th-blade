package net.mrqx.slashblade.teblade.utils;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

public record ItemStackRecorder(ItemStack itemStack) {
    public static final Codec<ItemStackRecorder> CODEC = RecordCodecBuilder.create(instance ->
        instance.group(
            ItemStack.OPTIONAL_CODEC.fieldOf("item").forGetter(ItemStackRecorder::itemStack)
        ).apply(instance, ItemStackRecorder::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, ItemStackRecorder> STREAM_CODEC = StreamCodec.composite(
        ItemStack.OPTIONAL_STREAM_CODEC, ItemStackRecorder::itemStack,
        ItemStackRecorder::new
    );
    
    @Override
    public boolean equals(Object obj) {
        return obj instanceof ItemStackRecorder recorder && recorder.hashCode() == this.hashCode();
    }
    
    @Override
    public int hashCode() {
        return ItemStack.hashItemAndComponents(itemStack);
    }
}
