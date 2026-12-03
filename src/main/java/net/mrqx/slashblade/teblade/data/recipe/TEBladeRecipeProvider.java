package net.mrqx.slashblade.teblade.data.recipe;

import mods.flammpfeil.slashblade.data.builtin.SlashBladeBuiltInRegistry;
import mods.flammpfeil.slashblade.recipe.RequestDefinition;
import mods.flammpfeil.slashblade.recipe.SlashBladeIngredient;
import mods.flammpfeil.slashblade.recipe.SlashBladeShapedRecipeBuilder;
import mods.flammpfeil.slashblade.registry.SlashBladeItems;
import mods.flammpfeil.slashblade.registry.slashblade.EnchantmentDefinition;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.mrqx.slashblade.teblade.TEBlade;
import net.mrqx.slashblade.teblade.compat.TEBladeCompatManager;
import net.mrqx.slashblade.teblade.data.slashblade.TEBladeDefinitionsProvider;
import net.mrqx.slashblade.teblade.data.thaumaturge.recipe.TEBladeThaumaturgeRecipes;
import net.mrqx.slashblade.teblade.registry.TEBladeBlockRegistry;
import net.mrqx.slashblade.teblade.registry.TEBladeItemRegistry;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public final class TEBladeRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public final CompletableFuture<HolderLookup.Provider> lookup;
    
    public TEBladeRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
        this.lookup = registries;
    }
    
    @SuppressWarnings("DataFlowIssue")
    @Override
    protected void buildRecipes(RecipeOutput output) {
        if (TEBladeCompatManager.THAUMATURGE) {
            TEBladeThaumaturgeRecipes.generate(output, this.lookup.join());
        }
        
        nineBlockStorageRecipes(output, RecipeCategory.MISC, TEBladeItemRegistry.MANDARIN, RecipeCategory.BUILDING_BLOCKS, TEBladeBlockRegistry.LARGE_MANDARIN_ITEM);
        nineBlockStorageRecipes(output, RecipeCategory.MISC, TEBladeItemRegistry.RED_ORB_FRAGMENT, RecipeCategory.BUILDING_BLOCKS, TEBladeItemRegistry.RED_ORB);
        nineBlockStorageRecipes(output, RecipeCategory.MISC, TEBladeItemRegistry.GREEN_ORB_FRAGMENT, RecipeCategory.BUILDING_BLOCKS, TEBladeItemRegistry.GREEN_ORB);
        nineBlockStorageRecipes(output, RecipeCategory.MISC, TEBladeItemRegistry.BLUE_ORB_FRAGMENT, RecipeCategory.BUILDING_BLOCKS, TEBladeItemRegistry.BLUE_ORB);
        nineBlockStorageRecipes(output, RecipeCategory.MISC, TEBladeItemRegistry.PURPLE_ORB_FRAGMENT, RecipeCategory.BUILDING_BLOCKS, TEBladeItemRegistry.PURPLE_ORB);
        nineBlockStorageRecipesRecipesWithCustomUnpacking(output, RecipeCategory.MISC, TEBladeItemRegistry.RED_ORB, RecipeCategory.BUILDING_BLOCKS, TEBladeBlockRegistry.RED_ORB_BLOCK_ITEM, "red_orb_from_block", null);
        nineBlockStorageRecipesRecipesWithCustomUnpacking(output, RecipeCategory.MISC, TEBladeItemRegistry.GREEN_ORB, RecipeCategory.BUILDING_BLOCKS, TEBladeBlockRegistry.GREEN_ORB_BLOCK_ITEM, "green_orb_from_block", null);
        nineBlockStorageRecipesRecipesWithCustomUnpacking(output, RecipeCategory.MISC, TEBladeItemRegistry.WHITE_ORB, RecipeCategory.BUILDING_BLOCKS, TEBladeBlockRegistry.WHITE_ORB_BLOCK_ITEM, "white_orb_from_block", null);
        
        SlashBladeShapedRecipeBuilder.shaped(TEBladeDefinitionsProvider.FRAGMENTED_SLASHBLADE.location())
            .pattern(" I ")
            .pattern("OBO")
            .define('I', ItemTags.ANVIL)
            .define('O', TEBladeItemRegistry.RED_ORB_FRAGMENT)
            .define('B', SlashBladeIngredient.blankNameless())
            .unlockedBy(getHasName(SlashBladeItems.SLASHBLADE.get()), has(SlashBladeItems.SLASHBLADE.get()))
            .save(output);
        
        SlashBladeShapedRecipeBuilder.shaped(TEBladeDefinitionsProvider.RAINSHOWER.location())
            .pattern("WOW")
            .pattern("PBP")
            .pattern("SOS")
            .define('W', Items.WATER_BUCKET)
            .define('S', Items.SLIME_BLOCK)
            .define('P', SlashBladeItems.PROUDSOUL_TRAPEZOHEDRON.get())
            .define('O', TEBladeItemRegistry.BLUE_ORB)
            .define('B', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
                .name(TEBladeDefinitionsProvider.FRAGMENTED_SLASHBLADE.location())
                .killCount(1)
                .proudSoul(2260)
                .refineCount(174)
                .addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.SOUL_SPEED), 3))
                .build()))
            .unlockedBy(getHasName(SlashBladeItems.SLASHBLADE.get()), has(SlashBladeItems.SLASHBLADE.get()))
            .save(output);
        
        SlashBladeShapedRecipeBuilder.shaped(TEBladeDefinitionsProvider.FOX_LOOKING_FOR_EDGE_OF_GROUNDEDGE.location())
            .pattern("ACD")
            .pattern("BOW")
            .pattern("EFG")
            .define('A', Items.ICE)
            .define('C', Items.BLUE_ICE)
            .define('D', Items.PACKED_ICE)
            .define('E', Items.SNOWBALL)
            .define('F', Items.SNOW_BLOCK)
            .define('G', Items.SNOW)
            .define('O', TEBladeItemRegistry.PURPLE_ORB)
            .define('B', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
                .name(SlashBladeBuiltInRegistry.FOX_BLACK.location())
                .proudSoul(6000)
                .refineCount(80)
                .addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.FROST_WALKER), 2))
                .build()))
            .define('W', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
                .name(SlashBladeBuiltInRegistry.FOX_WHITE.location())
                .proudSoul(6000)
                .refineCount(50)
                .addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.FROST_WALKER), 2))
                .build()))
            .unlockedBy(getHasName(SlashBladeItems.SLASHBLADE.get()), has(SlashBladeItems.SLASHBLADE.get()))
            .save(output);
        
        SlashBladeShapedRecipeBuilder.shaped(TEBladeDefinitionsProvider.DMC3_REBELLION.location())
            .pattern("LDP")
            .pattern("ABA")
            .pattern("GRW")
            .define('R', TEBladeBlockRegistry.RED_ORB_BLOCK_ITEM)
            .define('G', TEBladeBlockRegistry.GREEN_ORB_BLOCK_ITEM)
            .define('W', TEBladeBlockRegistry.WHITE_ORB_BLOCK_ITEM)
            .define('L', TEBladeItemRegistry.BLUE_ORB)
            .define('P', TEBladeItemRegistry.PURPLE_ORB)
            .define('D', TEBladeItemRegistry.GOLD_ORB)
            .define('A', Items.REDSTONE_BLOCK)
            .define('B', Items.NETHERITE_SWORD)
            .unlockedBy(getHasName(SlashBladeItems.SLASHBLADE.get()), has(SlashBladeItems.SLASHBLADE.get()))
            .save(output);
        
        SlashBladeShapedRecipeBuilder.shaped(TEBladeDefinitionsProvider.YAMATO_DREAD_STORM.location())
            .pattern("LDP")
            .pattern("ABA")
            .pattern("GRW")
            .define('R', TEBladeBlockRegistry.RED_ORB_BLOCK_ITEM)
            .define('G', TEBladeBlockRegistry.GREEN_ORB_BLOCK_ITEM)
            .define('W', TEBladeBlockRegistry.WHITE_ORB_BLOCK_ITEM)
            .define('L', TEBladeItemRegistry.BLUE_ORB)
            .define('P', TEBladeItemRegistry.PURPLE_ORB)
            .define('D', TEBladeItemRegistry.GOLD_ORB)
            .define('A', Items.LAPIS_BLOCK)
            .define('B', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
                .name(SlashBladeBuiltInRegistry.YAMATO.location())
                .addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.POWER), 5))
                .build()))
            .unlockedBy(getHasName(SlashBladeItems.SLASHBLADE.get()), has(SlashBladeItems.SLASHBLADE.get()))
            .save(output);
    }
    
    public Holder<Enchantment> getEnchantmentID(ResourceKey<Enchantment> enchantmentKey) {
        return this.lookup.join().lookup(Registries.ENCHANTMENT).orElseThrow().getOrThrow(enchantmentKey);
    }
    
    protected static void nineBlockStorageRecipes(
        RecipeOutput recipeOutput, RecipeCategory unpackedCategory, ItemLike unpacked, RecipeCategory packedCategory, ItemLike packed
    ) {
        nineBlockStorageRecipes(
            recipeOutput, unpackedCategory, unpacked, packedCategory, packed, getSimpleRecipeName(packed), null, getSimpleRecipeName(unpacked), null
        );
    }
    
    protected static void nineBlockStorageRecipesRecipesWithCustomUnpacking(
        RecipeOutput recipeOutput, RecipeCategory unpackedCategory, ItemLike unpacked, RecipeCategory packedCategory, ItemLike packed, String unpackedName, String unpackedGroup
    ) {
        nineBlockStorageRecipes(recipeOutput, unpackedCategory, unpacked, packedCategory, packed, getSimpleRecipeName(packed), null, unpackedName, unpackedGroup);
    }
    
    protected static void nineBlockStorageRecipes(
        RecipeOutput recipeOutput,
        RecipeCategory unpackedCategory,
        ItemLike unpacked,
        RecipeCategory packedCategory,
        ItemLike packed,
        String packedName,
        @Nullable String packedGroup,
        String unpackedName,
        @Nullable String unpackedGroup
    ) {
        ShapelessRecipeBuilder.shapeless(unpackedCategory, unpacked, 9)
            .requires(packed)
            .group(unpackedGroup)
            .unlockedBy(getHasName(packed), has(packed))
            .save(recipeOutput, TEBlade.prefix(unpackedName));
        ShapedRecipeBuilder.shaped(packedCategory, packed)
            .define('#', unpacked)
            .pattern("###")
            .pattern("###")
            .pattern("###")
            .group(packedGroup)
            .unlockedBy(getHasName(unpacked), has(unpacked))
            .save(recipeOutput, TEBlade.prefix(packedName));
    }
}
