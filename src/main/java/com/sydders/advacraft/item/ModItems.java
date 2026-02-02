package com.sydders.advacraft.item;

import com.sydders.advacraft.Advacraft;
import net.minecraft.item.BowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {

    public static final Item ADAMANTITE_INGOT = register("adamantite_ingot", Item::new);
    public static final Item RAW_ADAMANTITE = register("raw_adamantite", Item::new);

    public static final Item ADAMANTITE_SWORD = register("adamantite_sword",
            settings -> new Item(settings.sword(ModToolMaterials.ADAMANTITE_TOOL_MATERIAL, 3, -2.4f)));
    public static final Item ADAMANTITE_PICKAXE = register("adamantite_pickaxe",
            settings -> new Item(settings.pickaxe(ModToolMaterials.ADAMANTITE_TOOL_MATERIAL, 1, -2.4f)));
    public static final Item ADAMANTITE_SHOVEL = register("adamantite_shovel",
            settings -> new Item(settings.shovel(ModToolMaterials.ADAMANTITE_TOOL_MATERIAL, 1.5f, -3.0f)));
    public static final Item ADAMANTITE_AXE = register("adamantite_axe",
            settings -> new Item(settings.axe(ModToolMaterials.ADAMANTITE_TOOL_MATERIAL, 6, -3f)));
    public static final Item ADAMANTITE_HOE = register("adamantite_hoe",
            settings -> new Item(settings.hoe(ModToolMaterials.ADAMANTITE_TOOL_MATERIAL, 0, -3f)));

    public static final Item ADAMANTITE_HELMET = register("adamantite_helmet",
            settings -> new Item(settings.armor(ModArmorMaterials.ADAMANTITE_ARMOR_MATERIAL, EquipmentType.HELMET)));
    public static final Item ADAMANTITE_CHESTPLATE = register("adamantite_chestplate",
            settings -> new Item(settings.armor(ModArmorMaterials.ADAMANTITE_ARMOR_MATERIAL, EquipmentType.CHESTPLATE)));
    public static final Item ADAMANTITE_LEGGINGS = register("adamantite_leggings",
            settings -> new Item(settings.armor(ModArmorMaterials.ADAMANTITE_ARMOR_MATERIAL, EquipmentType.LEGGINGS)));
    public static final Item ADAMANTITE_BOOTS = register("adamantite_boots",
            settings -> new Item(settings.armor(ModArmorMaterials.ADAMANTITE_ARMOR_MATERIAL, EquipmentType.BOOTS)));

    public static final Item COPPER_UPGRADE_SMITHING_TEMPLATE = register("copper_upgrade_smithing_template", Item::new);
    public static final Item IRON_UPGRADE_SMITHING_TEMPLATE = register("iron_upgrade_smithing_template", Item::new);
    public static final Item GOLD_UPGRADE_SMITHING_TEMPLATE = register("gold_upgrade_smithing_template", Item::new);
    public static final Item DIAMOND_UPGRADE_SMITHING_TEMPLATE = register("diamond_upgrade_smithing_template", Item::new);

    public static final Item COPPER_BOW = register("copper_bow",
            settings -> new BowItem(settings.maxDamage(500)));
    public static final Item IRON_BOW = register("iron_bow",
            settings -> new BowItem(settings.maxDamage(1000)));
    public static final Item GOLD_BOW = register("gold_bow",
            settings -> new BowItem(settings.maxDamage(1500)));
    public static final Item DIAMOND_BOW = register("diamond_bow",
            settings -> new BowItem(settings.maxDamage(2000)));

    public static final Item BONE_SWORD = register("bone_sword",
            settings -> new Item(settings.sword(ModToolMaterials.BONE_TOOL_MATERIAL, 3, -2.4f)));


    public static Item register(String name, Function<Item.Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(Advacraft.MOD_ID, name),
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Advacraft.MOD_ID, name)))));
    }

    public static void registerModItems() {
        Advacraft.LOGGER.info("Registering Mod Items for " + Advacraft.MOD_ID);
    }
}
