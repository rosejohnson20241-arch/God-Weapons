package com.rosejohnson.godweapons.client;

import com.rosejohnson.godweapons.GodWeapons;
import com.rosejohnson.godweapons.client.screen.AbilityMenuScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = GodWeapons.MOD_ID, value = Dist.CLIENT)
public final class GodWeaponsClient {
    public static final KeyMapping OPEN_ABILITY_MENU = new KeyMapping(
            "key.godweapons.ability_menu", InputConstants.KEY_V, KeyMapping.Category.MISC);

    private GodWeaponsClient() {}

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(OPEN_ABILITY_MENU);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        while (OPEN_ABILITY_MENU.consumeClick()) {
            if (mc.player == null) continue;
            ItemStack held = mc.player.getMainHandItem();
            int staff = GodWeapons.staffId(held.getItem());
            if (staff >= 0) mc.setScreenAndShow(new AbilityMenuScreen(staff));
            else mc.player.displayClientMessage(Component.literal("Hold one of the 20 God Weapons staffs to open its spell menu."), true);
        }
    }
}
