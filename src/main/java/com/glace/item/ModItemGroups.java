package com.glace.item;

import com.glace.TNTMania;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ModItemGroups {
    public static final ResourceKey<CreativeModeTab>  creativeTabResourceKey = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), TNTMania.id("tntmania_tab"));
    public static final CreativeModeTab creativeTab = FabricCreativeModeTab.builder().icon(() -> new ItemStack(Items.TNT)).title(Component.translatable("itemGroup.tntmania")).displayItems((params, output) -> { output.accept(Items.TNT); }).build();


    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, creativeTabResourceKey, creativeTab);
        TNTMania.LOGGER.info("Registering Creative Tab");
    }
}
