package com.sydders.advacraft.item;

import com.sydders.advacraft.Advacraft;
import com.sydders.advacraft.util.ModTags;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.EnumMap;

public class ModArmorMaterials {

    static RegistryKey<? extends Registry<EquipmentAsset>> REGISTRY_KEY = RegistryKey.ofRegistry(Identifier.ofVanilla("equipment_asset"));
    public static final RegistryKey<EquipmentAsset> ADAMANTITE_KEY = RegistryKey.of(REGISTRY_KEY, Identifier.of(Advacraft.MOD_ID, "adamantite"));

    public static final ArmorMaterial ADAMANTITE_ARMOR_MATERIAL = new ArmorMaterial(500, Util.make(new EnumMap<>(EquipmentType.class), map -> {
        map.put(EquipmentType.HELMET, 2);
        map.put(EquipmentType.CHESTPLATE, 6);
        map.put(EquipmentType.LEGGINGS, 4);
        map.put(EquipmentType.BOOTS, 2);
        map.put(EquipmentType.BODY, 4);
    }), 20, SoundEvents.ITEM_ARMOR_EQUIP_IRON, 4, 2, ModTags.Items.REPAIRS_ADAMANTITE, ADAMANTITE_KEY);
}
