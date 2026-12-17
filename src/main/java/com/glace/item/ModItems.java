package com.glace.item;

import com.glace.TNTMania;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {



    public static Item registerItem(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
        ResourceKey<Item> itemResourceKey = ResourceKey.create(Registries.ITEM, TNTMania.id(name));
        props.setId(itemResourceKey);
        Item item = Registry.register(BuiltInRegistries.ITEM, TNTMania.id(name), factory.apply(props));
        return item;
    }

    public static void init() {
        TNTMania.LOGGER.info("Registering items");
    }
}
