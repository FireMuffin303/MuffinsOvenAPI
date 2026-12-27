package net.firemuffin303.ovenAPI.impl.attachment;

import net.minecraft.resources.Identifier;

public record AttachmentWrapper<T>(T data) {

    public T getOrDefault(T defaultValue){
        if(this.data == null){
            return defaultValue;
        }
        return data;
    }

}
