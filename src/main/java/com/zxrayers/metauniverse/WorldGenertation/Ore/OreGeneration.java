package com.zxrayers.metauniverse.WorldGenertation.Ore;
import com.zxrayers.metauniverse.WorldGenertation.ModPlaceFeatured;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.gen.GenerationStep;

public class OreGeneration {
    public static void oreGenerator(){
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_ORES, ModPlaceFeatured.ORE_RAYERS);
    }
}
