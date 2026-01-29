package com.zxrayers.metauniverse.ModTag;

import com.zxrayers.metauniverse.MetaUniverse;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class moditemTags {
    public static final TagKey<Item> MOD_ORES = of("tag.item.metauniverse.mod_ores");
    public static final TagKey<Item> REDSTONE_USE_MATERIAL = of("redstone_use_material");

    private static TagKey<Item> of(String id){
        return TagKey.of(RegistryKeys.ITEM, Identifier.of("metauniverse", id));
    }
    private moditemTags(){}

    public static void init(){
        MetaUniverse.LOGGER.info("[MOD] Adding Tags to Items...");
    }

}
