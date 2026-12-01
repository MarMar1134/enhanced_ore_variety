package net.marmar.enhanced_ore_variety.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.marmar.enhanced_ore_variety.block.EOVBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class EOVBlockTagProvider extends FabricTagsProvider.BlockTagsProvider{
    public EOVBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                //Diorite
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_COAL_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_COPPER_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_IRON_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_GOLD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_LAPIS_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_REDSTONE_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_EMERALD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_DIAMOND_ORE))
                //Andesite
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_COAL_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_COPPER_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_IRON_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_GOLD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_LAPIS_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_REDSTONE_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_EMERALD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_DIAMOND_ORE))
                //Granite
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_COAL_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_COPPER_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_IRON_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_GOLD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_LAPIS_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_REDSTONE_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_EMERALD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_DIAMOND_ORE))
                //Tuff
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_COAL_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_COPPER_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_IRON_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_GOLD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_LAPIS_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_REDSTONE_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_EMERALD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_DIAMOND_ORE))
                //Blackstone
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_COAL_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_COPPER_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_IRON_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_GOLD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_LAPIS_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_REDSTONE_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_EMERALD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_DIAMOND_ORE));

        tag(BlockTags.NEEDS_STONE_TOOL)
                //Copper ores
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_COPPER_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_COPPER_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_COPPER_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_COPPER_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_COPPER_ORE))
                //Iron ores
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_IRON_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_IRON_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_IRON_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_IRON_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_IRON_ORE))
                //Lapis ores
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_LAPIS_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_LAPIS_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_LAPIS_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_LAPIS_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_LAPIS_ORE));

        tag(BlockTags.NEEDS_IRON_TOOL)
                //Gold ores (excluding blackstone)
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_GOLD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_GOLD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_GOLD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_GOLD_ORE))
                //Redstone ores
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_REDSTONE_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_REDSTONE_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_REDSTONE_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_REDSTONE_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_REDSTONE_ORE))
                //Emerald ores
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_EMERALD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_EMERALD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_EMERALD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_EMERALD_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_EMERALD_ORE))
                //Diamond ores
                .add(EOVBlocks.getRK(EOVBlocks.DIORITE_DIAMOND_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.ANDESITE_DIAMOND_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.GRANITE_DIAMOND_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.TUFF_DIAMOND_ORE))
                .add(EOVBlocks.getRK(EOVBlocks.BLACKSTONE_DIAMOND_ORE));
    }
}
