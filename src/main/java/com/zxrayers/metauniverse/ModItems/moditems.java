package com.zxrayers.metauniverse.ModItems;

import com.zxrayers.metauniverse.Item.FireworkItem;
import com.zxrayers.metauniverse.Item.ModIntroductionItem;
import com.zxrayers.metauniverse.Modblocks.modblocks;
import com.zxrayers.metauniverse.recipe.ThrowfireworkRecipe;
import net.minecraft.component.type.FoodComponents;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import com.zxrayers.metauniverse.MetaUniverse;
import net.minecraft.item.SnowballItem;

//注册物品-register Item
//used official class register item

public class moditems {
    public static final Item MOD_WILL_WORK = Items.register(ItemKeys.MOD_WILL_WORK, FireworkItem::new,new Item.Settings());
    public static final Item ZX_RAYER = Items.register(ItemKeys.ZX_RAYER, ModIntroductionItem::new,new Item.Settings());
    public static final Item CHEESE = Items.register(ItemKeys.CHEESE,Item::new,new Item.Settings().food(FoodComponents.COOKED_BEEF));
    public static final Item RAYERS_ORE = Items.register(modblocks.RAYERS_ORE);
    public static final Item REDSTONE_PICKAXE = Items.register(ItemKeys.REDSTONE_PICKAXE,Item::new, new Item.Settings().pickaxe(ModToolMaterial.RED_STONE, 12.0F,7.0F));
    public static final Item REDSTONE_SWORD = Items.register(ItemKeys.REDSTONE_SWORD,Item::new, new Item.Settings().sword(ModToolMaterial.RED_STONE,45,7.0F));

    public static void init(){
        MetaUniverse.LOGGER.info("[MOD] Register Item...");
        ModToolMaterial.init();
        ThrowfireworkRecipe.init();
    }
}
