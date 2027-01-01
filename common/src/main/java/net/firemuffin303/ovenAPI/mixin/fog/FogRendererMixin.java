package net.firemuffin303.ovenAPI.mixin.fog;

import net.firemuffin303.ovenAPI.impl.render.fog.FogEnvironmentRegistry;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {

    @Inject(method = "<init>",at = @At("TAIL"))
    public void muffins$registerFog(CallbackInfo ci){
        List<FogEnvironment> fogEnvironmentList = new ArrayList<>(FogRendererAccessor.getFogEnvironments());
        List<FogEnvironment> modedFogEnvironments = FogEnvironmentRegistry.getFogEnvironments();
        modedFogEnvironments.addAll(fogEnvironmentList);
        FogRendererAccessor.setFogEnvironments(modedFogEnvironments);
    }
}
