package com.zxrayers.metauniverse.ModItems;

import com.zxrayers.metauniverse.MetaUniverse;
import com.zxrayers.metauniverse.ModTag.moditemTags;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.BlockTags;

public class ModToolMaterial {

    public static final ToolMaterial RED_STONE = new ToolMaterial(BlockTags.INCORRECT_FOR_IRON_TOOL, 1800,12F,3F,20, moditemTags.REDSTONE_USE_MATERIAL);

    public static void init(){
        MetaUniverse.LOGGER.info("[MOD] Loading Tools Material...");
    }

}
