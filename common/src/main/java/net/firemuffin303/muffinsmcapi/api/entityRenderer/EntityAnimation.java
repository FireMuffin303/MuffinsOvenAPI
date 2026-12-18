package net.firemuffin303.muffinsmcapi.api.entityRenderer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.animation.AnimationDefinition;

import java.util.Map;

public record EntityAnimation(String formatVersion,Map<String,AnimationDefinition> animations) {
    /*
    public static final Codec<EntityAnimation> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("format_version").forGetter(EntityAnimation::formatVersion)
            Codec.unboundedMap()
    ).apply(instance,EntityAnimation::new));

    public record Animation(Map<String, AnimationDefinition> animationDefinitionMap){
        public static final Codec<Animation> CODEC = RecordCodecBuilder.create(instance -> instance.group(

        ));
    }

     */
}
