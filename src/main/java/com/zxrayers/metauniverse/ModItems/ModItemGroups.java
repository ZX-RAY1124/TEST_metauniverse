package com.zxrayers.metauniverse.ModItems;

import com.zxrayers.metauniverse.MetaUniverse;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.item.ItemGroup;


public class ModItemGroups {
    private static RegistryKey<net.minecraft.item.ItemGroup> register(String id) {
        return RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of("metauniverse",id));
    }


    public static final RegistryKey<net.minecraft.item.ItemGroup> METAUNIVERSE = register("metauniverse");

    public static ItemGroup registerAndGetDefault(Registry<net.minecraft.item.ItemGroup> registry) {
        return Registry.register(
                registry,
                METAUNIVERSE,
                ItemGroup.create(ItemGroup.Row.TOP, 7)
                        .displayName(Text.translatable("itemGroup.metauniverse"))
                        .icon(() -> new ItemStack(moditems.ZX_RAYER))
                        .entries((displayContext, entries) -> {
                            entries.add(moditems.ZX_RAYER);
                            entries.add(moditems.MOD_WILL_WORK);
                            entries.add(moditems.RAYERS_ORE);
                            entries.add(moditems.CHEESE);
                            entries.add(moditems.REDSTONE_PICKAXE);
                            entries.add(moditems.REDSTONE_SWORD);
                        }).build()

        );
    }
    public static void init(){
        registerAndGetDefault(Registries.ITEM_GROUP);
        MetaUniverse.LOGGER.info("[MOD] Register ItemGroups...");
    }
}
