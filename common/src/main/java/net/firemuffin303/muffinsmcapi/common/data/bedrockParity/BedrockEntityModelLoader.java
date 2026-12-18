package net.firemuffin303.muffinsmcapi.common.data.bedrockParity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import net.firemuffin303.muffinsmcapi.api.entityRenderer.OvenModelHolder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

import java.util.HashMap;
import java.util.Map;

public class BedrockEntityModelLoader extends SimpleJsonResourceReloadListener {
    private static final Logger LOGGER = LogUtils.getLogger();
    private final Map<ResourceLocation,OvenModelHolder> models = new HashMap<>();
    private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().disableHtmlEscaping().create();
    public BedrockEntityModelLoader() {
        super(GSON, "muffins_ovenapi/models/entity");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> jsons, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        this.models.clear();

        for(Map.Entry<ResourceLocation,JsonElement> entry : jsons.entrySet()){
            try {
                OvenModelHolder ovenModelHolder = OvenModelHolder.CODEC.parse(JsonOps.INSTANCE,entry.getValue()).getOrThrow(JsonParseException::new);
                if(this.models.containsKey(entry.getKey())){
                   LOGGER.warn("{} already has model!",entry.getKey());
                   continue;
                }

                this.models.put(entry.getKey(),ovenModelHolder);
            }catch (Exception e){
                LOGGER.error("Failed to load model : {} , {}",entry.getKey(),e.getMessage());
            }
        }

        LOGGER.info("Loaded {} entity models",this.models.size());
    }
}
