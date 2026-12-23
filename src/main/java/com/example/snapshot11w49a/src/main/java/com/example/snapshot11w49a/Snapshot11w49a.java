package com.example.snapshot11w49a;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.GameMode;

public class Snapshot11w49a implements ModInitializer {
    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playC2S().register(ToggleGamemodePayload.ID, ToggleGamemodePayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(ToggleGamemodePayload.ID, (payload, context) -> {
            context.server().execute(() -> {
                ServerPlayerEntity player = context.player();
                GameMode nextMode = player.isCreative() ? GameMode.SURVIVAL : GameMode.CREATIVE;
                player.changeGameMode(nextMode);
                player.sendMessage(Text.literal("§b[11w49a] Gamemode switched to " + nextMode.getName()), true);
            });
        });
    }
}
