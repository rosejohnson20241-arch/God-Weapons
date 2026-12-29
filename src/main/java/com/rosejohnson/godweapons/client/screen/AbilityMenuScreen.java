package com.rosejohnson.godweapons.client.screen;

import com.rosejohnson.godweapons.gameplay.AbilityCatalog;
import com.rosejohnson.godweapons.network.SelectAbilityPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

public final class AbilityMenuScreen extends Screen {
    private final int selected;

    public AbilityMenuScreen(int selected) {
        super(Component.literal("GOD WEAPONS  •  ABILITY WHEEL"));
        this.selected = Math.max(0, Math.min(AbilityCatalog.ALL.size() - 1, selected));
    }

    @Override
    protected void init() {
        int columns = 4;
        int gap = 6;
        int buttonWidth = Math.min(104, (width - 48 - gap * (columns - 1)) / columns);
        int buttonHeight = 22;
        int totalWidth = columns * buttonWidth + (columns - 1) * gap;
        int left = (width - totalWidth) / 2;
        int top = Math.max(34, (height - (5 * buttonHeight + 4 * gap)) / 2);

        for (int i = 0; i < AbilityCatalog.ALL.size(); i++) {
            final int ability = i;
            int col = i % columns;
            int row = i / columns;
            String name = AbilityCatalog.name(i);
            String label = (i == selected ? "★ " : "") + name;
            addRenderableWidget(Button.builder(Component.literal(label), button -> {
                ClientPacketDistributor.sendToServer(new SelectAbilityPayload(ability));
                Minecraft.getInstance().setScreenAndShow(null);
            }).bounds(left + col * (buttonWidth + gap), top + row * (buttonHeight + gap),
                    buttonWidth, buttonHeight).build());
        }

        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose())
                .bounds(width / 2 - 45, Math.min(height - 28, top + 5 * (buttonHeight + gap) + 8), 90, 20)
                .build());
    }

    @Override
    public void extractRenderState(net.minecraft.client.gui.GuiGraphicsExtractor graphics,
                                   int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        graphics.centeredText(font, title, width / 2, 18, 0xFFFFFFFF);
        graphics.centeredText(font, Component.literal("Choose an ability to summon its matching staff"),
                width / 2, 30, 0xFF9BEAFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
