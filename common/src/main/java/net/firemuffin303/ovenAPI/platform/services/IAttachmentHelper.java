package net.firemuffin303.ovenAPI.platform.services;

import net.firemuffin303.ovenAPI.impl.attachment.AttachmentWrapper;
import net.firemuffin303.ovenAPI.impl.attachment.DataAttachment;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

public interface IAttachmentHelper {

    <T> Identifier register(Identifier identifier, DataAttachment.Builder<T> tBuilder);

    <T> AttachmentWrapper<T> getAttachment(Entity entity, Identifier identifier);

    public <T> void setData(Entity entity,Identifier identifier,T data);
}
