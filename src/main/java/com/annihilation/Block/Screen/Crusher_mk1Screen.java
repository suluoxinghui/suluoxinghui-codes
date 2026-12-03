package com.annihilation.Block.Screen;

import com.annihilation.Block.ScreenHandler.Crusher_mk1ScreenHandler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public class Crusher_mk1Screen extends HandledScreen<Crusher_mk1ScreenHandler> {
    public Crusher_mk1Screen(Crusher_mk1ScreenHandler handler, PlayerInventory inventory, Text title){
        super(handler,inventory,title);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        // 贴图尚未提供，暂时不绘制背景
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }
}
