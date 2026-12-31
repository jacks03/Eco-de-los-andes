package com.ecos.block;

import com.ecos.ECOSDeLosAndes;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {

    public static final Block BLOQUE_PLATA = register(
            "bloque_plata",
            Block::new,
            BlockBehaviour.Properties.of()
                    .strength(5.0F, 6.0F)
                    .requiresCorrectToolForDrops()
    );

    public static final Block PLATA_ORE = register(
            "plata_ore",
            Block::new,
            BlockBehaviour.Properties.of()
                    .strength(3.0F, 3.0F)
                    .requiresCorrectToolForDrops()
    );

    public static final Block DEEPSLATE_PLATA_ORE = register(
            "deepslate_plata_ore",
            Block::new,
            BlockBehaviour.Properties.of()
                    .strength(4.5F, 3.0F)
                    .requiresCorrectToolForDrops()
    );

    private static Block register(
            String name,
            java.util.function.Function<BlockBehaviour.Properties, Block> factory,
            BlockBehaviour.Properties properties
    ) {
        ResourceKey<Block> blockKey = ResourceKey.create(
                Registries.BLOCK,
                ECOSDeLosAndes.id(name)
        );

        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                ECOSDeLosAndes.id(name)
        );

        Block block = factory.apply(properties.setId(blockKey));

        Registry.register(
                BuiltInRegistries.BLOCK,
                blockKey,
                block
        );

        BlockItem blockItem = new BlockItem(
                block,
                new Item.Properties()
                        .setId(itemKey)
                        .useBlockDescriptionPrefix()
        );

        Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                blockItem
        );

        return block;
    }

    public static void initialize() {

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS)
                .register(entries -> {
                    entries.accept(BLOQUE_PLATA.asItem());
                    entries.accept(PLATA_ORE.asItem());
                    entries.accept(DEEPSLATE_PLATA_ORE.asItem());
                });

    }
}