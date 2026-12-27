package net.firemuffin303.ovenAPI;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.firemuffin303.ovenAPI.network.CommonPacketRegistryHelper;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class OvenAPIFabricClientMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

    }
}
