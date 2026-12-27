package net.firemuffin303.ovenAPI;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.firemuffin303.ovenAPI.impl.CustomRegistryHelper;
import net.firemuffin303.ovenAPI.network.CommonPacketRegistryHelper;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class OvenAPIFabricMod implements ModInitializer {
    private static final CustomRegistryHelper CUSTOM_REGISTRY_HELPER = new CustomRegistryHelper();


    @Override
    public void onInitialize() {
        // Use Fabric to bootstrap the Common mod.
        Constants.LOG.info("Hello Fabric world!");
        MuffinsOvenAPICommon.init();

        CommonPacketRegistryHelper.initialClientToServerPacket(new CommonPacketRegistryHelper.ClientToServerPacketInfo() {
            @Override
            public void register(CustomPacketPayload.Type type, StreamCodec streamCodec, CommonPacketRegistryHelper.ClientToServerPacketHandler clientToServerPacketHandler) {
                PayloadTypeRegistry.serverboundPlay().register(type,streamCodec);
                ServerPlayNetworking.registerGlobalReceiver(type, (payload, context) -> {
                    clientToServerPacketHandler.handle(payload,context.server(),context.player());
                });
            }
        });
    }

    public static CustomRegistryHelper getCustomRegistryHelper(){
        return CUSTOM_REGISTRY_HELPER;
    }
}
