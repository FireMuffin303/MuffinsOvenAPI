package net.firemuffin303.ovenAPI.platform;

import com.mojang.logging.LogUtils;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.firemuffin303.ovenAPI.impl.attachment.AttachmentWrapper;
import net.firemuffin303.ovenAPI.impl.attachment.DataAttachment;
import net.firemuffin303.ovenAPI.platform.services.IAttachmentHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

import java.util.HashMap;
import java.util.Map;

public class FabricAttachmentHelper implements IAttachmentHelper {
    private static final Map<Identifier,AttachmentType<?>> ATTACHMENT_TYPE_MAP = new HashMap<>();


    @Override
    public <T> Identifier register(Identifier identifier, DataAttachment.Builder<T> tBuilder) {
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
        return identifier;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> AttachmentWrapper<T> getAttachment(Entity entity, Identifier identifier) {
        return new AttachmentWrapper<>((T) entity.getAttached(ATTACHMENT_TYPE_MAP.get(identifier)));
    }

    @Override
    public <T> void setData(Entity entity, Identifier identifier, T data) {
        entity.setAttached((AttachmentType<? super T>) ATTACHMENT_TYPE_MAP.get(identifier),data);
    }
}
