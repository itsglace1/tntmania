package com.glace.client.datagen;

import com.glace.block.ModBlocks;
import com.glace.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialBlock(ModBlocks.SULFUR_TNT, TexturedModel.CUBE_TOP_BOTTOM);
        blockModelGenerators.createTrivialBlock(ModBlocks.SULFUR_REINFORCED_TNT, TexturedModel.CUBE_TOP_BOTTOM);
        blockModelGenerators.createTrivialBlock(ModBlocks.REINFORCED_TNT, TexturedModel.CUBE_TOP_BOTTOM);
        blockModelGenerators.createTrivialBlock(ModBlocks.AUTO_IGNITE_TNT, TexturedModel.CUBE_TOP_BOTTOM);
        blockModelGenerators.createTrivialBlock(ModBlocks.INSTANT_TNT, TexturedModel.CUBE_TOP_BOTTOM);
        blockModelGenerators.createTrivialBlock(ModBlocks.DAMAGE_TNT, TexturedModel.CUBE_TOP_BOTTOM);
        blockModelGenerators.createTrivialBlock(ModBlocks.KNOCKBACK_TNT, TexturedModel.CUBE_TOP_BOTTOM);
        blockModelGenerators.createTrivialBlock(ModBlocks.GLASS_TNT, TexturedModel.CUBE_TOP_BOTTOM);
        blockModelGenerators.createTrivialBlock(ModBlocks.BOUNCY_TNT, TexturedModel.CUBE_TOP_BOTTOM);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.GLASS_SHARD, ModelTemplates.FLAT_ITEM);

    }
}
