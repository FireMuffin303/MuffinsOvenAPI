package net.firemuffin303.muffinsmcapi.api.entityRenderer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.Util;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public record ModelGeometry(ModelDescription modelDescription,List<ModelBone> bones) {
    public static final Codec<ModelGeometry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        ModelDescription.CODEC.fieldOf("description").forGetter(ModelGeometry::modelDescription),
            ModelBone.CODEC.listOf().fieldOf("bones").forGetter(ModelGeometry::bones)
    ).apply(instance,ModelGeometry::new));

    public record ModelDescription(String identifier, int textureWidth, int textureHeight, int visibleBoundsWidth, int visibleBoundsHeight, Vec3 visibleBoundsOffset){
        public static final Codec<ModelDescription> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.STRING.fieldOf("identifier").forGetter(ModelDescription::identifier),
                Codec.INT.fieldOf("texture_width").forGetter(ModelDescription::textureWidth),
                Codec.INT.fieldOf("texture_height").forGetter(ModelDescription::textureHeight),
                Codec.INT.fieldOf("visible_bounds_width").forGetter(ModelDescription::visibleBoundsWidth),
                Codec.INT.fieldOf("visible_bounds_height").forGetter(ModelDescription::visibleBoundsHeight),
                Vec3.CODEC.fieldOf("visible_bounds_offset").forGetter(ModelDescription::visibleBoundsOffset)
        ).apply(instance,ModelDescription::new));
    }

    public record ModelBone(String name,String parent,Vec3 pivot,List<ModelCube> modelCubes){
        public static final Codec<ModelBone> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.STRING.fieldOf("name").forGetter(ModelBone::name),
                Codec.STRING.optionalFieldOf("parent","").forGetter(ModelBone::parent),
                Vec3.CODEC.fieldOf("pivot").forGetter(ModelBone::pivot),
                ModelCube.CODEC.listOf().optionalFieldOf("cubes",List.of()).forGetter(ModelBone::modelCubes)
        ).apply(instance,ModelBone::new));
    }

    public record ModelCube(Vec3 origin, Vec3 size,Vec3 pivot,Vec3 rotation, Vec2 uv){
        public static final Codec<ModelCube> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Vec3.CODEC.fieldOf("origin").forGetter(cube -> cube.origin),
                Vec3.CODEC.fieldOf("size").forGetter(cube -> cube.size),
                Vec3.CODEC.optionalFieldOf("pivot",Vec3.ZERO).forGetter(cube -> cube.pivot),
                Vec3.CODEC.optionalFieldOf("rotation",Vec3.ZERO).forGetter(cube -> cube.rotation),
                Codec.DOUBLE.listOf().comapFlatMap(doubles -> {
                    return Util.fixedSize(doubles,2).map(listx -> {
                        return new Vec2(listx.get(0).floatValue(),listx.get(1).floatValue());
                    });
                },vec2 -> List.of((double)vec2.x,(double)vec2.y)).fieldOf("uv").forGetter(modelCube -> modelCube.uv)
        ).apply(instance,ModelCube::new));
    }

}
