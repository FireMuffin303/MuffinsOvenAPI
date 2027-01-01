package net.firemuffin303.ovenAPI.mixin.api.modelRenderState;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.firemuffin303.ovenAPI.api.modelRender.FirstPersonRenderState;
import net.firemuffin303.ovenAPI.api.modelRender.ModelRenderStateRegistry;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.StateData;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
public abstract class FPSHandAndItemsRendererMixin {

    @Shadow
    protected abstract void applyItemArmTransform(PoseStack poseStack, HumanoidArm arm, float inverseArmHeight);

    @Shadow
    protected abstract void applyItemSwingAnimation(InteractionHand hand, float attack, PoseStack poseStack, LivingEntity.@Nullable SwingDescription currentSwing, int invert, HumanoidArm arm);

    @Shadow
    protected abstract void submitPlayerArm(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, float inverseArmHeight, float attackValue, InteractionHand hand, HumanoidArm arm, PlayerRenderState playerState);


    @Definition(id = "MapItem", type = MapItem.class)
    @Expression("? instanceof MapItem")
    @Inject(method = "submitArmWithItem", at = @At(value = "MIXINEXTRAS:EXPRESSION"), cancellable = true)
    public void muffins$render(PlayerRenderState playerState, FirstPersonHandsAndItemsRenderState state,
                               float partialTicks, float xRot, InteractionHand hand, float attack,
                               ItemStack itemStack, float inverseArmHeight, PoseStack poseStack,
                               SubmitNodeCollector submitNodeCollector, int lightCoords, CallbackInfo ci,
                               @Local(name = "isMainHand") boolean isMainHand, @Local(name = "arm")HumanoidArm arm,
                               @Local(name = "avatarRenderState")AvatarRenderState avatarRenderState){
        StateData playerData = StateData.createData(playerState);
        StateData fpsData = StateData.createData(state);
        boolean bl = false;
        boolean isRightArm = arm == HumanoidArm.RIGHT;
        for(FirstPersonRenderState firstPersonRenderState : ModelRenderStateRegistry.getFirstPersonRenderer()){
            if(firstPersonRenderState.shouldRenderFirstPerson(playerData,fpsData,itemStack)){

                Runnable defaultTransform = () -> {
                    this.applyItemArmTransform(poseStack, arm, inverseArmHeight);
                };

                Runnable swingAnimation = () -> {
                    this.applyItemSwingAnimation(hand, attack, poseStack, avatarRenderState.currentSwing, isRightArm ? 1 : -1, arm);
                };

                Runnable renderPlayerArm = () -> {
                    this.submitPlayerArm(poseStack,submitNodeCollector,lightCoords,inverseArmHeight,attack,hand,arm,playerState);
                };

                firstPersonRenderState.renderFirstPerson(playerData,fpsData,partialTicks,xRot,hand,attack,itemStack,
                        inverseArmHeight,poseStack,submitNodeCollector,lightCoords,defaultTransform,swingAnimation,
                        renderPlayerArm);

                (isMainHand ? state.mainHandRenderState : state.offHandRenderState).submit(poseStack, submitNodeCollector, lightCoords, OverlayTexture.NO_OVERLAY, 0);
                bl = true;
                break;
            }
        }

        if(bl){
            poseStack.popPose();
            ci.cancel();
        }
    }


}
