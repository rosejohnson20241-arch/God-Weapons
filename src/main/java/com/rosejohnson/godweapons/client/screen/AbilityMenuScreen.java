package com.rosejohnson.godweapons.client.screen;

import com.rosejohnson.godweapons.network.SelectAbilityPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;
import java.util.List;

public final class AbilityMenuScreen extends Screen {
    private static final List<List<String>> GROUPS = List.of(
        List.of("Fuga", "Inferno Domain", "Solar Rupture", "Dragon's Wrath"),
        List.of("Blue", "Red", "Purple", "Singularity"),
        List.of("Atomic", "Supernova", "Worldbreaker", "Void Collapse"),
        List.of("Ice Domain", "Absolute Zero", "Glacier Prison", "Frostfall"),
        List.of("Sword Rain", "Heaven's Arsenal", "Blade Storm", "Divine Execution")
    );
    private final int staff;
    public AbilityMenuScreen(int staff) { super(Component.translatable("screen.godweapons.ability_menu")); this.staff = Math.max(0, Math.min(4, staff)); }
    @Override protected void init() {
        int panelWidth = Math.min(340, width - 24); int left = (width - panelWidth) / 2; int top = (height - 174) / 2;
        List<String> choices = GROUPS.get(staff);
        for (int i = 0; i < choices.size(); i++) {
            final int abilityId = staff * 4 + i; final String abilityName = choices.get(i);
            int y = top + 55 + i * 25;
            addRenderableWidget(Button.builder(Component.literal(abilityName), button -> {
                PacketDistributor.sendToServer(new SelectAbilityPayload(abilityId));
                if (Minecraft.getInstance().player != null) Minecraft.getInstance().player.displayClientMessage(Component.literal("§bSelected: " + abilityName + " — right-click to cast"), true);
                onClose();
            }).bounds(left + 18, y, panelWidth - 36, 21).build());
        }
        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose()).bounds(width / 2 - 45, top + 160, 90, 20).build());
    }
    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        int panelWidth = Math.min(340, width - 24); int left = (width - panelWidth) / 2; int top = (height - 174) / 2;
        graphics.fill(left - 2, top - 2, left + panelWidth + 2, top + 188, 0xEE101528);
        graphics.fill(left, top, left + panelWidth, top + 3, 0xFF55DDF5);
        graphics.drawCenteredString(font, title, width / 2, top + 12, 0xFFFFFFFF);
        graphics.drawCenteredString(font, Component.literal(new String[]{"INFERNAL ARTS", "ASTRAL GRAVITY", "WORLD DESTRUCTION", "ABSOLUTE ZERO", "HEAVEN'S ARSENAL"}[staff]), width / 2, top + 30, 0xFF9BEAFF);
        graphics.drawCenteredString(font, Component.literal("Select a spell, then right-click with this staff"), width / 2, top + 43, 0xFFB8C5D8);
        super.render(graphics, mouseX, mouseY, partialTick);
    }
    @Override public boolean isPauseScreen() { return false; }
}