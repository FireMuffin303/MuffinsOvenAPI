package net.firemuffin303.ovenAPI.platform;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.firemuffin303.ovenAPI.impl.attachment.AttachmentWrapper;
import net.firemuffin303.ovenAPI.impl.attachment.DataAttachment;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.RenderStateWrapper;
import net.firemuffin303.ovenAPI.platform.services.IDataHelper;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class FabricDataHelper implements IDataHelper {
    private static final Map<Identifier,AttachmentType<?>> ATTACHMENT_TYPE_MAP = new HashMap<>();
    private static final Map<Identifier, RenderStateDataKey<?>> DATA_KEY_MAP = new HashMap<>();

    @Override
    public <T> AttachmentWrapper<T> registerAttachment(Identifier identifier, DataAttachment.Builder<T> tBuilder) {
        if(ATTACHMENT_TYPE_MAP.containsKey(identifier)){
            throw new RuntimeException(identifier + " already registered!");
        }


        AttachmentType<T> attachmentType = AttachmentRegistry.create(identifier, builder -> {
            builder.initializer(tBuilder::getInitial);

            if(tBuilder.getPersistent() != null){
                builder.persistent(tBuilder.getPersistent());
            }

            if(tBuilder.getStreamCodec() != null){
                builder.syncWith(tBuilder.getStreamCodec(), AttachmentSyncPredicate.all());
            }

            if(tBuilder.isCopyOnDeath()){
                builder.copyOnDeath();
            }
        });

        ATTACHMENT_TYPE_MAP.put(identifier,attachmentType);
        return new AttachmentWrapper<>(identifier);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getAttachment(Entity entity, Identifier identifier) {
        return (T) entity.getAttached(ATTACHMENT_TYPE_MAP.get(identifier));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> void setAttachment(Entity entity, Identifier identifier, T data) {
        entity.setAttached((AttachmentType<? super T>) ATTACHMENT_TYPE_MAP.get(identifier),data);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends EntityRenderState,D> D getRenderStateData(T state, Identifier identifier) {
       return (D) state.getData(DATA_KEY_MAP.get(identifier));
    }
}
