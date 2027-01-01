package net.firemuffin303.ovenAPI;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.firemuffin303.ovenAPI.api.command.CommandHandler;
import net.firemuffin303.ovenAPI.api.command.CommandRegistry;
import net.firemuffin303.ovenAPI.impl.CustomRegistryHelper;
import net.firemuffin303.ovenAPI.network.CommonPacketHelper;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class OvenAPIFabricMod implements ModInitializer {
    private static final CustomRegistryHelper CUSTOM_REGISTRY_HELPER = new CustomRegistryHelper();


    @Override
    public void onInitialize() {
        // Use Fabric to bootstrap the Common mod.
        MuffinsOvenAPICommon.init();

        CommonPacketHelper.initialClientToServerPacket(new CommonPacketHelper.ClientToServerPacketInfo() {
            @Override
            public void register(CustomPacketPayload.Type type, StreamCodec streamCodec, CommonPacketHelper.ClientToServerPacketHandler clientToServerPacketHandler) {
                PayloadTypeRegistry.serverboundPlay().register(type,streamCodec);
                ServerPlayNetworking.registerGlobalReceiver(type, (payload, context) -> {
                    clientToServerPacketHandler.handle(payload,context.server(),context.player());
                });
            }
        });

        CommonPacketHelper.initialServerToClientPacket(new CommonPacketHelper.ServerToClientPacketInfo() {
            @Override
            public void register(CustomPacketPayload.Type type, StreamCodec streamCodec, CommonPacketHelper.ServerToClientPacketHandler serverToClientPacketHandler) {
                PayloadTypeRegistry.clientboundPlay().register(type,streamCodec);
                ClientPlayNetworking.registerGlobalReceiver(type,(payload, context) -> {
                    serverToClientPacketHandler.handle(payload,context.client(),context.player());
                });
            }
        });


        CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, selection) -> {
            for(CommandHandler commandHandler : CommandRegistry.getCommandHandlers()){
                commandHandler.handle(dispatcher,buildContext,selection);
            }
        });

        //Client Player Camera Tick
    }

    public static CustomRegistryHelper getCustomRegistryHelper(){
        return CUSTOM_REGISTRY_HELPER;
    }
}
