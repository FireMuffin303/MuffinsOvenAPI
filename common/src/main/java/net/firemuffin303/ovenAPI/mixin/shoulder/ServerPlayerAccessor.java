package net.firemuffin303.ovenAPI.mixin.shoulder;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ServerPlayer.class)
public interface ServerPlayerAccessor {

    @Accessor("timeEntitySatOnShoulder")
    void setTimeEntitySatOnShoulder(long time);

    @Accessor("timeEntitySatOnShoulder")
    long getTimeEntitySatOnShoulder();
}
