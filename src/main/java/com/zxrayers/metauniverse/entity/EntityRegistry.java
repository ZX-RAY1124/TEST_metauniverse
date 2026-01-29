package com.zxrayers.metauniverse.entity;

import com.zxrayers.metauniverse.MetaUniverse;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;


public class EntityRegistry {
    public static final EntityType<ThrowFireworkEntity> THROW_FIREWORK = Registry.register(
            Registries.ENTITY_TYPE,
            key.THROW_FIREWORK,
            EntityType.Builder
                    .<ThrowFireworkEntity>create(ThrowFireworkEntity::new, SpawnGroup.MISC)
                    .build(key.THROW_FIREWORK)
    );



    public static void init(){
        MetaUniverse.LOGGER.info("[MOD] Register Entity...");
        ModEntityFactories.init();
    }
}

class key{
    public static final RegistryKey<EntityType<?>> THROW_FIREWORK = RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of("metauniverse","throwable_firework"));
}
