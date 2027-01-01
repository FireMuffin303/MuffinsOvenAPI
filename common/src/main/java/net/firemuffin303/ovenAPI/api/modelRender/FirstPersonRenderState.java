package net.firemuffin303.ovenAPI.api.modelRender;

import com.mojang.blaze3d.vertex.PoseStack;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.StateData;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public interface FirstPersonRenderState {
    boolean shouldRenderFirstPerson(StateData playerData, StateData fpsData,ItemStack itemStack);

    void renderFirstPerson(StateData playerData, StateData fpsData, float partialTicks, float xRot,
                           InteractionHand hand, float attack, ItemStack itemStack,
                           float inverseArmHeight, PoseStack poseStack, SubmitNodeCollector submitNodeCollector,
                           int lightCoords, Runnable defaultTransform, Runnable defaultAttackAnimation,
                           Runnable renderPlayerArm);
}
