package net.firemuffin303.ovenAPI.platform.services;

import net.firemuffin303.ovenAPI.impl.attachment.AttachmentWrapper;
import net.firemuffin303.ovenAPI.impl.attachment.DataAttachment;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.RenderStateWrapper;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

import java.util.function.Function;

public interface IDataHelper {

    <T> AttachmentWrapper<T> registerAttachment(Identifier identifier, DataAttachment.Builder<T> tBuilder);

    <T> T getAttachment(Entity entity, Identifier identifier);

    <T> void setAttachment(Entity entity, Identifier identifier, T data);

    <T extends EntityRenderState,D> D getRenderStateData(T state,Identifier identifier);

}
