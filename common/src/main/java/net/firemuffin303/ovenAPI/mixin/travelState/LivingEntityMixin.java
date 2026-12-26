package net.firemuffin303.ovenAPI.mixin.travelState;

import net.firemuffin303.ovenAPI.api.travelState.TravelState;
import net.firemuffin303.ovenAPI.api.travelState.TravelStateRegistry;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Inject(method = "travel",at = @At("HEAD"), cancellable = true)
    public void muffins$travelState(Vec3 input, CallbackInfo ci){
        LivingEntity livingEntity = (LivingEntity) (Object) this;
        boolean bl = false;
        for(TravelState travelState : TravelStateRegistry.getTravelState()){
            if(travelState.shouldTravel(livingEntity,input)){
                travelState.travel(livingEntity,input);
                bl = true;
            }
        }

        if(bl){
            ci.cancel();
        }
    }

}
