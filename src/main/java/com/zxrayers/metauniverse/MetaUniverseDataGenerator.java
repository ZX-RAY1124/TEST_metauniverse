package com.zxrayers.metauniverse;

import com.zxrayers.metauniverse.WorldGenertation.ModOreConfiguredFeatures;
import com.zxrayers.metauniverse.WorldGenertation.ModPlaceFeatured;
import com.zxrayers.metauniverse.datagen.ModWorldGenerationProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class MetaUniverseDataGenerator implements DataGeneratorEntrypoint{
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ModWorldGenerationProvider::new);
    }

    @Override
    public void buildRegistry(RegistryBuilder registryBuilder) {
        registryBuilder.addRegistry(RegistryKeys.CONFIGURED_FEATURE, ModOreConfiguredFeatures::bootstrap);
        registryBuilder.addRegistry(RegistryKeys.PLACED_FEATURE, ModPlaceFeatured::bootstrap);
    }


}
