package net.firemuffin303.ovenAPI.impl.render.modelRenderState;

import net.firemuffin303.ovenAPI.MuffinsOvenAPICommon;
import net.firemuffin303.ovenAPI.platform.Services;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import org.apache.logging.log4j.util.InternalApi;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class RenderStateManager {
    private static final List<RenderStateRegistryData<?>> DATA = new ArrayList<>();
    private static final List<AvatarRenderStateRegistryData<?>> AVATAR_DATA = new ArrayList<>();


    public static <T> RenderStateWrapper<T> register(Identifier identifier, Class<? extends EntityRenderer<?,?>> renderer, Function<Entity,T> function){
        DATA.add(new RenderStateRegistryData<>(identifier,renderer,function));
        return new RenderStateWrapper<>(identifier);
    }

    public static <T> RenderStateWrapper<T> registerAvatar(Identifier identifier, Function<Entity,T> function){
        AVATAR_DATA.add(new AvatarRenderStateRegistryData<>(identifier,function));
        return new RenderStateWrapper<>(identifier);
    }

    @InternalApi
    public static void initial(RenderStateRegister renderStateRegister,AvatarRenderStateRegister avatarRenderStateRegister){
        DATA.forEach(renderStateRegistryData -> {
            renderStateRegister.register(renderStateRegistryData.identifier,renderStateRegistryData.renderer,renderStateRegistryData.function);
        });

        AVATAR_DATA.forEach(data -> {
            avatarRenderStateRegister.register(data.identifier,data.function);
        });
    }

    public record RenderStateRegistryData<T>(Identifier identifier, Class<? extends EntityRenderer<?,?>> renderer, Function<Entity,T> function){

    }
    public record AvatarRenderStateRegistryData<T>(Identifier identifier, Function<Entity,T> function) {

    }

    public interface RenderStateRegister{
       <T> void register(Identifier identifier, Class<? extends EntityRenderer<? extends Entity,? extends EntityRenderState>> e,Function<Entity,T> data);
    }

    public interface AvatarRenderStateRegister{
        <T> void register(Identifier identifier, Function<Entity,T> data);
    }
}
