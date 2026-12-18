package net.firemuffin303.muffinsmcapi.common.data.bedrockParity;

import com.google.gson.*;
import com.mojang.logging.LogUtils;
import net.firemuffin303.muffinsmcapi.api.entityRenderer.EntityAnimation;
import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.slf4j.Logger;

import java.util.*;

public class EntityAnimationLoader extends SimpleJsonResourceReloadListener {
    private static final Logger LOGGER = LogUtils.getLogger();
    private Map<ResourceLocation, AnimationDefinition> animationDefinitionMap = new HashMap<>();
    private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().disableHtmlEscaping().create();
    public EntityAnimationLoader() {
        super(GSON, "muffins_ovenapi/animations");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> object, ResourceManager manager, ProfilerFiller profiler) {
        Map<ResourceLocation, AnimationDefinition> loaded = new HashMap<>();

        for (Map.Entry<ResourceLocation, JsonElement> file : object.entrySet()) {
            JsonObject jsonObject = file.getValue().getAsJsonObject();
            ResourceLocation id = file.getKey();

            try {
                JsonObject animations = GsonHelper.getAsJsonObject(jsonObject, "animations");
                for (Map.Entry<String, JsonElement> e : animations.entrySet()) {
                    loaded.put(ResourceLocation.fromNamespaceAndPath(id.getNamespace(),e.getKey()), parseAnimation(GsonHelper.convertToJsonObject(e.getValue(), e.getKey())));
                }
            } catch (JsonParseException | IllegalStateException | NumberFormatException ex) {
                LOGGER.error("Failed to parse animation file {}", file.getKey(), ex);
            }
        }
        this.animationDefinitionMap = Map.copyOf(loaded);

        LOGGER.info("{}",animationDefinitionMap);
    }

    private static AnimationDefinition parseAnimation(JsonObject json) {
        Map<String, List<AnimationChannel>> bones = new HashMap<>();
        JsonObject jsonObject = GsonHelper.getAsJsonObject(json, "bones",new JsonObject());
        for (Map.Entry<String, JsonElement> e : jsonObject.entrySet()) {
            JsonObject bone = e.getValue().getAsJsonObject();
            List<AnimationChannel> animationChannels = new ArrayList<>();
            animationChannels.add(new AnimationChannel(
                    AnimationChannel.Targets.POSITION,
                    parseKeyframes(bone,"position").toArray(Keyframe[]::new)));
            bones.put(e.getKey(), animationChannels);
        }
        return new AnimationDefinition(
                GsonHelper.getAsFloat(json, "animation_length", 0f),
                GsonHelper.getAsBoolean(json, "loop", false),
                bones);
    }


    private static List<Keyframe> parseKeyframes(JsonObject bone, String name) {
        if (!bone.has(name)) return List.of();
        JsonElement channel = bone.get(name);

        if (channel.isJsonArray()) {
            Vector3f v = parseVec(channel);
            return List.of(new Keyframe(0f, v, AnimationChannel.Interpolations.LINEAR));
        }

        List<Keyframe> frames = new ArrayList<>();
        for (Map.Entry<String, JsonElement> e : channel.getAsJsonObject().entrySet()) {
            float time = Float.parseFloat(e.getKey());
            if (e.getValue().isJsonArray()) {
                Vector3f v = parseVec(e.getValue());
                frames.add(new Keyframe(time, v, AnimationChannel.Interpolations.LINEAR));
            } else {
                JsonObject o = e.getValue().getAsJsonObject();
                Vector3f post = o.has("post") ? parseVec(o.get("post")) : parseVec(o.get("pre"));
                Vector3f pre = o.has("pre") ? parseVec(o.get("pre")) : post;
                String lerpMode = GsonHelper.getAsString(o, "lerp_mode", "linear");

                frames.add(new Keyframe(time, post,lerpMode.equals("catmullrom") ? AnimationChannel.Interpolations.CATMULLROM : AnimationChannel.Interpolations.LINEAR));
            }
        }
        frames.sort(Comparator.comparingDouble(Keyframe::timestamp));
        return List.copyOf(frames);
    }

    private static Vector3f parseVec(JsonElement e) {
        JsonArray a = GsonHelper.convertToJsonArray(e, "vector");
        if (a.size() != 3) throw new JsonSyntaxException("Expected 3 components, got " + a.size());
        return new Vector3f(a.get(0).getAsFloat(), a.get(1).getAsFloat(), a.get(2).getAsFloat());
    }
}
