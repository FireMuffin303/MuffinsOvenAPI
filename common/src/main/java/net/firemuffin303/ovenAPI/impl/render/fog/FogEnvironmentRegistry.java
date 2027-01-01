package net.firemuffin303.ovenAPI.impl.render.fog;

import net.firemuffin303.ovenAPI.mixin.fog.FogRendererAccessor;
import net.firemuffin303.ovenAPI.mixin.fog.GameRendererAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import org.apache.logging.log4j.util.InternalApi;

import java.util.ArrayList;
import java.util.List;

public class FogEnvironmentRegistry {
    private static final List<FogEnvironment> FOG_ENVIRONMENTS = new ArrayList<>();


    public static void registerFog(FogEnvironment fogEnvironment){
        FOG_ENVIRONMENTS.add(fogEnvironment);
    }

    @InternalApi
    public static List<FogEnvironment> getFogEnvironments() {
        return FOG_ENVIRONMENTS;
    }
}
