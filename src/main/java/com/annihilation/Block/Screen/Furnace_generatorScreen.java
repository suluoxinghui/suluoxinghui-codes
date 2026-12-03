package com.annihilation.Block.Screen;

import com.annihilation.Annihilation;
import com.annihilation.Block.ScreenHandler.Furnace_generatorScreenHandler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class Furnace_generatorScreen extends HandledScreen<Furnace_generatorScreenHandler> {

    private static final Identifier TEXTURE =
            Identifier.of(Annihilation.MOD_ID, "textures/gui/furnace_generator_gui.png");

    // 1.21.1 原版熔炉箭头是独立 sprite
    private static final Identifier ARROW_TEXTURE =
            Identifier.of("minecraft", "container/furnace/burn_progress");

    public Furnace_generatorScreen(Furnace_generatorScreenHandler handler, PlayerInventory inventory, Text title){
        super(handler,inventory,title);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int x = (this.width - this.backgroundWidth) / 2;
        int y = (this.height - this.backgroundHeight) / 2;

        // 背景
        context.drawTexture(TEXTURE, x, y, 0, 0, this.backgroundWidth, this.backgroundHeight);

        // 箭头进度：匹配贴图里 22×15 的箭头区域
        int arrowWidth = handler.getBurnProgress(22);
        if (arrowWidth > 0) {
            context.drawGuiTexture(ARROW_TEXTURE, 24, 16, 0, 0, x + 78, y + 33, arrowWidth, 15);
        }

        // 能量条：贴图里黑色竖条位于 (112,16)~(127,63)，共 16×48，亮黄色填充
        int fill = handler.getEnergyScaled(48);
        context.fill(x + 112, y + 64 - fill, x + 128, y + 64, 0xFFFFFF00);

        // 能量条下方标注 x/y E
        String energyText = handler.getEnergy() + "/" + handler.getCapacity() + " E";
        int textWidth = this.textRenderer.getWidth(energyText);
        context.drawText(this.textRenderer, energyText,
                x + 112 + (16 - textWidth) / 2, y + 68, 0xFF404040, false);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }
}
