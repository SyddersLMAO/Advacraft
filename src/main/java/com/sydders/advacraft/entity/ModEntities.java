package com.sydders.advacraft.entity;

import com.sydders.advacraft.Advacraft;
import com.sydders.advacraft.entity.custom.PenguinEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModEntities {

    private static final RegistryKey<EntityType<?>> PENGUIN_KEY =
            RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(Advacraft.MOD_ID, "penguin"));

    public static final EntityType<PenguinEntity> PENGUIN = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(Advacraft.MOD_ID, "penguin"),
            EntityType.Builder.create(PenguinEntity::new, SpawnGroup.CREATURE)
                    .dimensions(1f, 2.5f).build(PENGUIN_KEY));

    public static void registerModEntities() {
        Advacraft.LOGGER.info("Registering Mod Entities for " + Advacraft.MOD_ID);
    }
}
