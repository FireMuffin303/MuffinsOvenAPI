package net.firemuffin303.testingGround.chargeTimer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record ChargeTimerAttachment(int timer) {

    public static Codec<ChargeTimerAttachment> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("timer").forGetter(attachment -> attachment.timer)
    ).apply(instance,ChargeTimerAttachment::new));

    public static StreamCodec<RegistryFriendlyByteBuf,ChargeTimerAttachment> STREAM = StreamCodec.composite(ByteBufCodecs.INT,ChargeTimerAttachment::timer,ChargeTimerAttachment::new);

    public ChargeTimerAttachment(){
        this(0);
    }

}
