package net.firemuffin303.ovenAPI.network;

import net.firemuffin303.ovenAPI.platform.Services;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import org.apache.logging.log4j.util.InternalApi;

import java.util.ArrayList;
import java.util.List;

public class CommonPacketRegistryHelper {
    private static final List<ClientPacketBuffer> SERVER_BOUNDS = new ArrayList<>();


    public static <T extends CustomPacketPayload> void registerClientToServerPacket(
            CustomPacketPayload.Type<T> type,
            StreamCodec<? extends FriendlyByteBuf,T> codec,
            ClientToServerPacketHandler<T> clientToServerPacketHandler
            ){
        SERVER_BOUNDS.add(new ClientPacketBuffer<>(type,codec,clientToServerPacketHandler));
    }


    //Serverbound
    @InternalApi
    public static void initialClientToServerPacket(ClientToServerPacketInfo clientToServerPacketInfo){
        SERVER_BOUNDS.forEach(clientPacketBuffer -> {
            clientToServerPacketInfo.register(clientPacketBuffer.type,clientPacketBuffer.streamCodec,clientPacketBuffer.handler);
        });

    }

    //Clientbound
    public static void initialServerToClientPacket(ServerToClientPacketInfo serverToClientPacketInfo){

    }

    public static void sendClientToServer(CustomPacketPayload customPacketPayload){
        Services.COMMON_PACKET_HELPER.sendClientToServer(customPacketPayload);
    }


    public record ClientPacketBuffer<T extends CustomPacketPayload,B extends FriendlyByteBuf>(CustomPacketPayload.Type<T> type,StreamCodec<? super B,T> streamCodec,ClientToServerPacketHandler<T> handler){

    }


    public interface ClientToServerPacketInfo<B extends FriendlyByteBuf>{
        <T extends CustomPacketPayload> void register(CustomPacketPayload.Type<T> type,
                                                      StreamCodec<? super B, T> streamCodec, ClientToServerPacketHandler<T> clientToServerPacketHandler);
    }

    public interface ClientToServerPacketHandler<T extends CustomPacketPayload>{
        void handle(T packet, MinecraftServer server, ServerPlayer sender);
    }


    public interface ServerToClientPacketInfo<B extends FriendlyByteBuf>{
        <T extends CustomPacketPayload> void register(CustomPacketPayload.Type<T> type,
                                                      StreamCodec<? super B, T> streamCodec, ClientToServerPacketHandler<T> clientToServerPacketHandler);
    }

    public interface ServerToClientPacketHandler<T extends CustomPacketPayload>{
        void handle(T packet, Minecraft minecraft, LocalPlayer player);
    }
}
