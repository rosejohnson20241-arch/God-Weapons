package com.rosejohnson.godweapons.network;

import com.rosejohnson.godweapons.GodWeapons;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

@EventBusSubscriber(modid = GodWeapons.MOD_ID)
public final class ModNetworking {
    private ModNetworking() {}

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(SelectAbilityPayload.TYPE, SelectAbilityPayload.STREAM_CODEC,
                (payload, context) -> {
                    int id = payload.abilityId();
                    if (id < 0 || id >= GodWeapons.STAFFS.size()) return;
                    if (context.player() instanceof net.minecraft.server.level.ServerPlayer player) {
                        // The wheel summons only the chosen staff into the active hand.
                        // The previously selected staff is replaced, so the player never
                        // needs to carry a stack of all twenty staffs.
                        player.setItemInHand(InteractionHand.MAIN_HAND,
                                new ItemStack(GodWeapons.STAFFS.get(id).get()));
                        player.getPersistentData().putInt("godweapons_selected_ability", id);
                    }
                });
    }
}
