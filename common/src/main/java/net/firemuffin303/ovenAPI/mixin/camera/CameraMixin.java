package net.firemuffin303.ovenAPI.mixin.camera;

import com.llamalad7.mixinextras.sugar.Local;
import net.firemuffin303.ovenAPI.api.OvenMath;
import net.firemuffin303.ovenAPI.impl.camera.CameraAPI;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Debug(export = true)
@Mixin(Camera.class)
public abstract class CameraMixin {
    @Shadow
    public abstract float yaw();

    @Shadow
    public abstract float xRot();

    @Shadow
    @Deprecated
    protected abstract void setRotation(float yRot, float xRot);

    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    private float yRot;

    @Shadow
    private float xRot;

    @Inject(method = "update",at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;alignWithEntity(F)V",shift = At.Shift.AFTER))
    public void muffins$tick(CallbackInfo ci, @Local(argsOnly = true)DeltaTracker deltaTracker){
        deltaTracker.getGameTimeDeltaPartialTick(false);

        Vec2 vec2 = CameraAPI.handleShake(this.xRot(),this.yaw(),this.minecraft.player);
        if(!vec2.equals(Vec2.ZERO)){
            this.setRotation(vec2.y, vec2.x);
        }
    }

}
