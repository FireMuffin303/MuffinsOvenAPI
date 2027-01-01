package net.firemuffin303.testingGround;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.firemuffin303.ovenAPI.api.modelRender.FirstPersonRenderState;
import net.firemuffin303.ovenAPI.api.modelRender.HumanoidModelRenderState;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.StateData;
import net.firemuffin303.testingGround.registry.ModItems;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class NewItemRender implements HumanoidModelRenderState, FirstPersonRenderState {
    @Override
    public boolean shouldRenderRightArm(StateData data) {
        return data.getRightHandStack().is(ModItems.A_BLOCK.get());
    }

    @Override
    public boolean shouldRenderLeftArm(StateData data) {
        return data.getLeftHandStack().is(ModItems.A_BLOCK.get());
    }

    @Override
    public void poseArm(ModelPart rightArm, ModelPart leftArm, StateData data, boolean isRightArm) {
        ModelPart itemArm = isRightArm ? rightArm : leftArm;
        itemArm.xRot = Mth.TWO_PI * 0.5f;

    }

    @Override
    public boolean shouldRenderFirstPerson(StateData playerData, StateData fpsData,ItemStack itemStack) {
        return itemStack.is(ModItems.A_BLOCK.get());
    }

    @Override
    public void renderFirstPerson(StateData playerData, StateData fpsData, float partialTicks, float xRot,
                                  InteractionHand hand, float attack, ItemStack itemStack, float inverseArmHeight,
                                  PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords,
                                  Runnable defaultTransform,Runnable defaultAttackAnimation,Runnable renderPlayerArm) {
        defaultTransform.run();
        //defaultAttackAnimation.run();
        //renderPlayerArm.run();

        AvatarRenderState avatarRenderState = (AvatarRenderState) playerData.getDataOrDefault("avatarRenderState",null);
        if(avatarRenderState != null){
            float tick = avatarRenderState.ageInTicks;
            poseStack.translate(-0.2f * inverseArmHeight,(Mth.sin(tick * 0.1f) * 0.05f) + 0.2f,-0f);
            poseStack.rotate(Axis.YP,Mth.TWO_PI * (tick * 0.01f) );
            float scale = 0.4f;
            poseStack.scale(scale,scale,scale);
        }
    }


}
