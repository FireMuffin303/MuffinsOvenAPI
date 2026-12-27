package net.firemuffin303.ovenAPI.platform;

import net.firemuffin303.ovenAPI.platform.services.IPacketHelper;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

public class NeoForgePacketHelper implements IPacketHelper {
    @Override
    public void sendClientToServer(CustomPacketPayload customPacketPayload) {
        ClientPacketDistributor.sendToServer(customPacketPayload);
    }
}
