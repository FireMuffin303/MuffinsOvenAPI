package net.firemuffin303.muffinsmcapi.api.entityRenderer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;

public record OvenModelHolder(String formatVersion,List<ModelGeometry> modelGeometry) {
    public static final Codec<OvenModelHolder> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("format_version").forGetter(OvenModelHolder::formatVersion),
            ModelGeometry.CODEC.listOf().fieldOf("minecraft:geometry").forGetter(a -> a.modelGeometry)
    ).apply(instance,OvenModelHolder::new));

}
