package com.ecos.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ModItems {

    public static final Item FRAGMENTO_PLATA = register(
            ModItemIds.create("fragmento_plata"),
            Item::new,
            new Item.Properties()
    );

    private static Item register(
            net.minecraft.resources.ResourceKey<Item> itemKey,
            java.util.function.Function<Item.Properties, Item> factory,
            Item.Properties properties
    ) {
        Item item = factory.apply(properties.setId(itemKey));

        Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                item
        );

        return item;
    }

    public static void initialize() {

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(entries ->
                        entries.accept(new ItemStack(FRAGMENTO_PLATA))
                );

    }
}