package com.zxrayers.metauniverse.Modblocks;

import com.zxrayers.metauniverse.MetaUniverse;
import net.minecraft.block.*;
import net.minecraft.util.math.intprovider.UniformIntProvider;


public class modblocks {
    public static final Block RAYERS_ORE = Blocks.register(
            BlockKeys.RAYERS_ORE,
            settings -> new ExperienceDroppingBlock(UniformIntProvider.create(7, 10), settings),
            AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).requiresTool().strength(3.0F, 3.0F));

    public static void init(){
        MetaUniverse.LOGGER.info("[MOD] Register Blocks...");
    }



}
