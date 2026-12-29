package net.firemuffin303.ovenAPI.mixin.fog;

import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(FogRenderer.class)
public interface FogRendererAccessor {

    @Accessor("FOG_ENVIRONMENTS")
    @Mutable
    static List<FogEnvironment> getFogEnvironments() {
        throw new AssertionError();
    }


    @Accessor("FOG_ENVIRONMENTS")
    @Mutable
    static void setFogEnvironments(List<FogEnvironment> list){
        throw new AssertionError();
    }
}
