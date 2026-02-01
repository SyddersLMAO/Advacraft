package com.sydders.advacraft;

import com.sydders.advacraft.block.ModBlocks;
import com.sydders.advacraft.entity.ModEntities;
import com.sydders.advacraft.entity.custom.PenguinEntity;
import com.sydders.advacraft.item.ModItemGroups;
import com.sydders.advacraft.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Advacraft implements ModInitializer {
	public static final String MOD_ID = "advacraft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlock();
		ModEntities.registerModEntities();

		FabricDefaultAttributeRegistry.register(ModEntities.PENGUIN, PenguinEntity.createAttributes());
	}
}