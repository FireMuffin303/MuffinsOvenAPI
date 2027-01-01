package net.firemuffin303.ovenAPI.mixin.modelRenderState;

import net.firemuffin303.ovenAPI.api.modelRender.HumanoidModelRenderState;
import net.firemuffin303.ovenAPI.api.modelRender.ModelRenderStateRegistry;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.StateData;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public class HumanoidModelMixin<T extends HumanoidRenderState> {

    @Final
    @Shadow public ModelPart rightArm;
    @Shadow @Final public ModelPart leftArm;

    @Inject(method = "poseRightArm(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V",at = @At("HEAD"), cancellable = true)
    public void muffins$poseRightArm(T state, CallbackInfo ci){
        StateData stateData = StateData.createData(state);

        for(HumanoidModelRenderState humanoidModelRender : ModelRenderStateRegistry.getHumanoidRenderer()){
            if(humanoidModelRender.shouldRenderRightArm(stateData)){
                humanoidModelRender.poseArm(this.rightArm,this.leftArm, stateData,true);
                ci.cancel();
            }
        }
    }

    @Inject(method = "poseLeftArm(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V",at = @At("HEAD"), cancellable = true)
    public void muffins$poseLeftArm(T state, CallbackInfo ci){
        StateData stateData = StateData.createData(state);

        for(HumanoidModelRenderState humanoidModelRender : ModelRenderStateRegistry.getHumanoidRenderer()){
            if(humanoidModelRender.shouldRenderLeftArm(stateData)){
                humanoidModelRender.poseArm(this.rightArm,this.leftArm, stateData,false);
                ci.cancel();
            }
        }
    }
}
