package com.zxrayers.metauniverse.Item;

import com.zxrayers.metauniverse.screen.Metauniverse_introduction_screen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class ModIntroductionItem extends Item {
    public ModIntroductionItem(Item.Settings settings) {
        super(settings);

    }
    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        user.incrementStat(Stats.USED.getOrCreateStat(this));
        if (world.isClient()) {
            MinecraftClient.getInstance().setScreen(new Metauniverse_introduction_screen());
        }
        return ActionResult.SUCCESS;
    }
}