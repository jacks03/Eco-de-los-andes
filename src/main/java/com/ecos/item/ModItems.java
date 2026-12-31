package com.ecos.item;

import com.ecos.ECOSDeLosAndes;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems {

    public static final Item FRAGMENTO_PLATA = register(
            "fragmento_plata"
    );

    public static final Item PLATA_BRUTA = register(
            "plata_bruta"
    );

    public static final Item LINGOTE_PLATA = register(
            "lingote_plata"
    );

    private static Item register(String name) {

        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                ECOSDeLosAndes.id(name)
        );

        Item item = new Item(
                new Item.Properties().setId(itemKey)
        );

        return Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                item
        );
    }

    public static void initialize() {

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(entries -> {
                    entries.accept(FRAGMENTO_PLATA);
                    entries.accept(PLATA_BRUTA);
                    entries.accept(LINGOTE_PLATA);
                });
    }
}