package com.sydders.advacraft.datagen;

import com.sydders.advacraft.item.ModItems;
import com.sydders.advacraft.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {

    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        valueLookupBuilder(ModTags.Items.REPAIRS_ADAMANTITE)
                .add(ModItems.ADAMANTITE_INGOT);

        valueLookupBuilder(ModTags.Items.REPAIRS_BONE)
                .add(Items.BONE);

        valueLookupBuilder(ModTags.Items.BOWS)
                .add(ModItems.IRON_BOW);

        valueLookupBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.ADAMANTITE_HELMET)
                .add(ModItems.ADAMANTITE_CHESTPLATE)
                .add(ModItems.ADAMANTITE_LEGGINGS)
                .add(ModItems.ADAMANTITE_BOOTS);
    }
}
