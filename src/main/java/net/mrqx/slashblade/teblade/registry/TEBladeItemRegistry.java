package net.mrqx.slashblade.teblade.registry;

import mods.flammpfeil.slashblade.capability.slashblade.BladeStateAccess;
import mods.flammpfeil.slashblade.registry.SlashBladeItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.mrqx.slashblade.teblade.TEBlade;
import net.mrqx.slashblade.teblade.item.ItemWithDesc;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TEBladeItemRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TEBlade.MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TEBlade.MODID);
    
    public static final DeferredItem<Item> MANDARIN = ITEMS.registerItem("mandarin", ItemWithDesc::new, new Item.Properties().food(new FoodProperties.Builder()
        .nutrition(2)
        .saturationModifier(0.8F)
        .fast()
        .build()));
    
    public static final DeferredItem<Item> RED_ORB_FRAGMENT = ITEMS.registerItem("red_orb_fragment", ItemWithDesc::new);
    public static final DeferredItem<Item> GREEN_ORB_FRAGMENT = ITEMS.registerItem("green_orb_fragment", ItemWithDesc::new);
    public static final DeferredItem<Item> BLUE_ORB_FRAGMENT = ITEMS.registerItem("blue_orb_fragment", ItemWithDesc::new);
    public static final DeferredItem<Item> PURPLE_ORB_FRAGMENT = ITEMS.registerItem("purple_orb_fragment", ItemWithDesc::new);
    
    public static final DeferredItem<Item> RED_ORB = ITEMS.registerItem("red_orb", ItemWithDesc::new, new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final DeferredItem<Item> GREEN_ORB = ITEMS.registerItem("green_orb", ItemWithDesc::new, new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final DeferredItem<Item> WHITE_ORB = ITEMS.registerItem("white_orb", ItemWithDesc::new, new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final DeferredItem<Item> BLUE_ORB = ITEMS.registerItem("blue_orb", ItemWithDesc::new, new Item.Properties().rarity(Rarity.RARE));
    public static final DeferredItem<Item> PURPLE_ORB = ITEMS.registerItem("purple_orb", ItemWithDesc::new, new Item.Properties().rarity(Rarity.RARE));
    public static final DeferredItem<Item> GOLD_ORB = ITEMS.registerItem("gold_orb", ItemWithDesc::new, new Item.Properties().rarity(Rarity.EPIC));
    
    
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CREATIVE_TAB = CREATIVE_MODE_TABS.register("teblade",
        () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.teblade"))
            .icon(() -> {
                ItemStack stack = new ItemStack(SlashBladeItems.SLASHBLADE.get());
                BladeStateAccess.of(stack).ifPresent(s -> {
                    s.setModel(TEBlade.prefix("model/named/rainshower/rainshower.obj"));
                    s.setTexture(TEBlade.prefix("model/named/rainshower/rainshower.png"));
                });
                return stack;
            })
            .displayItems((parameters, output) -> ITEMS.getEntries().forEach(holder -> output.accept(holder.get())))
            .build());
}
