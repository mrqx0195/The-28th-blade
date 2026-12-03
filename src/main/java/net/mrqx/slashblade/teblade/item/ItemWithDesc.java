package net.mrqx.slashblade.teblade.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class ItemWithDesc extends Item {
    public ItemWithDesc(Properties properties) {
        super(properties);
    }
    
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        
        if (checkAndGetComponent(this.getDescriptionId() + ".shift.1").isPresent()) {
            if (tooltipFlag.hasShiftDown()) {
                appendTooltipComponents(tooltipComponents, "shift");
            } else {
                tooltipComponents.add(Component.translatable("item.teblade.tooltips", Component.translatable("key.sneak").withStyle(ChatFormatting.GOLD)));
            }
        }
    }
    
    public void appendTooltipComponents(List<Component> tooltipComponents, String type) {
        int index = 1;
        while (true) {
            Optional<Component> component = checkAndGetComponent(this.getDescriptionId() + "." + type + (type.isBlank() ? "" : ".") + index);
            if (component.isPresent()) {
                tooltipComponents.add(component.get());
                index++;
            } else {
                break;
            }
        }
    }
    
    public static Optional<Component> checkAndGetComponent(String key) {
        MutableComponent component = Component.translatable(key).withStyle(ChatFormatting.GRAY);
        if (!component.getString().toLowerCase(Locale.ENGLISH).equals(key)) {
            return Optional.of(component);
        }
        return Optional.empty();
    }
}
