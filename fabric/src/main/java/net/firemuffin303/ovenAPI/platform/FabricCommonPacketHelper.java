package net.firemuffin303.ovenAPI.platform;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.firemuffin303.ovenAPI.platform.services.IPacketHelper;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public class FabricCommonPacketHelper implements IPacketHelper {

    @Override
    public void sendClientToServer(CustomPacketPayload customPacketPayload) {
        ClientPlayNetworking.send(customPacketPayload);
    }

    @Override
    public void sendServerToClient(ServerPlayer player, CustomPacketPayload customPacketPayload) {
        ServerPlayNetworking.send(player,customPacketPayload);
    }
}
