package net.firemuffin303.ovenAPI.network;

import net.firemuffin303.ovenAPI.MuffinsOvenAPICommon;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.component.SwingAnimation;

public record AttackWhileUsingItemPacket(SwingAnimation swingAnimation, InteractionHand hand) implements CustomPacketPayload {
    public static final Identifier ID = MuffinsOvenAPICommon.createID("attack_while_using_item");
    public static final CustomPacketPayload.Type<AttackWhileUsingItemPacket> TYPE = new Type<>(ID);

    public static final StreamCodec<RegistryFriendlyByteBuf,AttackWhileUsingItemPacket> CODEC = new StreamCodec<RegistryFriendlyByteBuf, AttackWhileUsingItemPacket>() {
        @Override
        public AttackWhileUsingItemPacket decode(RegistryFriendlyByteBuf registryFriendlyByteBuf) {
            SwingAnimation swingAnimation1 = SwingAnimation.STREAM_CODEC.decode(registryFriendlyByteBuf);
            InteractionHand interactionHand = InteractionHand.STREAM_CODEC.decode(registryFriendlyByteBuf);
            return new AttackWhileUsingItemPacket(swingAnimation1,interactionHand);
        }

        @Override
        public void encode(RegistryFriendlyByteBuf registryFriendlyByteBuf, AttackWhileUsingItemPacket attackWhileUsingItemPacket) {
            SwingAnimation.STREAM_CODEC.encode(registryFriendlyByteBuf,attackWhileUsingItemPacket.swingAnimation);
            InteractionHand.STREAM_CODEC.encode(registryFriendlyByteBuf,attackWhileUsingItemPacket.hand);
        }
    };

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
