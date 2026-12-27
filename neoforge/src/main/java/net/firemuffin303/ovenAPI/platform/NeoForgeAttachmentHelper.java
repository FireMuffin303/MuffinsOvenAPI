package net.firemuffin303.ovenAPI.platform;

import com.mojang.serialization.MapCodec;
import net.firemuffin303.ovenAPI.impl.attachment.AttachmentWrapper;
import net.firemuffin303.ovenAPI.impl.attachment.DataAttachment;
import net.firemuffin303.ovenAPI.platform.services.IAttachmentHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.attachment.AttachmentType;

import java.util.HashMap;
import java.util.Map;

public class NeoForgeAttachmentHelper implements IAttachmentHelper {
    public static final Map<Identifier, AttachmentType<?>> ATTACHMENT_TYPE_MAP = new HashMap<>();

    @Override
    public <T> Identifier register(Identifier identifier, DataAttachment.Builder<T> tBuilder) {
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

        ATTACHMENT_TYPE_MAP.put(identifier, builder.build());
        return identifier;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> AttachmentWrapper<T> getAttachment(Entity entity, Identifier identifier) {
        return new AttachmentWrapper<>((T) entity.getData(ATTACHMENT_TYPE_MAP.get(identifier)));
    }

    @SuppressWarnings("unchecked")
    public <T> void setData(Entity entity,Identifier identifier,T data){
        entity.setData((AttachmentType<? super T>) ATTACHMENT_TYPE_MAP.get(identifier),data);
    }
}
