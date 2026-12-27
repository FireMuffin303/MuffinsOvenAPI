package net.firemuffin303.ovenAPI.mixin.attack;

import net.firemuffin303.ovenAPI.impl.attacking.AttackWhileUsingItem;
import net.firemuffin303.ovenAPI.impl.attacking.AttackWhileUsingItemClient;
import net.firemuffin303.ovenAPI.network.AttackWhileUsingItemPacket;
import net.firemuffin303.ovenAPI.network.CommonPacketRegistryHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Debug(export = true)
@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    @Shadow
    @Nullable
    public LocalPlayer player;

    @Shadow
    protected int missTime;

    @Shadow
    @org.jspecify.annotations.Nullable
    public MultiPlayerGameMode gameMode;

    @Inject(method = "startAttack", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;get(Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;",
            ordinal =0))
    public void muffins$handleAttack(CallbackInfoReturnable<Boolean> cir){
        //Check Custom Attack
        //
    }



    @Inject(method = "handleKeybinds",at = @At(value = "INVOKE_ASSIGN", target = "Lnet/minecraft/client/KeyMapping;consumeClick()Z",ordinal = 8,shift = At.Shift.BY,by = 1))
    public void muffins$clickWhenUseItem(CallbackInfo ci){
        if(this.missTime <= 0){
            AttackWhileUsingItemClient.startAttack(this.player);
            if(this.gameMode.hasMissTime()){
                this.missTime = 10;
            }
        }
    }
}
