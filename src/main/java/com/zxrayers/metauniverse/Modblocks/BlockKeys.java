package com.zxrayers.metauniverse.Modblocks;

import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class BlockKeys {
    public static final RegistryKey<Block> RAYERS_ORE = of("rayers_ore");


    private static RegistryKey<Block> of(String id) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of("metauniverse",id));
    }
}
