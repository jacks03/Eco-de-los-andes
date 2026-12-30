package com.ecos.item;

import com.ecos.ECOSDeLosAndes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
public class ModItemIds {
    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(
                Registries.ITEM,
                ECOSDeLosAndes.id(name)
        );
    }

}
