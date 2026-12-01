package net.marmar.enhanced_ore_variety.datagen.recipe;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.marmar.enhanced_ore_variety.block.EOVBlocks;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class EOVRecipeProvider extends FabricRecipeProvider {
    private static final List<ItemLike> COAL_ORES;
    private static final List<ItemLike> COPPER_ORES;
    private static final List<ItemLike> IRON_ORES;
    private static final List<ItemLike> GOLD_ORES;
    private static final List<ItemLike> LAPIS_ORES;
    private static final List<ItemLike> REDSTONE_ORES;
    private static final List<ItemLike> EMERALD_ORES;
    private static final List<ItemLike> DIAMOND_ORES;

    public EOVRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                //Smelting
                oreSmelting(COAL_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.COAL, 0.1f, 200, "coal_ore");
                oreSmelting(COPPER_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.COPPER_INGOT, 0.7f, 200, "copper_ore");
                oreSmelting(IRON_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.IRON_INGOT, 0.7f, 200, "iron_ore");
                oreSmelting(GOLD_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.GOLD_INGOT, 1f, 200, "gold_ore");
                oreSmelting(LAPIS_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.LAPIS_LAZULI, 0.2f, 200, "lapis_ore");
                oreSmelting(REDSTONE_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.REDSTONE, 0.7f, 200, "redstone_ore");
                oreSmelting(EMERALD_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.EMERALD, 1f, 200, "emerald_ore");
                oreSmelting(DIAMOND_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.DIAMOND, 1f, 200, "diamond_ore");

                //Blasting
                oreBlasting(COAL_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.COAL, 0.1f, 100, "coal_ore");
                oreBlasting(COPPER_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.COPPER_INGOT, 0.7f, 100, "copper_ore");
                oreBlasting(IRON_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.IRON_INGOT, 0.7f, 100, "iron_ore");
                oreBlasting(GOLD_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.GOLD_INGOT, 1f, 100, "gold_ore");
                oreBlasting(LAPIS_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.LAPIS_LAZULI, 0.2f, 100, "lapis_ore");
                oreBlasting(REDSTONE_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.REDSTONE, 0.7f, 100, "redstone_ore");
                oreBlasting(EMERALD_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.EMERALD, 1f, 100, "emerald_ore");
                oreBlasting(DIAMOND_ORES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.DIAMOND, 1f, 100, "diamond_ore");
            }
        };
    }

    @Override
    public String getName() {
        return "Enhanced Ore Variety recipes";
    }
    
    static {
        COAL_ORES = List.of(
                EOVBlocks.DIORITE_COAL_ORE,
                EOVBlocks.ANDESITE_COAL_ORE,
                EOVBlocks.GRANITE_COAL_ORE,
                EOVBlocks.TUFF_COAL_ORE,
                EOVBlocks.BLACKSTONE_COAL_ORE
        );
        COPPER_ORES = List.of(
                EOVBlocks.DIORITE_COPPER_ORE,
                EOVBlocks.ANDESITE_COPPER_ORE,
                EOVBlocks.GRANITE_COPPER_ORE,
                EOVBlocks.TUFF_COPPER_ORE,
                EOVBlocks.BLACKSTONE_COPPER_ORE
        );
        IRON_ORES = List.of(
                EOVBlocks.DIORITE_IRON_ORE,
                EOVBlocks.ANDESITE_IRON_ORE,
                EOVBlocks.GRANITE_IRON_ORE,
                EOVBlocks.TUFF_IRON_ORE,
                EOVBlocks.BLACKSTONE_IRON_ORE
        );
        GOLD_ORES = List.of(
                EOVBlocks.DIORITE_GOLD_ORE,
                EOVBlocks.ANDESITE_GOLD_ORE,
                EOVBlocks.GRANITE_GOLD_ORE,
                EOVBlocks.TUFF_GOLD_ORE,
                EOVBlocks.BLACKSTONE_GOLD_ORE
        );
        LAPIS_ORES = List.of(
                EOVBlocks.DIORITE_LAPIS_ORE,
                EOVBlocks.ANDESITE_LAPIS_ORE,
                EOVBlocks.GRANITE_LAPIS_ORE,
                EOVBlocks.TUFF_LAPIS_ORE,
                EOVBlocks.BLACKSTONE_LAPIS_ORE
        );
        REDSTONE_ORES = List.of(
                EOVBlocks.DIORITE_REDSTONE_ORE,
                EOVBlocks.ANDESITE_REDSTONE_ORE,
                EOVBlocks.GRANITE_REDSTONE_ORE,
                EOVBlocks.TUFF_REDSTONE_ORE,
                EOVBlocks.BLACKSTONE_REDSTONE_ORE
        );
        EMERALD_ORES = List.of(
                EOVBlocks.DIORITE_EMERALD_ORE,
                EOVBlocks.ANDESITE_EMERALD_ORE,
                EOVBlocks.GRANITE_EMERALD_ORE,
                EOVBlocks.TUFF_EMERALD_ORE,
                EOVBlocks.BLACKSTONE_EMERALD_ORE
        );
        DIAMOND_ORES = List.of(
                EOVBlocks.DIORITE_DIAMOND_ORE,
                EOVBlocks.ANDESITE_DIAMOND_ORE,
                EOVBlocks.GRANITE_DIAMOND_ORE,
                EOVBlocks.TUFF_DIAMOND_ORE,
                EOVBlocks.BLACKSTONE_DIAMOND_ORE
        );
    }


}
