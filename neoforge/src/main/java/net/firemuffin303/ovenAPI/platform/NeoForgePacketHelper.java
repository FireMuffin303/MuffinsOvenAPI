package net.firemuffin303.ovenAPI.platform;

import net.firemuffin303.ovenAPI.platform.services.IPacketHelper;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;

public class NeoForgePacketHelper implements IPacketHelper {
    @Override
    public void sendClientToServer(CustomPacketPayload customPacketPayload) {
        ClientPacketDistributor.sendToServer(customPacketPayload);
    }

    @Override
    public void sendServerToClient(ServerPlayer serverPlayer, CustomPacketPayload customPacketPayload) {
        PacketDistributor.sendToPlayer(serverPlayer,customPacketPayload);
    }
}
