package com.example.snapshot11w49a;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record ToggleGamemodePayload() implements CustomPayload {
    public static final CustomPayload.Id<ToggleGamemodePayload> ID =
        new CustomPayload.Id<>(Identifier.of("snapshot11w49a", "toggle_gamemode"));

    public static final PacketCodec<RegistryByteBuf, ToggleGamemodePayload> CODEC =
        PacketCodec.unit(new ToggleGamemodePayload());

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
