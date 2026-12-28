package net.firemuffin303.ovenAPI.platform.services;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public interface IPacketHelper {

    void sendClientToServer(CustomPacketPayload customPacketPayload);

    void sendServerToClient(ServerPlayer serverPlayer, CustomPacketPayload customPacketPayload);
}
