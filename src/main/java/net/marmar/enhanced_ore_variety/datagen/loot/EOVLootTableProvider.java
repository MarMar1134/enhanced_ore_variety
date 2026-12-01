package net.marmar.enhanced_ore_variety.datagen.loot;


import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.marmar.enhanced_ore_variety.block.EOVBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class EOVLootTableProvider extends FabricBlockLootSubProvider {
    public EOVLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        //Diorite
        add(EOVBlocks.DIORITE_COAL_ORE, createOreDrop(EOVBlocks.DIORITE_COAL_ORE, Items.COAL));
        add(EOVBlocks.DIORITE_COPPER_ORE, createCopperOreDrops(EOVBlocks.DIORITE_COPPER_ORE));
        add(EOVBlocks.DIORITE_IRON_ORE, createOreDrop(EOVBlocks.DIORITE_IRON_ORE, Items.RAW_IRON));
        add(EOVBlocks.DIORITE_GOLD_ORE, createOreDrop(EOVBlocks.DIORITE_GOLD_ORE, Items.RAW_GOLD));
        add(EOVBlocks.DIORITE_LAPIS_ORE, createLapisOreDrops(EOVBlocks.DIORITE_LAPIS_ORE));
        add(EOVBlocks.DIORITE_REDSTONE_ORE, createRedstoneOreDrops(EOVBlocks.DIORITE_REDSTONE_ORE));
        add(EOVBlocks.DIORITE_EMERALD_ORE, createOreDrop(EOVBlocks.DIORITE_EMERALD_ORE, Items.EMERALD));
        add(EOVBlocks.DIORITE_DIAMOND_ORE, createOreDrop(EOVBlocks.DIORITE_DIAMOND_ORE, Items.DIAMOND));

        //Andesite
        add(EOVBlocks.ANDESITE_COAL_ORE, createOreDrop(EOVBlocks.ANDESITE_COAL_ORE, Items.COAL));
        add(EOVBlocks.ANDESITE_COPPER_ORE, createCopperOreDrops(EOVBlocks.ANDESITE_COPPER_ORE));
        add(EOVBlocks.ANDESITE_IRON_ORE, createOreDrop(EOVBlocks.ANDESITE_IRON_ORE, Items.RAW_IRON));
        add(EOVBlocks.ANDESITE_GOLD_ORE, createOreDrop(EOVBlocks.ANDESITE_GOLD_ORE, Items.RAW_GOLD));
        add(EOVBlocks.ANDESITE_LAPIS_ORE, createLapisOreDrops(EOVBlocks.ANDESITE_LAPIS_ORE));
        add(EOVBlocks.ANDESITE_REDSTONE_ORE, createRedstoneOreDrops(EOVBlocks.ANDESITE_REDSTONE_ORE));
        add(EOVBlocks.ANDESITE_EMERALD_ORE, createOreDrop(EOVBlocks.ANDESITE_EMERALD_ORE, Items.EMERALD));
        add(EOVBlocks.ANDESITE_DIAMOND_ORE, createOreDrop(EOVBlocks.ANDESITE_DIAMOND_ORE, Items.DIAMOND));

        //Granite
        add(EOVBlocks.GRANITE_COAL_ORE, createOreDrop(EOVBlocks.GRANITE_COAL_ORE, Items.COAL));
        add(EOVBlocks.GRANITE_COPPER_ORE, createCopperOreDrops(EOVBlocks.GRANITE_COPPER_ORE));
        add(EOVBlocks.GRANITE_IRON_ORE, createOreDrop(EOVBlocks.GRANITE_IRON_ORE, Items.RAW_IRON));
        add(EOVBlocks.GRANITE_GOLD_ORE, createOreDrop(EOVBlocks.GRANITE_GOLD_ORE, Items.RAW_GOLD));
        add(EOVBlocks.GRANITE_LAPIS_ORE, createLapisOreDrops(EOVBlocks.GRANITE_LAPIS_ORE));
        add(EOVBlocks.GRANITE_REDSTONE_ORE, createRedstoneOreDrops(EOVBlocks.GRANITE_REDSTONE_ORE));
        add(EOVBlocks.GRANITE_EMERALD_ORE, createOreDrop(EOVBlocks.GRANITE_EMERALD_ORE, Items.EMERALD));
        add(EOVBlocks.GRANITE_DIAMOND_ORE, createOreDrop(EOVBlocks.GRANITE_DIAMOND_ORE, Items.DIAMOND));

        //Tuff
        add(EOVBlocks.TUFF_COAL_ORE, createOreDrop(EOVBlocks.TUFF_COAL_ORE, Items.COAL));
        add(EOVBlocks.TUFF_COPPER_ORE, createCopperOreDrops(EOVBlocks.TUFF_COPPER_ORE));
        add(EOVBlocks.TUFF_IRON_ORE, createOreDrop(EOVBlocks.TUFF_IRON_ORE, Items.RAW_IRON));
        add(EOVBlocks.TUFF_GOLD_ORE, createOreDrop(EOVBlocks.TUFF_GOLD_ORE, Items.RAW_GOLD));
        add(EOVBlocks.TUFF_LAPIS_ORE, createLapisOreDrops(EOVBlocks.TUFF_LAPIS_ORE));
        add(EOVBlocks.TUFF_REDSTONE_ORE, createRedstoneOreDrops(EOVBlocks.TUFF_REDSTONE_ORE));
        add(EOVBlocks.TUFF_EMERALD_ORE, createOreDrop(EOVBlocks.TUFF_EMERALD_ORE, Items.EMERALD));
        add(EOVBlocks.TUFF_DIAMOND_ORE, createOreDrop(EOVBlocks.TUFF_DIAMOND_ORE, Items.DIAMOND));

        //Blackstone
        add(EOVBlocks.BLACKSTONE_COAL_ORE, createOreDrop(EOVBlocks.BLACKSTONE_COAL_ORE, Items.COAL));
        add(EOVBlocks.BLACKSTONE_COPPER_ORE, createCopperOreDrops(EOVBlocks.BLACKSTONE_COPPER_ORE));
        add(EOVBlocks.BLACKSTONE_IRON_ORE, createOreDrop(EOVBlocks.BLACKSTONE_IRON_ORE, Items.RAW_IRON));
        add(EOVBlocks.BLACKSTONE_GOLD_ORE, createNetherGoldOreDrops(EOVBlocks.BLACKSTONE_GOLD_ORE));
        add(EOVBlocks.BLACKSTONE_LAPIS_ORE, createLapisOreDrops(EOVBlocks.BLACKSTONE_LAPIS_ORE));
        add(EOVBlocks.BLACKSTONE_REDSTONE_ORE, createRedstoneOreDrops(EOVBlocks.BLACKSTONE_REDSTONE_ORE));
        add(EOVBlocks.BLACKSTONE_EMERALD_ORE, createOreDrop(EOVBlocks.BLACKSTONE_EMERALD_ORE, Items.EMERALD));
        add(EOVBlocks.BLACKSTONE_DIAMOND_ORE, createOreDrop(EOVBlocks.BLACKSTONE_DIAMOND_ORE, Items.DIAMOND));
    }

    private LootTable.Builder createNetherGoldOreDrops(Block pBlock){
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        
        return this.createSilkTouchDispatchTable(pBlock, this.applyExplosionDecay(pBlock, LootItem.lootTableItem(Items.GOLD_NUGGET)
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5)))
                .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE))))
        );
    }
}
