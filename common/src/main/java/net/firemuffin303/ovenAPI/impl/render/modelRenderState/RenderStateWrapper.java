package net.firemuffin303.ovenAPI.impl.render.modelRenderState;

import net.firemuffin303.ovenAPI.platform.Services;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

/*
T = Data

 */
public record RenderStateWrapper<T>(Identifier identifier) {
    public T getDataOrDefault(AvatarRenderState avatarRenderState, T defaultValue) {
        T data = Services.DATA_HELPER.getRenderStateData(avatarRenderState,identifier);
        if(data == null){
            return defaultValue;
        }

        return data;
    }

    /*
    public<S extends EntityRenderState> T getOrDefault(S state, T defaultValue){
        T data = Services.DATA_HELPER.getRenderStateData(state,identifier);
        if(data == null){
            return defaultValue;
        }
        return data;
    }

    @InternalApi
    public T setInitial(Entity entity){
        return entityConsumer.apply(entity);
    }

     */
}
