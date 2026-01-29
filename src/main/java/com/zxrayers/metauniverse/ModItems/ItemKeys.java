 package com.zxrayers.metauniverse.ModItems;

import com.zxrayers.metauniverse.Modblocks.modblocks;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.*;

import java.util.List;
 /*
*用于构建物品注册表
*使用Minecraft RegistryKey
*/


public class ItemKeys  {
    public static final RegistryKey<Item> MOD_WILL_WORK = ofitem("mod_will_work");
    public static final RegistryKey<Item> ZX_RAYER = ofitem("zx_rayer");
    public static final RegistryKey<Item> CHEESE = ofitem("cheese");
    public static final RegistryKey<Item> REDSTONE_PICKAXE = ofitem("redstone_pickaxe");
    public static final RegistryKey<Item> REDSTONE_SWORD = ofitem("redstone_sword");

    private static RegistryKey<Item> ofitem(String id) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of("metauniverse",id));
    }
    private static RegistryKey<ConfiguredFeature<?, ?>> ofFeature(String id){
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of("metauniverse",id));
    }



}
