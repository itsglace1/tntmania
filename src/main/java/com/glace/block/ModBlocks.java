package com.glace.block;

import com.glace.TNTMania;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {



    public static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties props, boolean withItem) {
        ResourceKey<Block> blockResourceKey = ResourceKey.create(Registries.BLOCK, TNTMania.id(name));
        props.setId(blockResourceKey);
        Block block = Registry.register(BuiltInRegistries.BLOCK, TNTMania.id(name), factory.apply(props));
        if(withItem) {
            ResourceKey<Item> itemResourceKey = ResourceKey.create(Registries.ITEM, TNTMania.id(name));
            Item.Properties itemProperties = new Item.Properties().setId(itemResourceKey).useBlockDescriptionPrefix();
            Registry.register(BuiltInRegistries.ITEM, itemResourceKey, new BlockItem(block, itemProperties));
        }
        return block;
    }

    public static void init() {
        TNTMania.LOGGER.info("Registering blocks");
    }

}
