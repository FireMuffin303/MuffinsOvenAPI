package net.firemuffin303.ovenAPI.api.modelRender;

import net.firemuffin303.ovenAPI.impl.render.modelRenderState.StateData;
import net.minecraft.client.model.geom.ModelPart;

public interface HumanoidModelRenderState {

    boolean shouldRenderRightArm(StateData data);

    boolean shouldRenderLeftArm(StateData data);

    void poseArm(ModelPart rightArm, ModelPart leftArm, StateData data, boolean isRightArm);
}
