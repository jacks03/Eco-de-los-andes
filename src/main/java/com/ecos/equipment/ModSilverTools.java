
package com.ecos.equipment;

import com.ecos.ECOSDeLosAndes;

import java.util.function.UnaryOperator;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Items;

public class ModSilverTools {

    private static final TagKey<Item> REPAIRS_SILVER_TOOLS =
            TagKey.create(
                    Registries.ITEM,
                    ECOSDeLosAndes.id("repairs_silver_tools")
            );

    public static final ToolMaterial SILVER_TOOL_MATERIAL =
            new ToolMaterial(
                    BlockTags.INCORRECT_FOR_IRON_TOOL,
                    190,
                    7.0F,
                    2.0F,
                    14,
                    REPAIRS_SILVER_TOOLS
            );

    public static final Item ESPADA_PLATA = register(
            "espada_plata",
            properties -> properties.sword(
                    SILVER_TOOL_MATERIAL, 3.0F, -2.4F
            )
    );

    public static final Item PICO_PLATA = register(
            "pico_plata",
            properties -> properties.pickaxe(
                    SILVER_TOOL_MATERIAL, 1.0F, -2.8F
            )
    );

    public static final Item HACHA_PLATA = register(
            "hacha_plata",
            properties -> properties.axe(
                    SILVER_TOOL_MATERIAL, 5.0F, -3.1F
            )
    );

    public static final Item PALA_PLATA = register(
            "pala_plata",
            properties -> properties.shovel(
                    SILVER_TOOL_MATERIAL, 1.5F, -3.0F
            )
    );

    public static final Item AZADA_PLATA = register(
            "azada_plata",
            properties -> properties.hoe(
                    SILVER_TOOL_MATERIAL, -2.0F, -1.0F
            )
    );

    private static Item register(
            String name,
            UnaryOperator<Item.Properties> settingsModifier
    ) {
        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                ECOSDeLosAndes.id(name)
        );

        Item.Properties properties = new Item.Properties()
                .setId(itemKey);

        Item item = new Item(settingsModifier.apply(properties));

        return Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                item
        );
    }

    public static void initialize() {

        CreativeModeTabEvents.modifyOutputEvent(
                CreativeModeTabs.TOOLS_AND_UTILITIES
        ).register(entries -> {
            entries.accept(ESPADA_PLATA);
            entries.accept(PICO_PLATA);
            entries.accept(HACHA_PLATA);
            entries.accept(PALA_PLATA);
            entries.accept(AZADA_PLATA);
        });
    }
}
