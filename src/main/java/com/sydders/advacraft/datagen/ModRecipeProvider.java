package com.sydders.advacraft.datagen;

import com.sydders.advacraft.block.ModBlocks;
import com.sydders.advacraft.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Item;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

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
            }
        };
    }

    @Override
    public String getName() {
        return "ModRecipeProvider";
    }
}
