package net.firemuffin303.ovenAPI.impl.attachment;

import com.mojang.serialization.Codec;
import net.firemuffin303.ovenAPI.platform.Services;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

public class DataAttachment {

    public static <T> AttachmentWrapper<T> create(Identifier identifier,Builder<T> builder){
        return Services.DATA_HELPER.registerAttachment(identifier,builder);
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
