package com.sydders.advacraft.datagen;

import com.sydders.advacraft.block.ModBlocks;
import com.sydders.advacraft.item.ModArmorMaterials;
import com.sydders.advacraft.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;
import net.minecraft.client.data.Models;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ADAMANTITE_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RAW_ADAMANTITE_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.upload(ModItems.COPPER_BOW, Models.BOW);
        itemModelGenerator.registerBow(ModItems.COPPER_BOW);
        itemModelGenerator.upload(ModItems.IRON_BOW, Models.BOW);
        itemModelGenerator.registerBow(ModItems.IRON_BOW);
        itemModelGenerator.upload(ModItems.GOLD_BOW, Models.BOW);
        itemModelGenerator.registerBow(ModItems.GOLD_BOW);
        itemModelGenerator.upload(ModItems.DIAMOND_BOW, Models.BOW);
        itemModelGenerator.registerBow(ModItems.DIAMOND_BOW);

        itemModelGenerator.register(ModItems.ADAMANTITE_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_ADAMANTITE, Models.GENERATED);

        itemModelGenerator.register(ModItems.ADAMANTITE_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.ADAMANTITE_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.ADAMANTITE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.ADAMANTITE_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.ADAMANTITE_HOE, Models.HANDHELD);

        itemModelGenerator.registerArmor(ModItems.ADAMANTITE_HELMET, ModArmorMaterials.ADAMANTITE_KEY, ItemModelGenerator.HELMET_TRIM_ID_PREFIX, false);
        itemModelGenerator.registerArmor(ModItems.ADAMANTITE_CHESTPLATE, ModArmorMaterials.ADAMANTITE_KEY, ItemModelGenerator.CHESTPLATE_TRIM_ID_PREFIX, false);
        itemModelGenerator.registerArmor(ModItems.ADAMANTITE_LEGGINGS, ModArmorMaterials.ADAMANTITE_KEY, ItemModelGenerator.LEGGINGS_TRIM_ID_PREFIX, false);
        itemModelGenerator.registerArmor(ModItems.ADAMANTITE_BOOTS, ModArmorMaterials.ADAMANTITE_KEY, ItemModelGenerator.BOOTS_TRIM_ID_PREFIX, false);

        itemModelGenerator.register(ModItems.COPPER_UPGRADE_SMITHING_TEMPLATE, Models.GENERATED);
        itemModelGenerator.register(ModItems.IRON_UPGRADE_SMITHING_TEMPLATE, Models.GENERATED);
        itemModelGenerator.register(ModItems.GOLD_UPGRADE_SMITHING_TEMPLATE, Models.GENERATED);
        itemModelGenerator.register(ModItems.DIAMOND_UPGRADE_SMITHING_TEMPLATE, Models.GENERATED);

        itemModelGenerator.register(ModItems.BONE_SWORD, Models.HANDHELD);
    }
}
