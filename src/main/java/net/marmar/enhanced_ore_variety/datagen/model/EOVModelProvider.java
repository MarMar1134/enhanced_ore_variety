package net.marmar.enhanced_ore_variety.datagen.model;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.marmar.enhanced_ore_variety.block.EOVBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;

public class EOVModelProvider extends FabricModelProvider {
    public EOVModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        //Diorite
        blockStateModelGenerator.createTrivialCube(EOVBlocks.DIORITE_COAL_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.DIORITE_COPPER_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.DIORITE_IRON_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.DIORITE_GOLD_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.DIORITE_LAPIS_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.DIORITE_REDSTONE_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.DIORITE_EMERALD_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.DIORITE_DIAMOND_ORE);
        
        //Andesite
        blockStateModelGenerator.createTrivialCube(EOVBlocks.ANDESITE_COAL_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.ANDESITE_COPPER_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.ANDESITE_IRON_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.ANDESITE_GOLD_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.ANDESITE_LAPIS_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.ANDESITE_REDSTONE_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.ANDESITE_EMERALD_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.ANDESITE_DIAMOND_ORE);
        
        //Granite
        blockStateModelGenerator.createTrivialCube(EOVBlocks.GRANITE_COAL_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.GRANITE_COPPER_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.GRANITE_IRON_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.GRANITE_GOLD_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.GRANITE_LAPIS_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.GRANITE_REDSTONE_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.GRANITE_EMERALD_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.GRANITE_DIAMOND_ORE);
        
        //Tuff
        blockStateModelGenerator.createTrivialCube(EOVBlocks.TUFF_COAL_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.TUFF_COPPER_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.TUFF_IRON_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.TUFF_GOLD_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.TUFF_LAPIS_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.TUFF_REDSTONE_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.TUFF_EMERALD_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.TUFF_DIAMOND_ORE);
        
        //Blackstone
        blockStateModelGenerator.createTrivialCube(EOVBlocks.BLACKSTONE_COAL_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.BLACKSTONE_COPPER_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.BLACKSTONE_IRON_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.BLACKSTONE_GOLD_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.BLACKSTONE_LAPIS_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.BLACKSTONE_REDSTONE_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.BLACKSTONE_EMERALD_ORE);
        blockStateModelGenerator.createTrivialCube(EOVBlocks.BLACKSTONE_DIAMOND_ORE);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }
}
