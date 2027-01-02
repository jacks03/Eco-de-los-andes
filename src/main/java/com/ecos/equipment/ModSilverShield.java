package com.ecos.equipment;

import com.ecos.ECOSDeLosAndes;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import java.util.Optional;
import java.util.List;

public class ModSilverShield {

    private static final TagKey<Item> REPAIRS_SILVER_SHIELD =
            TagKey.create(
                    Registries.ITEM,
                    ECOSDeLosAndes.id("repairs_silver_shield")
            );

    public static final Item ESCUDO_PLATA = register();

    private static Item register() {

        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                ECOSDeLosAndes.id("escudo_plata")
        );

        Item.Properties properties = new Item.Properties()
                .setId(itemKey)
                .durability(420)
                .component(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY)
                .repairable(REPAIRS_SILVER_SHIELD)
                .equippableUnswappable(EquipmentSlot.OFFHAND)
                .delayedComponent(
                        DataComponents.BLOCKS_ATTACKS,
                        context -> new BlocksAttacks(
                                0.25F,
                                1.0F,
                                List.of(
                                        new BlocksAttacks.DamageReduction(
                                                90.0F,
                                                Optional.empty(),
                                                0.0F,
                                                1.0F
                                        )
                                ),
                                new BlocksAttacks.ItemDamageFunction(3.0F, 1.0F, 1.0F),
                                Optional.of(context.getOrThrow(DamageTypeTags.BYPASSES_SHIELD)),
                                Optional.of(SoundEvents.SHIELD_BLOCK),
                                Optional.of(SoundEvents.SHIELD_BREAK)
                        )
                )
                .component(DataComponents.BREAK_SOUND, SoundEvents.SHIELD_BREAK);

        return Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                new ShieldItem(properties)
        );
    }

    public static void initialize() {

        CreativeModeTabEvents.modifyOutputEvent(
                CreativeModeTabs.COMBAT
        ).register(entries -> {
            entries.accept(ESCUDO_PLATA);
        });
    }
}