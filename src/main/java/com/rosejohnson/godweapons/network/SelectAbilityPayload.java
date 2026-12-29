package com.rosejohnson.godweapons.network;

import com.rosejohnson.godweapons.GodWeapons;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record SelectAbilityPayload(int abilityId) implements CustomPacketPayload {
    public static final Type<SelectAbilityPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(GodWeapons.MOD_ID, "select_ability"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SelectAbilityPayload> STREAM_CODEC =
            StreamCodec.composite(ByteBufCodecs.VAR_INT, SelectAbilityPayload::abilityId, SelectAbilityPayload::new);
    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
}