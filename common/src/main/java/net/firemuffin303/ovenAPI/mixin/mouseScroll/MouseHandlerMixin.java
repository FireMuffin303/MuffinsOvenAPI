package net.firemuffin303.ovenAPI.mixin.mouseScroll;

import com.llamalad7.mixinextras.sugar.Local;
import net.firemuffin303.ovenAPI.api.controls.scrolling.MouseScrollManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.world.InteractionResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {

    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(method = "onScroll",at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getInventory()Lnet/minecraft/world/entity/player/Inventory;"), cancellable = true)
    public void muffins$onScroll(long handle, double xoffset, double yoffset, CallbackInfo ci, @Local(name = "wheel") int wheel){
        boolean bl = false;
        for(MouseScrollManager.MouseScrollEvent mouseScrollEvent : MouseScrollManager.getEVENTS()){
            InteractionResult result = mouseScrollEvent.scroll(wheel,Math.signum(wheel),this.minecraft.player);
            if(result.consumesAction()){
                bl = true;
            }
        }

        if(bl){
            ci.cancel();
        }
    }
}
