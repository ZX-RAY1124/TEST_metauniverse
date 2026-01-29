package com.zxrayers.metauniverse;

import com.zxrayers.metauniverse.ModItems.ModItemGroups;
import com.zxrayers.metauniverse.WorldGenertation.ModGenertation;
import com.zxrayers.metauniverse.entity.EntityRegistry;
import com.zxrayers.metauniverse.ModTag.moditemTags;
import com.zxrayers.metauniverse.ModItems.moditems;
import com.zxrayers.metauniverse.ModTag.modblockTags;
import com.zxrayers.metauniverse.Modblocks.modblocks;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MetaUniverse implements ModInitializer {
	public static final String MOD_ID = "metauniverse";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
        moditems.init();
        ModItemGroups.init();
        modblocks.init();
        modblockTags.init();
        moditemTags.init();
        EntityRegistry.init();
        ModGenertation.registerworldgeneration();


    }
}