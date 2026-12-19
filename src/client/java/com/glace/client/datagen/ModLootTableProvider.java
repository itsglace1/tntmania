package com.glace.client.datagen;

import com.glace.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootSubProvider {
    public ModLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.SULFUR_TNT);
        dropSelf(ModBlocks.SULFUR_REINFORCED_TNT);
        dropSelf(ModBlocks.REINFORCED_TNT);
        dropSelf(ModBlocks.AUTO_IGNITE_TNT);
        dropSelf(ModBlocks.INSTANT_TNT);
        dropSelf(ModBlocks.DAMAGE_TNT);
        dropSelf(ModBlocks.KNOCKBACK_TNT);
        dropSelf(ModBlocks.GLASS_TNT);
        dropSelf(ModBlocks.BOUNCY_TNT);

    }
}
