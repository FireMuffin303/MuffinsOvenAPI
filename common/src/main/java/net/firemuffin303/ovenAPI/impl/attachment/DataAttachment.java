package net.firemuffin303.ovenAPI.impl.attachment;

import com.mojang.serialization.Codec;
import net.firemuffin303.ovenAPI.platform.Services;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

public class DataAttachment {

    public static <T> Identifier create(Identifier identifier,Builder<T> builder){
        return Services.ATTACHMENT_HELPER.register(identifier,builder);
    }

    public static <T> AttachmentWrapper<T> getData(Entity entity,Identifier identifier){
        return Services.ATTACHMENT_HELPER.getAttachment(entity, identifier);
    }

    public static <T> void setData(Entity entity,Identifier identifier,T data){
        Services.ATTACHMENT_HELPER.setData(entity,identifier,data);
    }


    public static class Builder<T>{

        T initial;
        Codec<T> persistent;
        StreamCodec<? super RegistryFriendlyByteBuf,T> streamCodec;
        boolean copyOnDeath = false;

        public Builder(T initial){
            this.initial = initial;
        }


        public Builder<T> persistent(Codec<T> codec){
            this.persistent = codec;
            return this;
        }

        public Builder<T> sync(StreamCodec<? super RegistryFriendlyByteBuf,T> b){
            this.streamCodec = b;
            return this;
        }

        public Builder<T> copyOnDeath(){
            this.copyOnDeath = true;
            return this;
        }

        public T getInitial() {
            return initial;
        }

        public Codec<T> getPersistent() {
            return persistent;
        }

        public StreamCodec<? super RegistryFriendlyByteBuf, T> getStreamCodec() {
            return streamCodec;
        }

        public boolean isCopyOnDeath() {
            return copyOnDeath;
        }

        /*
        Builder<T> syncPredicate(BiPredicate<?, ServerPlayer> predicate){

        }

         */

    }
}
