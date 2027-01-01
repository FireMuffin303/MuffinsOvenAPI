package net.firemuffin303.ovenAPI.platform;

import com.mojang.serialization.MapCodec;
import net.firemuffin303.ovenAPI.impl.attachment.AttachmentWrapper;
import net.firemuffin303.ovenAPI.impl.attachment.DataAttachment;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.RenderStateWrapper;
import net.firemuffin303.ovenAPI.platform.services.IDataHelper;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.attachment.AttachmentType;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class NeoForgeDataHelper implements IDataHelper {
    public static final Map<Identifier, AttachmentType<?>> ATTACHMENT_TYPE_MAP = new HashMap<>();
    public static final Map<Identifier, ContextKey<?>> RENDER_STATE_DATA_KEY = new HashMap<>();

    @Override
    public <T> AttachmentWrapper<T> registerAttachment(Identifier identifier, DataAttachment.Builder<T> tBuilder) {
        if(ATTACHMENT_TYPE_MAP.containsKey(identifier)){
            throw new RuntimeException(identifier + " already registered!");
        }


        AttachmentType.Builder<T> builder = AttachmentType.builder(tBuilder::getInitial);
        if(tBuilder.getPersistent() != null){
            builder.serialize(MapCodec.assumeMapUnsafe(tBuilder.getPersistent()));
        }

        if(tBuilder.getStreamCodec() != null){
            builder.sync(tBuilder.getStreamCodec());
        }

        AttachmentType<T> attachmentType = builder.build();
        ATTACHMENT_TYPE_MAP.put(identifier, attachmentType);

        return new AttachmentWrapper<>(identifier);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getAttachment(Entity entity, Identifier identifier) {
        return (T) entity.getData(ATTACHMENT_TYPE_MAP.get(identifier));
    }

    @SuppressWarnings("unchecked")
    public <T> void setAttachment(Entity entity, Identifier identifier, T data){
        entity.setData((AttachmentType<? super T>) ATTACHMENT_TYPE_MAP.get(identifier),data);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends EntityRenderState,D> D getRenderStateData(T state, Identifier identifier) {
        return (D) state.getRenderData(RENDER_STATE_DATA_KEY.get(identifier));
    }
}
