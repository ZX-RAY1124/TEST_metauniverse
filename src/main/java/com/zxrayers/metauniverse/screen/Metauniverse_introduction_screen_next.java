package com.zxrayers.metauniverse.screen;


import com.zxrayers.metauniverse.MetaUniverse;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.GameModeSwitcherScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Colors;
import net.minecraft.util.Identifier;

import java.net.URI;


@Environment(EnvType.CLIENT)
public class Metauniverse_introduction_screen_next extends Screen{
    public final URI moduri = URI.create("https://github.com/ZX-RAY1124/TEST_metauniverse");
    public ButtonWidget button1,button2;
    public final Identifier ICON = Identifier.of("metauniverse","textures/else/author.png");
    private final Screen parent;

    public Metauniverse_introduction_screen_next(Screen parent){
        super(Text.literal("Text Introduction 2"));
        this.parent = parent;
    }


    @Override
    protected void init(){
        button1 = ButtonWidget.builder(Text.translatable("text.AuthorWebsite"), ConfirmLinkScreen.opening(this, moduri))
                .dimensions((width / 2 - 100), 180, 200, 20)
                .build();

        button2 = ButtonWidget.builder(Text.translatable("text.close"), button -> {
                    this.close();
        })
                .dimensions((width / 2 - 100), 205, 200, 20)
                .build();


        addDrawableChild(button1);
        addDrawableChild(button2);
    }

    @Override
    public void close(){
        client.setScreen(parent);
    }


    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks){
        super.render(context, mouseX, mouseY, deltaTicks);
        context.drawCenteredTextWithShadow(textRenderer, Text.translatable("text.Authorinformation"), width / 2 + 60, height /2 - 30, Colors.WHITE);
        context.drawCenteredTextWithShadow(textRenderer, Text.translatable("text.Authorinformation_1"), width / 2 + 66, height /2 - 10, Colors.WHITE);
        context.drawTexture(RenderPipelines.GUI_TEXTURED,this.ICON, width / 2 - 110, height /2 - 70, 0.0F, 0.0F, 100, 100, 100, 100);

    }

}
