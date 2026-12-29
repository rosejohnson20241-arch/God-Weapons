package com.rosejohnson.godweapons.client.screen;

import com.rosejohnson.godweapons.gameplay.AbilityCatalog;
import com.rosejohnson.godweapons.network.SelectAbilityPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

public final class AbilityMenuScreen extends Screen {
    private final int staff;

    public AbilityMenuScreen(int staff) {
        super(Component.translatable("screen.godweapons.ability_menu"));
        this.staff = Math.max(0, Math.min(AbilityCatalog.ALL.size() - 1, staff));
    }

    @Override
    protected void init() {
        int panelWidth = Math.min(340, width - 24);
        int left = (width - panelWidth) / 2;
        int top = (height - 120) / 2;
        String abilityName = AbilityCatalog.name(staff);

        addRenderableWidget(Button.builder(Component.literal("Select " + abilityName), button -> {
            ClientPacketDistributor.sendToServer(new SelectAbilityPayload(staff));
            Minecraft.getInstance().setScreenAndShow(null);
        }).bounds(left + 24, top + 48, panelWidth - 48, 24).build());

        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose())
                .bounds(width / 2 - 45, top + 80, 90, 20).build());
    }

    @Override
    public void extractRenderState(net.minecraft.client.gui.GuiGraphicsExtractor graphics,
                                   int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        graphics.centeredText(font, title, width / 2, height / 2 - 48, 0xFFFFFFFF);
        graphics.centeredText(font, Component.literal(AbilityCatalog.name(staff)), width / 2,
                height / 2 - 24, 0xFF9BEAFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
