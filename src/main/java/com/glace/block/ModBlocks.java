package com.glace.block;

import com.glace.TNTMania;
import com.glace.block.custom.GlassShrapnelTntBlock;
import com.glace.block.custom.ModTntBlock;
import com.glace.block.custom.TNTSettings;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {

    public static final Block SULFUR_TNT = registerBlock("sulfur_tnt", properties -> new ModTntBlock(properties, new TNTSettings(8f, 80, true, 1f, 1f, false, 0f)), BlockBehaviour.Properties.ofFullCopy(Blocks.TNT), true);
    public static final Block SULFUR_REINFORCED_TNT = registerBlock("reinforced_sulfur_tnt", properties -> new ModTntBlock(properties, new TNTSettings(8f, 80, true, 1f, 1f, false, 0f)), BlockBehaviour.Properties.ofFullCopy(Blocks.TNT).strength(2.0f, 0.0f), true);
    public static final Block REINFORCED_TNT = registerBlock("reinforced_tnt", properties -> new ModTntBlock(properties, new TNTSettings(4f, 80, true, 1f, 1f, false, 0f)), BlockBehaviour.Properties.ofFullCopy(Blocks.TNT).strength(2.0f, 0.0f), true);
    public static final Block AUTO_IGNITE_TNT = registerBlock("auto_ignite_tnt", properties -> new ModTntBlock(properties, new TNTSettings(4f, 80, true, 1f, 1f, true, 0f)), BlockBehaviour.Properties.ofFullCopy(Blocks.TNT), true);
    public static final Block INSTANT_TNT = registerBlock("instant_tnt", properties -> new ModTntBlock(properties, new TNTSettings(4f, 0, true, 1f, 1f, false, 0f)), BlockBehaviour.Properties.ofFullCopy(Blocks.TNT), true);
    public static final Block DAMAGE_TNT = registerBlock("damage_tnt", properties -> new ModTntBlock(properties, new TNTSettings(4f, 80, false, 1f, 1f, false, 0f)), BlockBehaviour.Properties.ofFullCopy(Blocks.TNT), true);
    public static final Block KNOCKBACK_TNT = registerBlock("knockback_tnt", properties -> new ModTntBlock(properties, new TNTSettings(4f, 80, true, 0.1f, 3f, false, 0f)), BlockBehaviour.Properties.ofFullCopy(Blocks.TNT), true);
    public static final Block GLASS_TNT = registerBlock("glass_tnt", properties -> new GlassShrapnelTntBlock(properties, new TNTSettings(4f, 80, true, 1f, 1f, false, 0f)), BlockBehaviour.Properties.ofFullCopy(Blocks.TNT), true);
    public static final Block BOUNCY_TNT = registerBlock("bouncy_tnt", properties -> new ModTntBlock(properties, new TNTSettings(4f, 80, true, 1f, 1f, false, 1f)), BlockBehaviour.Properties.ofFullCopy(Blocks.TNT), true);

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
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.SULFUR_TNT, 15, 100);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.SULFUR_REINFORCED_TNT, 15, 100);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.REINFORCED_TNT, 15, 100);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.AUTO_IGNITE_TNT, 15, 100);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.INSTANT_TNT, 15, 100);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.DAMAGE_TNT, 15, 100);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.KNOCKBACK_TNT, 15, 100);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.GLASS_TNT, 15, 100);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.BOUNCY_TNT, 15, 100);
    }

}
