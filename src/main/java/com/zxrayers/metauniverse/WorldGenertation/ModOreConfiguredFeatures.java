package com.zxrayers.metauniverse.WorldGenertation;

import com.zxrayers.metauniverse.Modblocks.modblocks;
import net.fabricmc.api.ModInitializer;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.*;

public class ModOreConfiguredFeatures{
    public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_RAYERS = of("ore_rayers");

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) {
        RuleTest ruleTest = new TagMatchRuleTest(BlockTags.STONE_ORE_REPLACEABLES);
        ConfiguredFeatures.register(featureRegisterable, ORE_RAYERS, Feature.ORE, new OreFeatureConfig(ruleTest, modblocks.RAYERS_ORE.getDefaultState(), 15));

    }
    public static RegistryKey<ConfiguredFeature<?, ?>> of(String id) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of("metauniverse",id));
    }

}
