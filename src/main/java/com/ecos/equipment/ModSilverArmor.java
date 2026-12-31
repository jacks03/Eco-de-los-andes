
package com.ecos.equipment;

import com.ecos.ECOSDeLosAndes;

import java.util.Map;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public class ModSilverArmor {

    private static final TagKey<Item> REPAIRS_SILVER_ARMOR =
            TagKey.create(
                    Registries.ITEM,
                    ECOSDeLosAndes.id("repairs_silver_armor")
            );

    public static final ResourceKey<EquipmentAsset> SILVER_ASSET =
            ResourceKey.create(
                    EquipmentAssets.ROOT_ID,
                    ECOSDeLosAndes.id("plata")
            );

    public static final ArmorMaterial SILVER_ARMOR_MATERIAL =
            new ArmorMaterial(
                    13,
                    Map.of(
                            ArmorType.HELMET, 2,
                            ArmorType.CHESTPLATE, 5,
                            ArmorType.LEGGINGS, 4,
                            ArmorType.BOOTS, 2
                    ),
                    14,
                    SoundEvents.ARMOR_EQUIP_IRON,
                    0.0F,
                    0.0F,
                    REPAIRS_SILVER_ARMOR,
                    SILVER_ASSET
            );

    public static final Item CASCO_PLATA = register(
            "casco_plata", ArmorType.HELMET
    );

    public static final Item PECHERA_PLATA = register(
            "pechera_plata", ArmorType.CHESTPLATE
    );

    public static final Item PANTALONES_PLATA = register(
            "pantalones_plata", ArmorType.LEGGINGS
    );

    public static final Item BOTAS_PLATA = register(
            "botas_plata", ArmorType.BOOTS
    );

    private static Item register(String name, ArmorType type) {

        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                ECOSDeLosAndes.id(name)
        );

        Item.Properties properties = new Item.Properties()
                .setId(itemKey)
                .humanoidArmor(SILVER_ARMOR_MATERIAL, type);

        return Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                new Item(properties)
        );
    }

    public static void initialize() {

        CreativeModeTabEvents.modifyOutputEvent(
                CreativeModeTabs.COMBAT
        ).register(entries -> {
            entries.accept(CASCO_PLATA);
            entries.accept(PECHERA_PLATA);
            entries.accept(PANTALONES_PLATA);
            entries.accept(BOTAS_PLATA);
        });
    }
}
