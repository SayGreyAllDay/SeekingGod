package com.atlasqueue;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class AtlasQueueConfigScreen extends Screen {
    private final Screen parent;

    public AtlasQueueConfigScreen(Screen parent) {
        super(Text.literal("Notch Hunter / Atlas Queue Configuration"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        super.init();
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> {
            this.client.setScreen(this.parent);
        }).dimensions(this.width / 2 - 100, this.height / 3 + 110, 200, 20).build());
    }

    @Override
    public void render(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 35, 0xFFFFFF);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Seed: 7540332306713543803 (Constantiam 1.21.11)"), this.width / 2, 75, 0x55FF55);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Target: Enchanted Golden Apple (Notch Apple)"), this.width / 2, 100, 0xFFAA00);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Toggle Key: V"), this.width / 2, 125, 0x55FFFF);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Baritone Integration: Active"), this.width / 2, 150, 0xAAAAAA);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        this.client.setScreen(this.parent);
    }
}
