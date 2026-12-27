package net.firemuffin303.ovenAPI.platform.services;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public interface IPacketHelper {

    void sendClientToServer(CustomPacketPayload customPacketPayload);
}
