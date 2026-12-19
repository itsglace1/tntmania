package com.glace;

import com.glace.block.ModBlocks;
import com.glace.effect.ModEffects;
import com.glace.entity.ModEntities;
import com.glace.item.ModItemGroups;
import com.glace.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TNTMania implements ModInitializer {
	public static final String MOD_ID = "tntmania";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModEntities.init();
		ModBlocks.init();
		ModItems.init();
		ModItemGroups.init();
		ModEffects.init();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
