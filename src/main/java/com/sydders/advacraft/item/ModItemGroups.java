package com.sydders.advacraft.item;

import com.sydders.advacraft.Advacraft;
import com.sydders.advacraft.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup ADVACRAFT_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Advacraft.MOD_ID, "advacraft_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.ADAMANTITE_INGOT))
                    .displayName(Text.translatable("itemgroups.advacraft.advacraft_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.RAW_ADAMANTITE);
                        entries.add(ModItems.ADAMANTITE_INGOT);
                        entries.add(ModItems.COPPER_UPGRADE_SMITHING_TEMPLATE);
                        entries.add(ModItems.IRON_UPGRADE_SMITHING_TEMPLATE);
                        entries.add(ModItems.GOLD_UPGRADE_SMITHING_TEMPLATE);
                        entries.add(ModItems.DIAMOND_UPGRADE_SMITHING_TEMPLATE);
                    }).build());

    public static final ItemGroup ADVACRAFT_BLOCKS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Advacraft.MOD_ID, "advacraft_blocks"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModBlocks.ADAMANTITE_BLOCK))
                    .displayName(Text.translatable("itemgroups.advacraft.advacraft_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.RAW_ADAMANTITE_BLOCK);
                        entries.add(ModBlocks.ADAMANTITE_BLOCK);
                    }).build());

    public static final ItemGroup ADVACRAFT_COMBAT_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Advacraft.MOD_ID, "advacraft_combat"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.ADAMANTITE_SWORD))
                    .displayName(Text.translatable("itemgroups.advacraft.advacraft_combat"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.COPPER_BOW);
                        entries.add(ModItems.IRON_BOW);
                        entries.add(ModItems.GOLD_BOW);
                        entries.add(ModItems.DIAMOND_BOW);

                        entries.add(ModItems.ADAMANTITE_SWORD);
                        entries.add(ModItems.ADAMANTITE_AXE);
                        entries.add(ModItems.ADAMANTITE_HELMET);
                        entries.add(ModItems.ADAMANTITE_CHESTPLATE);
                        entries.add(ModItems.ADAMANTITE_LEGGINGS);
                        entries.add(ModItems.ADAMANTITE_BOOTS);
                    }).build());

    public static final ItemGroup ADVACRAFT_TOOLS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Advacraft.MOD_ID, "advacraft_tools"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.ADAMANTITE_PICKAXE))
                    .displayName(Text.translatable("itemgroups.advacraft.advacraft_tools"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.ADAMANTITE_PICKAXE);
                        entries.add(ModItems.ADAMANTITE_SHOVEL);
                        entries.add(ModItems.ADAMANTITE_AXE);
                        entries.add(ModItems.ADAMANTITE_HOE);
                    }).build());

    public static void registerItemGroups() {
        Advacraft.LOGGER.info("Registering Item Groups for" + Advacraft.MOD_ID);
    }
}
