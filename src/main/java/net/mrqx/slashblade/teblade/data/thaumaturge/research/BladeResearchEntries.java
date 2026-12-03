package net.mrqx.slashblade.teblade.data.thaumaturge.research;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.aspect.TTAspects;
import com.leclowndu93150.thaumaturge.api.capability.KnowledgeType;
import com.leclowndu93150.thaumaturge.api.research.*;
import com.leclowndu93150.thaumaturge.content.research.ResearchEntry;
import com.leclowndu93150.thaumaturge.content.research.ResearchStage;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import mods.flammpfeil.slashblade.registry.SlashBladeItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.mrqx.slashblade.teblade.TEBlade;
import net.mrqx.slashblade.teblade.compat.thaumaturge.TEBladeResearchKeys;
import net.mrqx.slashblade.teblade.compat.thaumaturge.blade.ThaumaturgeBladeForms;
import net.mrqx.slashblade.teblade.data.thaumaturge.aspect.TEBladeAspects;
import net.mrqx.slashblade.teblade.data.thaumaturge.recipe.TEBladeThaumaturgeRecipes;
import net.mrqx.slashblade.teblade.data.thaumaturge.spell.TEBladeSpellPartsBootstrap;
import net.mrqx.slashblade.teblade.registry.TEBladeItemRegistry;

import java.util.*;
import java.util.stream.Collectors;

public final class BladeResearchEntries {
    public static final ResourceKey<IResearchCategory> CATEGORY = ResourceKey.create(IResearchCategory.REGISTRY_KEY, TEBlade.prefix("bladecraft"));
    
    public static final ResourceLocation SCANNED = TEBlade.prefix("scanned/slashblade");
    public static final ResourceLocation UNLOCK = TEBlade.prefix("unlock_bladecraft");
    public static final ResourceLocation BLADE_RODAI = TEBlade.prefix("blade_rodai");
    public static final ResourceLocation SIX_BREATHS = TEBlade.prefix("six_breaths");
    public static final ResourceLocation BLADE_REVERT = TEBlade.prefix("blade_revert");
    public static final ResourceLocation PRIMORDIAL_CURSE = ThaumaturgeBladeForms.PRIMORDIAL_CURSE.id();
    public static final ResourceLocation SPELL_DRIVE = TEBlade.prefix("spell_drive");
    public static final ResourceLocation SPELL_JUDGEMENT_CUT = TEBlade.prefix("spell_judgement_cut");
    public static final ResourceLocation SPELL_SUMMONED_SWORDS = TEBlade.prefix("spell_summoned_swords");
    
    public static final ResourceLocation PROUDSOUL_ALCHEMY = TEBlade.prefix("proudsoul_alchemy");
    public static final ResourceLocation RED_ORB = TEBlade.prefix("red_orb");
    public static final ResourceLocation GREEN_ORB = TEBlade.prefix("green_orb");
    public static final ResourceLocation WHITE_ORB = TEBlade.prefix("white_orb");
    public static final ResourceLocation BLUE_ORB = TEBlade.prefix("blue_orb");
    public static final ResourceLocation PURPLE_ORB = TEBlade.prefix("purple_orb");
    public static final ResourceLocation GOLD_ORB = TEBlade.prefix("gold_orb");
    public static final ResourceLocation RAINSHOWER = TEBlade.prefix("rainshower");
    public static final ResourceLocation FOX_LOOKING_FOR_EDGE_OF_GROUNDEDGE = TEBlade.prefix("fox_looking_for_edge_of_groundedge");
    
    private static final ResourceLocation UPSTREAM_BASE_ALCHEMY = TTIds.rl("base_alchemy");
    private static final ResourceLocation UPSTREAM_BASE_INFUSION = TTIds.rl("base_infusion");
    private static final ResourceLocation UPSTREAM_ELEMENTAL_TOOLS = TTIds.rl("elemental_tools");
    private static final ResourceLocation UPSTREAM_ROD_SILVERWOOD = TTIds.rl("rod_silverwood");
    private static final ResourceLocation UPSTREAM_BASE_ELDRITCH = TTIds.rl("base_eldritch");
    private static final ResourceLocation UPSTREAM_CRIMSON_RITES = TTIds.rl("crimson_rites");
    private static final ResourceLocation UPSTREAM_BOTTLE_TAINT = TTIds.rl("bottle_taint");
    private static final ResourceLocation UPSTREAM_PRIMORDIAL_PEARL = TTIds.rl("primordial_pearl");
    private static final ResourceLocation UPSTREAM_WARP = TTIds.rl("warp");
    
    public static ResourceLocation breath(ThaumaturgeBladeForms.Element element) {
        return TEBlade.prefix("breath_" + element.name().toLowerCase(Locale.ROOT));
    }
    
    public static ResourceLocation family(ThaumaturgeBladeForms.Family family) {
        return TEBlade.prefix(ThaumaturgeBladeForms.base(family).path());
    }
    
    public static ResourceLocation researchIcon(ResourceLocation location) {
        return location.withPrefix("textures/research/").withSuffix(".png");
    }
    
    public static void bootstrap(BootstrapContext<IResearchEntry> context) {
        firstSteps(context);
        alchemy(context);
        families(context);
        breaths(context);
        namedBlades(context);
        endgame(context);
        spellArts(context);
    }
    
    private static void firstSteps(BootstrapContext<IResearchEntry> context) {
        HolderGetter<IAspect> aspects = context.lookup(IAspect.REGISTRY_KEY);
        entry(context, SCANNED, TTResearchCategories.BASICS, new Cell(10, 8),
            SlashBladeItems.SLASHBLADE.getKey().location(), parents(), Set.of(ResearchEntryMeta.HIDDEN),
            Gate.OBSERVATION, Price.FREE, BladeResearchStages.single(SCANNED));
        entry(context, UNLOCK, CATEGORY, new Cell(-2, 0), SlashBladeItems.PROUDSOUL_TINY.getKey().location(),
            parents(UPSTREAM_ELEMENTAL_TOOLS, SCANNED), Set.of(ResearchEntryMeta.ROUND, ResearchEntryMeta.HIDDEN),
            Gate.OBSERVATION, price(AspectList.of(aspect(aspects, TEBladeAspects.PROUD_SOUL, 5))),
            BladeResearchStages.pages(UNLOCK, List.of(), 0));
        entryWithIcons(context, BLADE_RODAI, CATEGORY, new Cell(0, 0),
            List.of(ResearchIcon.ofTexture(researchIcon(BLADE_RODAI))),
            parents(UNLOCK, UPSTREAM_ROD_SILVERWOOD), Set.of(), Gate.OBSERVATION,
            cost(aspect(aspects, TEBladeAspects.SLASH_BLADE, 5), aspect(aspects, TTAspects.HERBA, 5)),
            BladeResearchStages.pages(BLADE_RODAI, List.of(
                TEBladeThaumaturgeRecipes.materialId(ThaumaturgeBladeForms.GREATWOOD_DUMMY),
                TEBladeThaumaturgeRecipes.materialId(ThaumaturgeBladeForms.SILVERWOOD_SAYA)), 0));
    }
    
    private static void families(BootstrapContext<IResearchEntry> context) {
        HolderGetter<IAspect> aspects = context.lookup(IAspect.REGISTRY_KEY);
        for (ThaumaturgeBladeForms.Family family : ThaumaturgeBladeForms.Family.values()) {
            Set<ResearchParent> prerequisites = switch (family) {
                case MYSTERY -> parents(BLADE_RODAI);
                case VOID -> parents(BLADE_RODAI, UPSTREAM_BASE_ELDRITCH);
                case BLOOD -> parents(BLADE_RODAI, UPSTREAM_CRIMSON_RITES);
                case TAINT -> parents(BLADE_RODAI, UPSTREAM_BOTTLE_TAINT);
            };
            Gate gate = family == ThaumaturgeBladeForms.Family.BLOOD || family == ThaumaturgeBladeForms.Family.TAINT
                ? Gate.theory(2) : Gate.OBSERVATION;
            entryWithIcons(context, family(family), CATEGORY, new Cell(2, -3 + family.ordinal() * 2),
                List.of(ResearchIcon.ofTexture(researchIcon(family(family)))),
                prerequisites, Set.of(), gate, familyCost(aspects, family),
                BladeResearchStages.pages(family(family), List.of(TEBladeThaumaturgeRecipes.rodaiId(family)),
                    family == ThaumaturgeBladeForms.Family.MYSTERY ? 0 : 1));
        }
    }
    
    private static void breaths(BootstrapContext<IResearchEntry> context) {
        HolderGetter<IAspect> aspects = context.lookup(IAspect.REGISTRY_KEY);
        entry(context, SIX_BREATHS, CATEGORY, new Cell(5, 0), TTItems.PRIMAL_CHARM.getKey().location(),
            parents(BLADE_RODAI, UPSTREAM_ELEMENTAL_TOOLS), Set.of(ResearchEntryMeta.HIDDEN), Gate.theory(2),
            cost(aspect(aspects, TEBladeAspects.SLASH_BLADE, 5), aspect(aspects, TTAspects.PRAECANTATIO, 10)),
            BladeResearchStages.pages(SIX_BREATHS, List.of(), 0));
        for (ThaumaturgeBladeForms.Element element : ThaumaturgeBladeForms.Element.values()) {
            List<AspectInstance> entries = elementAspects(element).stream().map(aspect -> aspect(aspects, aspect, 5)).collect(Collectors.toCollection(() -> new ArrayList<>(2)));
            entryWithIcons(context, breath(element), CATEGORY,
                new Cell(8 + element.ordinal() % 2 * 2, -3 + element.ordinal() / 2 * 3),
                List.of(ResearchIcon.ofTexture(researchIcon(breath(element)))),
                parents(SIX_BREATHS), Set.of(), Gate.OBSERVATION,
                new Price(AspectList.ofEntries(entries), crystals(context, element)),
                BladeResearchStages.pages(breath(element), TEBladeThaumaturgeRecipes.elementIds(element), 0));
        }
    }
    
    private static void endgame(BootstrapContext<IResearchEntry> context) {
        HolderGetter<IAspect> aspects = context.lookup(IAspect.REGISTRY_KEY);
        entry(context, BLADE_REVERT, CATEGORY, new Cell(5, 4), TTItems.SALIS_MUNDUS.getKey().location(),
            parents(SIX_BREATHS), Set.of(), Gate.theory(2),
            new Price(AspectList.ofEntries(List.of(
                aspect(aspects, TTAspects.ORDO, 5), aspect(aspects, TTAspects.PRAECANTATIO, 5))),
                salts(context)),
            BladeResearchStages.pages(BLADE_REVERT, TEBladeThaumaturgeRecipes.reversionIds(), 0));
        entryWithIcons(context, PRIMORDIAL_CURSE, CATEGORY, new Cell(13, 0),
            List.of(ResearchIcon.ofTexture(researchIcon(PRIMORDIAL_CURSE))),
            parents(SIX_BREATHS, UPSTREAM_PRIMORDIAL_PEARL, UPSTREAM_WARP),
            Set.of(ResearchEntryMeta.SPIKY, ResearchEntryMeta.HIDDEN), Gate.theory(3),
            cost(
                aspect(aspects, TEBladeAspects.AKURYO, 10),
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 10),
                aspect(aspects, TEBladeAspects.SLASH_BLADE, 10),
                aspect(aspects, TTAspects.ALIENIS, 10),
                aspect(aspects, TTAspects.PRAECANTATIO, 10)
            ),
            BladeResearchStages.terminal()
        );
    }
    
    private static void alchemy(BootstrapContext<IResearchEntry> context) {
        HolderGetter<IAspect> aspects = context.lookup(IAspect.REGISTRY_KEY);
        entryWithIcons(context, PROUDSOUL_ALCHEMY, CATEGORY, new Cell(-3, -2),
            List.of(
                ResearchIcon.ofItem(SlashBladeItems.PROUDSOUL_TRAPEZOHEDRON.getKey().location())
            ),
            parents(UNLOCK, UPSTREAM_BASE_ALCHEMY), Set.of(), Gate.OBSERVATION,
            cost(
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 5),
                aspect(aspects, TTAspects.ALKIMIA, 5),
                aspect(aspects, TTAspects.METALLUM, 5)
            ),
            BladeResearchStages.pages(PROUDSOUL_ALCHEMY, List.of(
                TEBladeThaumaturgeRecipes.CRUCIBLE_PROUDSOUL,
                TEBladeThaumaturgeRecipes.CRUCIBLE_PROUDSOUL_INGOT,
                TEBladeThaumaturgeRecipes.CRUCIBLE_PROUDSOUL_SPHERE,
                TEBladeThaumaturgeRecipes.CRUCIBLE_PROUDSOUL_CRYSTAL,
                TEBladeThaumaturgeRecipes.CRUCIBLE_PROUDSOUL_TRAPEZOHEDRON
            ), 0));
        
        entryWithIcons(context, RED_ORB, CATEGORY, new Cell(-5, -4),
            List.of(
                ResearchIcon.ofItem(TEBladeItemRegistry.RED_ORB.getId())
            ),
            parents(PROUDSOUL_ALCHEMY), Set.of(), Gate.OBSERVATION,
            cost(
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 5),
                aspect(aspects, TEBladeAspects.AKURYO, 5),
                aspect(aspects, TTAspects.AVERSIO, 5)
            ),
            BladeResearchStages.pages(RED_ORB, List.of(
                TEBladeThaumaturgeRecipes.CRUCIBLE_RED_ORB_FRAGMENT,
                TEBladeThaumaturgeRecipes.CRUCIBLE_RED_ORB,
                TEBlade.prefix("red_orb"),
                TEBlade.prefix("red_orb_block")
            ), 0));
        
        entryWithIcons(context, GREEN_ORB, CATEGORY, new Cell(-4, -5),
            List.of(
                ResearchIcon.ofItem(TEBladeItemRegistry.GREEN_ORB.getId())
            ),
            parents(PROUDSOUL_ALCHEMY), Set.of(), Gate.OBSERVATION,
            cost(
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 5),
                aspect(aspects, TTAspects.VICTUS, 5),
                aspect(aspects, TTAspects.HERBA, 5)
            ),
            BladeResearchStages.pages(GREEN_ORB, List.of(
                TEBladeThaumaturgeRecipes.CRUCIBLE_GREEN_ORB_FRAGMENT,
                TEBladeThaumaturgeRecipes.CRUCIBLE_GREEN_ORB,
                TEBlade.prefix("green_orb"),
                TEBlade.prefix("green_orb_block")
            ), 0));
        
        entry(context, WHITE_ORB, CATEGORY, new Cell(-3, -4), TEBladeItemRegistry.WHITE_ORB.getId(),
            parents(PROUDSOUL_ALCHEMY), Set.of(), Gate.OBSERVATION,
            cost(
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 5),
                aspect(aspects, TTAspects.SPIRITUS, 5),
                aspect(aspects, TTAspects.COGNITIO, 5)
            ),
            BladeResearchStages.pages(WHITE_ORB, List.of(
                TEBladeThaumaturgeRecipes.CRUCIBLE_WHITE_ORB,
                TEBlade.prefix("white_orb_block")
            ), 0));
        
        entryWithIcons(context, BLUE_ORB, CATEGORY, new Cell(-2, -5),
            List.of(
                ResearchIcon.ofItem(TEBladeItemRegistry.BLUE_ORB.getId())
            ),
            parents(PROUDSOUL_ALCHEMY), Set.of(), Gate.theory(2),
            new Price(AspectList.ofEntries(List.of(
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 5),
                aspect(aspects, TTAspects.VICTUS, 5),
                aspect(aspects, TTAspects.ORDO, 5)
            )), items(context, TEBladeItemRegistry.BLUE_ORB_FRAGMENT.getKey())),
            BladeResearchStages.pages(BLUE_ORB, List.of(
                TEBladeThaumaturgeRecipes.CRUCIBLE_BLUE_ORB_FRAGMENT,
                TEBladeThaumaturgeRecipes.CRUCIBLE_BLUE_ORB,
                TEBlade.prefix("blue_orb")
            ), 0));
        
        entryWithIcons(context, PURPLE_ORB, CATEGORY, new Cell(-1, -4),
            List.of(
                ResearchIcon.ofItem(TEBladeItemRegistry.PURPLE_ORB.getId())
            ),
            parents(PROUDSOUL_ALCHEMY), Set.of(), Gate.theory(2),
            new Price(AspectList.ofEntries(List.of(
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 5),
                aspect(aspects, TTAspects.PRAECANTATIO, 5),
                aspect(aspects, TTAspects.AURAM, 5)
            )), items(context, TEBladeItemRegistry.PURPLE_ORB_FRAGMENT.getKey())),
            BladeResearchStages.pages(PURPLE_ORB, List.of(
                TEBladeThaumaturgeRecipes.CRUCIBLE_PURPLE_ORB_FRAGMENT,
                TEBladeThaumaturgeRecipes.CRUCIBLE_PURPLE_ORB,
                TEBlade.prefix("purple_orb")
            ), 0));
        
        entry(context, GOLD_ORB, CATEGORY, new Cell(-3, -7), TEBladeItemRegistry.GOLD_ORB.getId(),
            parents(RED_ORB, GREEN_ORB, WHITE_ORB, BLUE_ORB, PURPLE_ORB),
            Set.of(ResearchEntryMeta.SPIKY, ResearchEntryMeta.REVERSE), Gate.theory(3),
            cost(
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 10),
                aspect(aspects, TTAspects.PERMUTATIO, 10),
                aspect(aspects, TTAspects.SPIRITUS, 10),
                aspect(aspects, TTAspects.DESIDERIUM, 10)
            ),
            BladeResearchStages.pages(GOLD_ORB, List.of(TEBladeThaumaturgeRecipes.CRUCIBLE_GOLD_ORB), 1));
    }
    
    private static void namedBlades(BootstrapContext<IResearchEntry> context) {
        HolderGetter<IAspect> aspects = context.lookup(IAspect.REGISTRY_KEY);
        Set<ResearchParent> foxParents = new LinkedHashSet<>();
        foxParents.add(ResearchParent.of(BLADE_RODAI));
        foxParents.add(ResearchParent.of(UPSTREAM_BASE_INFUSION));
        foxParents.add(new ResearchParent(PURPLE_ORB, 0, true));
        entryWithIcons(context, FOX_LOOKING_FOR_EDGE_OF_GROUNDEDGE, CATEGORY, new Cell(0, 3),
            List.of(
                ResearchIcon.ofTexture(researchIcon(FOX_LOOKING_FOR_EDGE_OF_GROUNDEDGE))
            ),
            foxParents, Set.of(), Gate.theory(2),
            cost(
                aspect(aspects, TTAspects.BESTIA, 5),
                aspect(aspects, TTAspects.GELUM, 5),
                aspect(aspects, TTAspects.TERRA, 5),
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 5)
            ),
            BladeResearchStages.pages(FOX_LOOKING_FOR_EDGE_OF_GROUNDEDGE, List.of(
                TEBladeThaumaturgeRecipes.FOX_GROUNDEDGE_BLACK_INFUSION,
                TEBladeThaumaturgeRecipes.FOX_GROUNDEDGE_WHITE_INFUSION
            ), 0));
        
        Set<ResearchParent> rainshowerParents = new LinkedHashSet<>();
        rainshowerParents.add(ResearchParent.of(breath(ThaumaturgeBladeForms.Element.TIDE)));
        rainshowerParents.add(new ResearchParent(BLUE_ORB, 0, true));
        entryWithIcons(context, RAINSHOWER, CATEGORY, new Cell(10, 5),
            List.of(
                ResearchIcon.ofTexture(researchIcon(RAINSHOWER))
            ),
            rainshowerParents, Set.of(ResearchEntryMeta.ROUND), Gate.theory(3),
            cost(
                aspect(aspects, TEBladeAspects.RAIN, 10),
                aspect(aspects, TEBladeAspects.STASIS, 10),
                aspect(aspects, TEBladeAspects.SLASH_BLADE, 5),
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 5)
            ),
            BladeResearchStages.pages(RAINSHOWER, List.of(
                TEBladeThaumaturgeRecipes.RAINSHOWER_TIDE_INFUSION,
                TEBladeThaumaturgeRecipes.RAINSHOWER_FRAGMENTED_INFUSION
            ), 0));
    }
    
    private static void spellArts(BootstrapContext<IResearchEntry> context) {
        HolderGetter<IAspect> aspects = context.lookup(IAspect.REGISTRY_KEY);
        entryWithIcons(context, SPELL_DRIVE, CATEGORY, new Cell(-3, 2),
            List.of(ResearchIcon.ofFocus(TEBladeSpellPartsBootstrap.DRIVE.location())),
            parents(UNLOCK), Set.of(ResearchEntryMeta.REVERSE), Gate.theory(2),
            cost(aspect(aspects, TEBladeAspects.SLASH_BLADE, 3), aspect(aspects, TTAspects.MOTUS, 3)), BladeResearchStages.single(SPELL_DRIVE));
        entryWithIcons(context, SPELL_JUDGEMENT_CUT, CATEGORY, new Cell(-1, 2),
            List.of(ResearchIcon.ofFocus(TEBladeSpellPartsBootstrap.JUDGEMENT_CUT.location())),
            parents(UNLOCK), Set.of(ResearchEntryMeta.REVERSE), Gate.theory(3),
            cost(aspect(aspects, TEBladeAspects.PROUD_SOUL, 5), aspect(aspects, TTAspects.VACUOS, 5)), BladeResearchStages.single(SPELL_JUDGEMENT_CUT));
        entryWithIcons(context, SPELL_SUMMONED_SWORDS, CATEGORY, new Cell(-2, 3),
            List.of(
                ResearchIcon.ofFocus(TEBladeSpellPartsBootstrap.SUMMONED_SWORDS.location()),
                ResearchIcon.ofFocus(TEBladeSpellPartsBootstrap.SUMMONED_SWORDS_ARRAY.location())),
            parents(BLADE_RODAI), Set.of(), Gate.theory(3),
            cost(aspect(aspects, TEBladeAspects.AKURYO, 5), aspect(aspects, TTAspects.PRAECANTATIO, 5)), BladeResearchStages.single(SPELL_SUMMONED_SWORDS));
    }
    
    private static Price familyCost(HolderGetter<IAspect> aspects, ThaumaturgeBladeForms.Family family) {
        return switch (family) {
            case MYSTERY -> cost(
                aspect(aspects, TEBladeAspects.PROUD_SOUL, 5),
                aspect(aspects, TTAspects.PRAECANTATIO, 5)
            );
            case VOID -> cost(
                aspect(aspects, TEBladeAspects.SLASH_BLADE, 5),
                aspect(aspects, TTAspects.VACUOS, 5)
            );
            case BLOOD -> cost(
                aspect(aspects, TEBladeAspects.AKURYO, 5),
                aspect(aspects, TTAspects.VICTUS, 5)
            );
            case TAINT -> cost(
                aspect(aspects, TEBladeAspects.AKURYO, 5),
                aspect(aspects, TTAspects.VITIUM, 5)
            );
        };
    }
    
    private static List<ResourceKey<IAspect>> elementAspects(ThaumaturgeBladeForms.Element element) {
        return switch (element) {
            case THUNDER, SKY -> List.of(TTAspects.AER, TTAspects.MOTUS);
            case TIDE -> List.of(TTAspects.AQUA, TTAspects.HERBA);
            case FLAME -> List.of(TTAspects.IGNIS, TTAspects.METALLUM);
            case EARTH -> List.of(TTAspects.TERRA, TTAspects.FABRICO);
            case GROWTH -> List.of(TTAspects.ORDO, TTAspects.PERDITIO);
        };
    }
    
    private static List<ResourceKey<IAspect>> crystalAspects(ThaumaturgeBladeForms.Element element) {
        return switch (element) {
            case THUNDER, SKY -> List.of(TTAspects.AER);
            case TIDE -> List.of(TTAspects.AQUA);
            case FLAME -> List.of(TTAspects.IGNIS);
            case EARTH -> List.of(TTAspects.TERRA);
            case GROWTH -> List.of(TTAspects.ORDO, TTAspects.PERDITIO);
        };
    }
    
    private static List<ResearchRequirement> crystals(BootstrapContext<IResearchEntry> context,
                                                      ThaumaturgeBladeForms.Element element) {
        HolderGetter<IAspect> aspects = context.lookup(IAspect.REGISTRY_KEY);
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        List<ResourceKey<IAspect>> required = crystalAspects(element);
        return required.stream()
            .map(aspect -> new ResearchRequirement(HolderSet.direct(items.getOrThrow(TTItems.ESSENTIA_CRYSTAL.getKey())),
                DataComponentPatch.builder().set(TTDataComponents.CRYSTAL_ASPECT.get(), aspect(aspects, aspect, 1)).build(), 1)
            )
            .collect(Collectors.toCollection(() -> new ArrayList<>(required.size())));
    }
    
    private static List<ResearchRequirement> salts(BootstrapContext<IResearchEntry> context) {
        return items(context, TTItems.SALIS_MUNDUS.getKey());
    }
    
    private static List<ResearchRequirement> items(BootstrapContext<IResearchEntry> context, ResourceKey<Item> item) {
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        return List.of(new ResearchRequirement(
            HolderSet.direct(items.getOrThrow(item)), DataComponentPatch.EMPTY, 1));
    }
    
    private static AspectInstance aspect(HolderGetter<IAspect> aspects, ResourceKey<IAspect> aspect, int amount) {
        return new AspectInstance(aspects.getOrThrow(aspect), amount);
    }
    
    private static Price price(AspectList aspects) {
        return new Price(aspects, List.of());
    }
    
    private static Price cost(AspectInstance... aspects) {
        return price(AspectList.ofEntries(List.of(aspects)));
    }
    
    private static Set<ResearchParent> parents(ResourceLocation... ids) {
        return Arrays.stream(ids)
            .map(ResearchParent::of)
            .collect(Collectors.toCollection(() -> new LinkedHashSet<>(ids.length)));
    }
    
    private static void entry(BootstrapContext<IResearchEntry> context, ResourceLocation id,
                              ResourceKey<IResearchCategory> category, Cell cell, ResourceLocation icon,
                              Set<ResearchParent> parents, Set<ResearchEntryMeta> meta, Gate gate, Price price,
                              List<IResearchStage> stages) {
        entryWithIcons(context, id, category, cell, List.of(ResearchIcon.ofItem(icon)), parents, meta, gate, price, stages);
    }
    
    private static void entryWithIcons(BootstrapContext<IResearchEntry> context, ResourceLocation id,
                                       ResourceKey<IResearchCategory> category, Cell cell, List<ResearchIcon> icons,
                                       Set<ResearchParent> parents, Set<ResearchEntryMeta> meta, Gate gate, Price price,
                                       List<IResearchStage> stages) {
        Holder.Reference<IResearchCategory> categoryHolder =
            context.lookup(IResearchCategory.REGISTRY_KEY).getOrThrow(category);
        boolean gated = !id.getPath().contains("/");
        List<IResearchStage> adjusted = stages;
        if (gated) {
            IResearchStage first = stages.getFirst();
            List<IResearchStage> gatedStages = new ArrayList<>(stages);
            gatedStages.set(0, new ResearchStage(TEBladeResearchKeys.stage(id, 0), first.recipes(), first.construct(),
                price.obtain(), first.craft(), first.knowledge(),
                List.of(new KnowledgeReward(gate.type(), categoryHolder, 1)), first.requiredResearch(), first.warp()));
            adjusted = List.copyOf(gatedStages);
        }
        EnumSet<ResearchEntryMeta> flags = EnumSet.noneOf(ResearchEntryMeta.class);
        flags.addAll(meta);
        context.register(ResourceKey.create(IResearchEntry.REGISTRY_KEY, id), new ResearchEntry(
            categoryHolder, TEBladeResearchKeys.title(id), parents, Set.of(), cell.column(), cell.row(), adjusted,
            flags, icons, List.of(), price.aspects(), gate.complexity()));
    }
    
    private record Cell(int column, int row) {
    }
    
    private record Gate(KnowledgeType type, int complexity) {
        private static final Gate OBSERVATION = new Gate(KnowledgeType.OBSERVATION, 1);
        
        private static Gate theory(int complexity) {
            return new Gate(KnowledgeType.THEORY, complexity);
        }
    }
    
    private record Price(AspectList aspects, List<ResearchRequirement> obtain) {
        private static final Price FREE = new Price(AspectList.EMPTY, List.of());
    }
}
