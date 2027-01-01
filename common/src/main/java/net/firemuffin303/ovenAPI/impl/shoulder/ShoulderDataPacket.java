package net.firemuffin303.ovenAPI.impl.shoulder;

import net.firemuffin303.ovenAPI.MuffinsOvenAPICommon;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record ShoulderDataPacket(CompoundTag entityTag,boolean isRight) implements CustomPacketPayload {
    public static Type<ShoulderDataPacket> TYPE = new Type<>(MuffinsOvenAPICommon.createID("shoulder_data"));

    public static StreamCodec<RegistryFriendlyByteBuf,ShoulderDataPacket> CODEC = new StreamCodec<RegistryFriendlyByteBuf, ShoulderDataPacket>() {
        @Override
        public ShoulderDataPacket decode(RegistryFriendlyByteBuf registryFriendlyByteBuf) {
            return new ShoulderDataPacket(registryFriendlyByteBuf.readLenientJsonWithCodec(CompoundTag.CODEC),registryFriendlyByteBuf.readBoolean());
        }

        @Override
        public void encode(RegistryFriendlyByteBuf o, ShoulderDataPacket shoulderDataPacket) {
            o.writeJsonWithCodec(CompoundTag.CODEC,shoulderDataPacket.entityTag);
            o.writeBoolean(shoulderDataPacket.isRight());
        }
    };

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
