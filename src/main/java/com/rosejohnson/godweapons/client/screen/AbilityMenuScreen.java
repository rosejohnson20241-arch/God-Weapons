package com.rosejohnson.godweapons.client.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;

public final class AbilityMenuScreen extends Screen {
    private static final List<String> ABILITIES = List.of(
            "Fuga", "Inferno Domain", "Solar Rupture", "Dragon's Wrath",
            "Blue", "Red", "Purple", "Singularity",
            "Atomic", "Supernova", "Worldbreaker", "Void Collapse",
            "Ice Domain", "Absolute Zero", "Glacier Prison", "Frostfall",
            "Sword Rain", "Heaven's Arsenal", "Blade Storm", "Divine Execution"
    );

    public AbilityMenuScreen() {
        super(Component.translatable("screen.godweapons.ability_menu"));
    }

    @Override
    protected void init() {
        int panelWidth = Math.min(360, this.width - 32);
        int left = (this.width - panelWidth) / 2;
        int top = Math.max(36, (this.height - 250) / 2);
        int columns = 2;
        int buttonWidth = (panelWidth - 30) / columns;
        for (int i = 0; i < ABILITIES.size(); i++) {
            final String ability = ABILITIES.get(i);
            int column = i % columns;
            int row = i / columns;
            int x = left + 10 + column * (buttonWidth + 10);
            int y = top + 48 + row * 19;
            addRenderableWidget(Button.builder(Component.literal(ability), button -> {
                // Ability activation is wired to the server-side spell system in the next implementation stage.
            }).bounds(x, y, buttonWidth, 18).build());
        }
        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose())
                .bounds(this.width / 2 - 45, Math.min(this.height - 30, top + 48 + 10 * 19), 90, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        int panelWidth = Math.min(360, this.width - 32);
        int left = (this.width - panelWidth) / 2;
        int top = Math.max(36, (this.height - 250) / 2);
        graphics.fill(left - 2, top - 2, left + panelWidth + 2, top + 260, 0xEE101528);
        graphics.fill(left, top, left + panelWidth, top + 2, 0xFF55DDF5);
        graphics.drawCenteredString(font, title, this.width / 2, top + 12, 0xFFFFFFFF);
        graphics.drawCenteredString(font, Component.literal("Choose an ability"), this.width / 2, top + 28, 0xFF9BEAFF);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
