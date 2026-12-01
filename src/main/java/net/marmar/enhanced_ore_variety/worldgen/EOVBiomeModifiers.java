package net.marmar.enhanced_ore_variety.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.marmar.enhanced_ore_variety.EnhancedOreVariety;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.function.Predicate;

public class EOVBiomeModifiers {
    private static final GenerationStep.Decoration ORES = GenerationStep.Decoration.UNDERGROUND_ORES;

    public static void InitializeBiomeModifications() {
        removeVanillaOres();
        addEnhancedOres();
    }

    private static void removeVanillaOres() {
        remove("remove_overworld_ores", BiomeSelectors.foundInOverworld(),
                OrePlacements.ORE_COPPER, OrePlacements.ORE_COPPER_LARGE,
                OrePlacements.ORE_COAL_UPPER, OrePlacements.ORE_COAL_LOWER,
                OrePlacements.ORE_IRON_UPPER, OrePlacements.ORE_IRON_MIDDLE, OrePlacements.ORE_IRON_SMALL,
                OrePlacements.ORE_GOLD_EXTRA, OrePlacements.ORE_GOLD, OrePlacements.ORE_GOLD_LOWER,
                OrePlacements.ORE_REDSTONE, OrePlacements.ORE_REDSTONE_LOWER,
                OrePlacements.ORE_LAPIS, OrePlacements.ORE_LAPIS_BURIED,
                OrePlacements.ORE_EMERALD,
                OrePlacements.ORE_DIAMOND, OrePlacements.ORE_DIAMOND_LARGE, OrePlacements.ORE_DIAMOND_BURIED);

        remove("remove_nether_ores", BiomeSelectors.foundInTheNether(), OrePlacements.ORE_GOLD_NETHER);
    }

    private static void addEnhancedOres() {
        add(BiomeSelectors.foundInOverworld(),
                EOVPlacedFeatures.COPPER_ORES_PLACED, EOVPlacedFeatures.LARGE_COPPER_ORES_PLACED,
                EOVPlacedFeatures.UPPER_COAL_ORES_PLACED, EOVPlacedFeatures.LOWER_COAL_ORES_PLACED,
                EOVPlacedFeatures.UPPER_IRON_ORES_PLACED, EOVPlacedFeatures.MIDDLE_IRON_ORES_PLACED,
                EOVPlacedFeatures.SMALL_IRON_ORES_PLACED,
                EOVPlacedFeatures.GOLD_ORES_PLACED, EOVPlacedFeatures.LOWER_GOLD_ORES_PLACED,
                EOVPlacedFeatures.REDSTONE_ORES_PLACED, EOVPlacedFeatures.LOWER_REDSTONE_ORES_PLACED,
                EOVPlacedFeatures.LAPIS_ORES_PLACED, EOVPlacedFeatures.LAPIS_BURIED_ORES_PLACED,
                EOVPlacedFeatures.DIAMOND_ORES_PLACED, EOVPlacedFeatures.LARGE_DIAMOND_ORES_PLACED,
                EOVPlacedFeatures.BURIED_DIAMOND_ORES_PLACED);

        add(BiomeSelectors.tag(BiomeTags.IS_BADLANDS), EOVPlacedFeatures.EXTRA_GOLD_ORES_PLACED);
        add(BiomeSelectors.tag(BiomeTags.IS_MOUNTAIN), EOVPlacedFeatures.EMERALD_ORES_PLACED);
        add(BiomeSelectors.foundInTheNether(), EOVPlacedFeatures.NETHER_GOLD_ORES_PLACED);
    }

    @SafeVarargs
    private static void remove(String name, Predicate<BiomeSelectionContext> selector, ResourceKey<PlacedFeature>... features) {
        BiomeModifications.create(Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name))
                .add(ModificationPhase.REMOVALS, selector, context -> {
                    for (ResourceKey<PlacedFeature> feature : features) {
                        context.getGenerationSettings().removeFeature(ORES, feature);
                    }
                });
    }

    @SafeVarargs
    private static void add(Predicate<BiomeSelectionContext> selector, ResourceKey<PlacedFeature>... features) {
        for (ResourceKey<PlacedFeature> feature : features) {
            BiomeModifications.addFeature(selector, ORES, feature);
        }
    }
}