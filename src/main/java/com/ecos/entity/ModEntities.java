
package com.ecos.entity;

import com.ecos.ECOSDeLosAndes;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public class ModEntities {

    public static final EntityType<CondorEntity> CONDOR_ANDINO = register();

    private static EntityType<CondorEntity> register() {

        ResourceKey<EntityType<?>> entityKey = ResourceKey.create(
                Registries.ENTITY_TYPE,
                ECOSDeLosAndes.id("condor_andino")
        );

        EntityType<CondorEntity> entityType = EntityType.Builder.of(
                        CondorEntity::new,
                        MobCategory.CREATURE
                )
                .sized(1.4F, 1.2F)
                .build(entityKey);

        return Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                entityKey,
                entityType
        );
    }

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(
                CONDOR_ANDINO,
                CondorEntity.createAttributes()
        );
    }
}
