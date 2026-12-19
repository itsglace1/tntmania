package com.glace.item;

import com.glace.TNTMania;
import com.glace.effect.ModEffects;
import com.glace.item.custom.GlassShardItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.List;
import java.util.function.Function;

public class ModItems {
    private static final FoodProperties FOOD_PROPERTIES = new FoodProperties(2, 1f, true);
    private static final Consumable GLASS_EFFECTS = Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.BLEEDING, 200, 0))).build();
    public static final Item GLASS_SHARD = registerItem("glass_shard", GlassShardItem::new, new Item.Properties().food(FOOD_PROPERTIES, GLASS_EFFECTS));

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
