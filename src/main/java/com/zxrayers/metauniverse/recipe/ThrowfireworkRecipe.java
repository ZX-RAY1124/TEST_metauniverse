package com.zxrayers.metauniverse.recipe;

import com.zxrayers.metauniverse.MetaUniverse;
import com.zxrayers.metauniverse.ModItems.moditems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialCraftingRecipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

/**
*写配方表
**
 */

public class ThrowfireworkRecipe extends SpecialCraftingRecipe {

    public ThrowfireworkRecipe (CraftingRecipeCategory craftingRecipeCategory) {
        super(craftingRecipeCategory);
    }

    private static final Ingredient FIREWORK_STAR = Ingredient.ofItem(Items.FIREWORK_STAR);
    private static final Ingredient FIREWORK_CORE = Ingredient.ofItem(Items.BLAZE_POWDER);
    private static final Ingredient GUNPOWDER = Ingredient.ofItem(Items.GUNPOWDER);



    public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
        //判断工作台物品栏物品数量
        if(craftingRecipeInput.getStackCount() < 2){
            return false;
        } else {
            //合成逻辑
            boolean bl = false;
            int i = 0;


            for (int j = 0; j < craftingRecipeInput.size(); j++) {
                ItemStack itemStack = craftingRecipeInput.getStackInSlot(j);
                if(!itemStack.isEmpty()) {
                    //检测第一项物品
                    if(FIREWORK_CORE.test(itemStack)) {
                        if (bl) {
                            return false;
                        }
                        bl = true;

                    } else if (GUNPOWDER.test(itemStack)) {
                        if (++i > 3) {
                            return false;
                        }
                    } else if (!FIREWORK_STAR.test(itemStack)) {
                        return false;
                    }
                }
            }
            return bl && i >= 1;

        }

    }


    public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup registries) {
        List<FireworkExplosionComponent> list = new ArrayList<>();
        int i = 0;

        for (int j = 0; j < craftingRecipeInput.size(); j++) {
            ItemStack itemStack = craftingRecipeInput.getStackInSlot(j);
            if (!itemStack.isEmpty()) {
                if(GUNPOWDER.test(itemStack)) {
                    i++;
                } else if (FIREWORK_STAR.test(itemStack)) {
                    FireworkExplosionComponent fireworkExplosionComponent = itemStack.get(DataComponentTypes.FIREWORK_EXPLOSION);
                    list.add(fireworkExplosionComponent);
                }
            }
        }
        ItemStack itemStack2 = new ItemStack(moditems.MOD_WILL_WORK,5);
        itemStack2.set(DataComponentTypes.FIREWORKS, new FireworksComponent(i, list));
        return itemStack2;
    }

    @Override
    public RecipeSerializer<ThrowfireworkRecipe> getSerializer() {
        return Serializer.THROW_FIREWORK;
    }
    public static void init(){
        MetaUniverse.LOGGER.info("[MOD] Loading Recipe {ThrowFirework}...");
        Serializer.init();
    }


    public static class Serializer {
        public static final RecipeSerializer<ThrowfireworkRecipe> THROW_FIREWORK = RecipeSerializer.register(
                "crafting_special_throwfirework", new SpecialCraftingRecipe.SpecialRecipeSerializer<>(ThrowfireworkRecipe::new));

        public static void init(){ }
    }
}


