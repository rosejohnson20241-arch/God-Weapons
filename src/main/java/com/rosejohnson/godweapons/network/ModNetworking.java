package com.rosejohnson.godweapons.network;

import com.rosejohnson.godweapons.GodWeapons;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

@EventBusSubscriber(modid = GodWeapons.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class ModNetworking {
    private ModNetworking() {}
    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(SelectAbilityPayload.TYPE, SelectAbilityPayload.STREAM_CODEC,
                (payload, context) -> {
                    int id = payload.abilityId();
                    if (id >= 0 && id < 20 && context.player() instanceof net.minecraft.server.level.ServerPlayer player) {
                        player.getPersistentData().putInt("godweapons_selected_ability", id);
                    }
                });
    }
}