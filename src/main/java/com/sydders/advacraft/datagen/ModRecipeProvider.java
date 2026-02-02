package com.sydders.advacraft.datagen;

import com.sydders.advacraft.Advacraft;
import com.sydders.advacraft.block.ModBlocks;
import com.sydders.advacraft.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.data.recipe.SmithingTransformRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
        return new RecipeGenerator(wrapperLookup, recipeExporter) {
            @Override
            public void generate() {
                RegistryWrapper.Impl<Item> itemLookup = registries.getOrThrow(RegistryKeys.ITEM);

                createShapeless(RecipeCategory.DECORATIONS, ModBlocks.ADAMANTITE_BLOCK)
                        .input(ModItems.ADAMANTITE_INGOT, 9)
                        .criterion(hasItem(ModItems.ADAMANTITE_INGOT), conditionsFromItem(ModItems.ADAMANTITE_INGOT))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.DECORATIONS, ModBlocks.RAW_ADAMANTITE_BLOCK)
                        .input(ModItems.RAW_ADAMANTITE, 9)
                        .criterion(hasItem(ModItems.RAW_ADAMANTITE), conditionsFromItem(ModItems.RAW_ADAMANTITE))
                        .offerTo(exporter);


                createShapeless(RecipeCategory.DECORATIONS, ModItems.ADAMANTITE_INGOT, 9)
                        .input(ModBlocks.ADAMANTITE_BLOCK, 1)
                        .criterion(hasItem(ModBlocks.ADAMANTITE_BLOCK), conditionsFromItem(ModBlocks.ADAMANTITE_BLOCK))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.DECORATIONS, ModItems.RAW_ADAMANTITE, 9)
                        .input(ModBlocks.RAW_ADAMANTITE_BLOCK, 1)
                        .criterion(hasItem(ModBlocks.RAW_ADAMANTITE_BLOCK), conditionsFromItem(ModBlocks.RAW_ADAMANTITE_BLOCK))
                        .offerTo(exporter);


                SmithingTransformRecipeJsonBuilder.create(
                        Ingredient.ofItem(ModItems.COPPER_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.ofItem(Items.BOW),
                        Ingredient.ofItem(Items.COPPER_BLOCK),
                        RecipeCategory.COMBAT,
                        ModItems.COPPER_BOW)
                        .criterion("has_copper_upgrade", InventoryChangedCriterion.Conditions.items(ModItems.COPPER_UPGRADE_SMITHING_TEMPLATE))
                        .offerTo(exporter, String.valueOf(Identifier.of(Advacraft.MOD_ID, "copper_bow_smithing_upgrade")));

                SmithingTransformRecipeJsonBuilder.create(
                        Ingredient.ofItem(ModItems.IRON_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.ofItem(ModItems.COPPER_BOW),
                        Ingredient.ofItem(Items.IRON_BLOCK),
                        RecipeCategory.COMBAT,
                        ModItems.IRON_BOW)
                        .criterion("has_iron_upgrade", InventoryChangedCriterion.Conditions.items(ModItems.IRON_UPGRADE_SMITHING_TEMPLATE))
                        .offerTo(exporter, String.valueOf(Identifier.of(Advacraft.MOD_ID, "iron_bow_smithing_upgrade")));

                SmithingTransformRecipeJsonBuilder.create(
                        Ingredient.ofItem(ModItems.GOLD_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.ofItem(ModItems.IRON_BOW),
                        Ingredient.ofItem(Items.GOLD_BLOCK),
                        RecipeCategory.COMBAT,
                        ModItems.GOLD_BOW)
                        .criterion("has_gold_upgrade", InventoryChangedCriterion.Conditions.items(ModItems.GOLD_UPGRADE_SMITHING_TEMPLATE))
                        .offerTo(exporter, String.valueOf(Identifier.of(Advacraft.MOD_ID, "gold_bow_smithing_upgrade")));

                SmithingTransformRecipeJsonBuilder.create(
                        Ingredient.ofItem(ModItems.DIAMOND_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.ofItem(ModItems.GOLD_BOW),
                        Ingredient.ofItem(Items.DIAMOND_BLOCK),
                        RecipeCategory.COMBAT,
                        ModItems.DIAMOND_BOW)
                        .criterion("has_diamond_upgrade", InventoryChangedCriterion.Conditions.items(ModItems.DIAMOND_UPGRADE_SMITHING_TEMPLATE))
                        .offerTo(exporter, String.valueOf(Identifier.of(Advacraft.MOD_ID, "diamond_bow_smithing_upgrade")));
            }
        };
    }

    @Override
    public String getName() {
        return "ModRecipeProvider";
    }
}
