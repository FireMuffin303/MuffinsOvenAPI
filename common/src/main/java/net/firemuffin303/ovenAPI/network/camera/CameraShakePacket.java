package net.firemuffin303.ovenAPI.network.camera;

import net.firemuffin303.ovenAPI.MuffinsOvenAPICommon;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record CameraShakePacket(float intensity,float time) implements CustomPacketPayload {

    public static final Type<CameraShakePacket> TYPE = new Type<>(MuffinsOvenAPICommon.createID("camera_shake"));
    public static final StreamCodec<RegistryFriendlyByteBuf,CameraShakePacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT, CameraShakePacket::intensity,
            ByteBufCodecs.FLOAT, CameraShakePacket::time,
            CameraShakePacket::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
