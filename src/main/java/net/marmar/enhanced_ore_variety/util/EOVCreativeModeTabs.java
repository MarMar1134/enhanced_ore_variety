package net.marmar.enhanced_ore_variety.util;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.marmar.enhanced_ore_variety.EnhancedOreVariety;
import net.marmar.enhanced_ore_variety.block.EOVBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class EOVCreativeModeTabs {
    public static final CreativeModeTab ENHANCED_ORES = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, "enhanced_ores"),
            FabricCreativeModeTab.builder().title(Component.translatable("tab." + EnhancedOreVariety.MOD_ID + "enhanced_ores"))
                    .icon(() -> new ItemStack(EOVBlocks.GRANITE_DIAMOND_ORE))
                    .displayItems(((context, output) -> {
                        //Diorite
                        output.accept(EOVBlocks.DIORITE_COAL_ORE);
                        output.accept(EOVBlocks.DIORITE_COPPER_ORE);
                        output.accept(EOVBlocks.DIORITE_IRON_ORE);
                        output.accept(EOVBlocks.DIORITE_GOLD_ORE);
                        output.accept(EOVBlocks.DIORITE_LAPIS_ORE);
                        output.accept(EOVBlocks.DIORITE_REDSTONE_ORE);
                        output.accept(EOVBlocks.DIORITE_EMERALD_ORE);
                        output.accept(EOVBlocks.DIORITE_DIAMOND_ORE);
                        
                        //Andesite
                        output.accept(EOVBlocks.ANDESITE_COAL_ORE);
                        output.accept(EOVBlocks.ANDESITE_COPPER_ORE);
                        output.accept(EOVBlocks.ANDESITE_IRON_ORE);
                        output.accept(EOVBlocks.ANDESITE_GOLD_ORE);
                        output.accept(EOVBlocks.ANDESITE_LAPIS_ORE);
                        output.accept(EOVBlocks.ANDESITE_REDSTONE_ORE);
                        output.accept(EOVBlocks.ANDESITE_EMERALD_ORE);
                        output.accept(EOVBlocks.ANDESITE_DIAMOND_ORE);
                        
                        //Granite
                        output.accept(EOVBlocks.GRANITE_COAL_ORE);
                        output.accept(EOVBlocks.GRANITE_COPPER_ORE);
                        output.accept(EOVBlocks.GRANITE_IRON_ORE);
                        output.accept(EOVBlocks.GRANITE_GOLD_ORE);
                        output.accept(EOVBlocks.GRANITE_LAPIS_ORE);
                        output.accept(EOVBlocks.GRANITE_REDSTONE_ORE);
                        output.accept(EOVBlocks.GRANITE_EMERALD_ORE);
                        output.accept(EOVBlocks.GRANITE_DIAMOND_ORE);
                        
                        //Tuff
                        output.accept(EOVBlocks.TUFF_COAL_ORE);
                        output.accept(EOVBlocks.TUFF_COPPER_ORE);
                        output.accept(EOVBlocks.TUFF_IRON_ORE);
                        output.accept(EOVBlocks.TUFF_GOLD_ORE);
                        output.accept(EOVBlocks.TUFF_LAPIS_ORE);
                        output.accept(EOVBlocks.TUFF_REDSTONE_ORE);
                        output.accept(EOVBlocks.TUFF_EMERALD_ORE);
                        output.accept(EOVBlocks.TUFF_DIAMOND_ORE);
                        
                        //Blackstone
                        output.accept(EOVBlocks.BLACKSTONE_COAL_ORE);
                        output.accept(EOVBlocks.BLACKSTONE_COPPER_ORE);
                        output.accept(EOVBlocks.BLACKSTONE_IRON_ORE);
                        output.accept(EOVBlocks.BLACKSTONE_GOLD_ORE);
                        output.accept(EOVBlocks.BLACKSTONE_LAPIS_ORE);
                        output.accept(EOVBlocks.BLACKSTONE_REDSTONE_ORE);
                        output.accept(EOVBlocks.BLACKSTONE_EMERALD_ORE);
                        output.accept(EOVBlocks.BLACKSTONE_DIAMOND_ORE);
                    }))
                    .build());

    public static void registerCreativeModeTabs() {
        EnhancedOreVariety.LOGGER.info("Registering Creative Mode Tabs for " + EnhancedOreVariety.MOD_ID);
    }
}
