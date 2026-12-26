package net.firemuffin303.ovenAPI.api.modelRender;

import java.util.ArrayList;
import java.util.List;

public class ModelRenderStateRegistry {
    private static List<HumanoidModelRenderState> HUMANOID_RENDERER = new ArrayList<>();
    private static List<FirstPersonRenderState> FIRST_PERSON_RENDERER = new ArrayList<>();

    public static void registerHumanoidRenderer(HumanoidModelRenderState humanoidModelRender){
        HUMANOID_RENDERER.add(humanoidModelRender);
    }

    public static void registerFirstPersonRenderer(FirstPersonRenderState firstPersonRenderState){
        FIRST_PERSON_RENDERER.add(firstPersonRenderState);
    }

    public static List<HumanoidModelRenderState> getHumanoidRenderer() {
        return HUMANOID_RENDERER;
    }

    public static List<FirstPersonRenderState> getFirstPersonRenderer() {
        return FIRST_PERSON_RENDERER;
    }
}
