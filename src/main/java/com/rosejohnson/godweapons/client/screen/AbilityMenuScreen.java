package com.rosejohnson.godweapons.client.screen;

import com.rosejohnson.godweapons.gameplay.AbilityCatalog;
import com.rosejohnson.godweapons.network.SelectAbilityPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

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
        int top = (height - 150) / 2;
        String abilityName = AbilityCatalog.name(staff);

        addRenderableWidget(Button.builder(Component.literal("Equip " + abilityName), button -> {
            PacketDistributor.sendToServer(new SelectAbilityPayload(staff));
            if (Minecraft.getInstance().player != null) {
                Minecraft.getInstance().player.displayClientMessage(
                        Component.literal("§bSelected: " + abilityName + " — right-click to cast"), true);
            }
            onClose();
        }).bounds(left + 24, top + 78, panelWidth - 48, 24).build());

        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose())
                .bounds(width / 2 - 45, top + 112, 90, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        int panelWidth = Math.min(340, width - 24);
        int left = (width - panelWidth) / 2;
        int top = (height - 150) / 2;
        graphics.fill(left - 2, top - 2, left + panelWidth + 2, top + 142, 0xEE101528);
        graphics.fill(left, top, left + panelWidth, top + 3, 0xFF55DDF5);
        graphics.drawCenteredString(font, title, width / 2, top + 16, 0xFFFFFFFF);
        graphics.drawCenteredString(font, Component.literal(AbilityCatalog.name(staff)), width / 2, top + 43, 0xFF9BEAFF);
        graphics.drawCenteredString(font, Component.literal("This staff is bound to this signature spell."), width / 2, top + 61, 0xFFB8C5D8);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
