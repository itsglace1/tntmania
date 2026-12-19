package com.glace.client;

import com.glace.client.datagen.ModLootTableProvider;
import com.glace.client.datagen.ModModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class TNTManiaDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack fabricPack = fabricDataGenerator.createPack();
		fabricPack.addProvider(ModModelProvider::new);
		fabricPack.addProvider(ModLootTableProvider::new);
	}
}
