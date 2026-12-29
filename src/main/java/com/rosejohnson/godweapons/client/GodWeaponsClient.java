package com.rosejohnson.godweapons.client;

import com.rosejohnson.godweapons.GodWeapons;
import com.rosejohnson.godweapons.client.screen.AbilityMenuScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = GodWeapons.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class GodWeaponsClient {
    public static final KeyMapping OPEN_ABILITY_MENU = new KeyMapping("key.godweapons.ability_menu",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V, "key.categories.godweapons");
    private GodWeaponsClient() {}
    @SubscribeEvent public static void registerKeys(RegisterKeyMappingsEvent event) { event.register(OPEN_ABILITY_MENU); }
    @EventBusSubscriber(modid = GodWeapons.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
    public static final class ClientEvents {
        private ClientEvents() {}
        @SubscribeEvent public static void onClientTick(ClientTickEvent.Post event) {
            Minecraft mc = Minecraft.getInstance();
            while (OPEN_ABILITY_MENU.consumeClick()) {
                if (mc.player == null || mc.screen != null) continue;
                ItemStack held = mc.player.getMainHandItem();
                int staff = held.is(GodWeapons.FIRE_STAFF.get()) ? 0 : held.is(GodWeapons.GRAVITY_STAFF.get()) ? 1 :
                        held.is(GodWeapons.DESTRUCTION_STAFF.get()) ? 2 : held.is(GodWeapons.ICE_STAFF.get()) ? 3 :
                        held.is(GodWeapons.SWORD_STAFF.get()) ? 4 : -1;
                if (staff >= 0) mc.setScreen(new AbilityMenuScreen(staff));
                else mc.player.displayClientMessage(net.minecraft.network.chat.Component.literal("§cHold a God Weapons staff to open its spell menu."), true);
            }
        }
    }
}