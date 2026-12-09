package com.mortisona.shadowwar.entity;

import com.mortisona.shadowwar.ShadowWarMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public final class ShadowWarEntities {
    private static final RegistryKey<EntityType<?>> TEMIZ_KEY = RegistryKey.of(
            RegistryKeys.ENTITY_TYPE,
            ShadowWarMod.id("temiz")
    );

    public static final EntityType<TemizEntity> TEMIZ = Registry.register(
            Registries.ENTITY_TYPE,
            ShadowWarMod.id("temiz"),
            EntityType.Builder.create(TemizEntity::new, SpawnGroup.CREATURE)
                    .dimensions(0.6F, 1.95F)
                    .maxTrackingRange(32)
                    .trackingTickInterval(2)
                    .build(TEMIZ_KEY)
    );

    private ShadowWarEntities() {}

    public static void register() {
        FabricDefaultAttributeRegistry.register(
                TEMIZ,
                MobEntity.createMobAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 20.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.16)
                        .add(EntityAttributes.FOLLOW_RANGE, 24.0)
        );
    }
}
