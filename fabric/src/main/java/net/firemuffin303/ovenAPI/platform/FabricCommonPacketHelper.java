package net.firemuffin303.ovenAPI.platform;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.firemuffin303.ovenAPI.network.CommonPacketRegistryHelper;
import net.firemuffin303.ovenAPI.platform.services.IPacketHelper;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class FabricCommonPacketHelper implements IPacketHelper {


    public <T extends CustomPacketPayload> void registerClientToServer(CustomPacketPayload.Type<T> type, StreamCodec<? super FriendlyByteBuf, T> codec, CommonPacketRegistryHelper.ClientToServerPacketHandler<T> clientToServerPacketHandler) {
        PayloadTypeRegistry.serverboundPlay().register(type,codec);
        ServerPlayNetworking.registerGlobalReceiver(type, (payload, context) -> {
            clientToServerPacketHandler.handle(payload,context.server(),context.player());
        });
    }

    public <T extends CustomPacketPayload> void registerServerToClient(CustomPacketPayload.Type<T> type, StreamCodec<? super FriendlyByteBuf, T> codec, CommonPacketRegistryHelper.ServerToClientPacketHandler<T> serverToClientPacketHandler) {
        PayloadTypeRegistry.clientboundPlay().register(type,codec);
        ClientPlayNetworking.registerGlobalReceiver(type, (payload, context) -> {
            serverToClientPacketHandler.handle(payload,context.client(),context.player());
        });
    }

    @Override
    public void sendClientToServer(CustomPacketPayload customPacketPayload) {
        ClientPlayNetworking.send(customPacketPayload);
    }
}
