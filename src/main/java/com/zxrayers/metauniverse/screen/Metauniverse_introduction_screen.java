package com.zxrayers.metauniverse.screen;


import com.zxrayers.metauniverse.MetaUniverse;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.GridWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Colors;


@Environment(EnvType.CLIENT)
public class Metauniverse_introduction_screen extends Screen{

    public ButtonWidget button1,button2;
    final MultilineText main_text = MultilineText.create(textRenderer, Text.translatable("text.modintroduction.main"),420);


    public Metauniverse_introduction_screen(){
        super(Text.literal("Text Introduction"));
    }


    @Override
    protected void init(){
        button1 = ButtonWidget.builder(Text.translatable("text.close"), button -> {
            this.close();
        })
                .dimensions((width / 2 - 120), 200, 100, 20)
                .build();
        button2 = ButtonWidget.builder(Text.translatable("text.modAuthor"), button -> {
            MetaUniverse.LOGGER.info("Author page");
            client.setScreen(new Metauniverse_introduction_screen_next(this));
        })
                .dimensions((width / 2 + 20), 200, 100, 20)
                .tooltip(Tooltip.of(Text.translatable("text.tips.modAuthor")))
                .build();





        addDrawableChild(button1);
        addDrawableChild(button2);
    }



    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks){

        super.render(context, mouseX, mouseY, deltaTicks);
        context.drawCenteredTextWithShadow(textRenderer, Text.translatable("text.modintroduction"), width / 2, 80, Colors.WHITE);
        this.main_text.draw(Alignment.CENTER, width/2, 120, 16, context.getTextConsumer());
    }

}
