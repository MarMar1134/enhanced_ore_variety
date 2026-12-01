package net.marmar.enhanced_ore_variety.block;

import net.marmar.enhanced_ore_variety.EnhancedOreVariety;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.RedStoneOreBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Consumer;
import java.util.function.Function;

public class EOVBlocks {
    //Diorite variants
    public static final Block DIORITE_COAL_ORE = registerBlock("diorite_coal_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 2), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block DIORITE_COPPER_ORE = registerBlock("diorite_copper_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block DIORITE_IRON_ORE = registerBlock("diorite_iron_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block DIORITE_GOLD_ORE = registerBlock("diorite_gold_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block DIORITE_LAPIS_ORE = registerBlock("diorite_lapis_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block DIORITE_REDSTONE_ORE = registerBlock("diorite_redstone_ore",
            properties -> new RedStoneOreBlock(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block DIORITE_EMERALD_ORE = registerBlock("diorite_emerald_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block DIORITE_DIAMOND_ORE = registerBlock("diorite_diamond_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));

    //Andesite variants
    public static final Block ANDESITE_COAL_ORE = registerBlock("andesite_coal_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 2), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block ANDESITE_COPPER_ORE = registerBlock("andesite_copper_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block ANDESITE_IRON_ORE = registerBlock("andesite_iron_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block ANDESITE_GOLD_ORE = registerBlock("andesite_gold_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block ANDESITE_LAPIS_ORE = registerBlock("andesite_lapis_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block ANDESITE_REDSTONE_ORE = registerBlock("andesite_redstone_ore",
            properties -> new RedStoneOreBlock(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block ANDESITE_EMERALD_ORE = registerBlock("andesite_emerald_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block ANDESITE_DIAMOND_ORE = registerBlock("andesite_diamond_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));

    //Granite variants
    public static final Block GRANITE_COAL_ORE = registerBlock("granite_coal_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 2), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block GRANITE_COPPER_ORE = registerBlock("granite_copper_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block GRANITE_IRON_ORE = registerBlock("granite_iron_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block GRANITE_GOLD_ORE = registerBlock("granite_gold_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block GRANITE_LAPIS_ORE = registerBlock("granite_lapis_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block GRANITE_REDSTONE_ORE = registerBlock("granite_redstone_ore",
            properties -> new RedStoneOreBlock(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block GRANITE_EMERALD_ORE = registerBlock("granite_emerald_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block GRANITE_DIAMOND_ORE = registerBlock("granite_diamond_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));

    //Tuff variants
    public static final Block TUFF_COAL_ORE = registerBlock("tuff_coal_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 2), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block TUFF_COPPER_ORE = registerBlock("tuff_copper_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block TUFF_IRON_ORE = registerBlock("tuff_iron_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block TUFF_GOLD_ORE = registerBlock("tuff_gold_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block TUFF_LAPIS_ORE = registerBlock("tuff_lapis_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block TUFF_REDSTONE_ORE = registerBlock("tuff_redstone_ore",
            properties -> new RedStoneOreBlock(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block TUFF_EMERALD_ORE = registerBlock("tuff_emerald_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block TUFF_DIAMOND_ORE = registerBlock("tuff_diamond_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));

    //Blackstone
    public static final Block BLACKSTONE_COAL_ORE = registerBlock("blackstone_coal_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 2), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block BLACKSTONE_COPPER_ORE = registerBlock("blackstone_copper_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block BLACKSTONE_IRON_ORE = registerBlock("blackstone_iron_ore",
            properties -> new Block(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block BLACKSTONE_GOLD_ORE = registerBlock("blackstone_gold_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 1), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block BLACKSTONE_LAPIS_ORE = registerBlock("blackstone_lapis_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block BLACKSTONE_REDSTONE_ORE = registerBlock("blackstone_redstone_ore",
            properties -> new RedStoneOreBlock(properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block BLACKSTONE_EMERALD_ORE = registerBlock("blackstone_emerald_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));
    public static final Block BLACKSTONE_DIAMOND_ORE = registerBlock("blackstone_diamond_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties.strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));

    //Helper methods
    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, Component... tooltips) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name))));
        registerBlockItem(name, toRegister, tooltips);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block, Component... tooltips) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name)))) {
                    @Override
                    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                        for(var component : tooltips) {
                            builder.accept(component);
                        }
                        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                    }
                });
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name))));
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name), toRegister);
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EnhancedOreVariety.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        EnhancedOreVariety.LOGGER.info("Registering Blocks for " + EnhancedOreVariety.MOD_ID);
    }
}
