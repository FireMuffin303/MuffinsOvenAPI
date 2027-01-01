package net.firemuffin303.ovenAPI.impl.attachment;

import net.firemuffin303.ovenAPI.platform.Services;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

public record AttachmentWrapper<T>(Identifier identifier) {

    public T getOrDefault(Entity entity, T defaultValue){
        T data = Services.DATA_HELPER.getAttachment(entity,identifier);
        if(data == null){
            return defaultValue;
        }
        return data;
    }

    public void setData(Entity entity,T data){
        Services.DATA_HELPER.setAttachment(entity,identifier,data);
    }

}
