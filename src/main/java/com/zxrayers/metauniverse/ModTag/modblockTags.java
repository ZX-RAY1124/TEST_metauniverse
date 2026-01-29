package com.zxrayers.metauniverse.ModTag;

import com.zxrayers.metauniverse.MetaUniverse;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class modblockTags {
    public static final TagKey<Block> MOD_ORES = of("tag.item.metauniverse.mod_ores");

    private static TagKey<Block> of(String id){
        return TagKey.of(RegistryKeys.BLOCK, Identifier.of("metauniverse", id));
    }

    private modblockTags() {}

    public static void init(){
        MetaUniverse.LOGGER.info("[MOD] Adding Tags to Blocks...");
    }

}

