package net.firemuffin303.ovenAPI.api.registration;

import net.firemuffin303.ovenAPI.platform.Services;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.ApiStatus;

import java.util.ArrayList;
import java.util.List;

public class OvenRegistration {
    public static final List<ResourceRegistry<?>> RESOURCE_REGISTRIES = new ArrayList<>();
    public static final List<Registry<?>> REGISTRY_LIST = new ArrayList<>();

    public static <T> Registry<T> createRegistry(ResourceKey<Registry<T>> resourceKey){
        Registry<T> registry = buildRegistry(resourceKey);
        REGISTRY_LIST.add(registry);
        return registry;
    }

    public static <T> Registry<T> buildRegistry(ResourceKey<Registry<T>> resourceKey){
        return Services.REGISTRATION.buildRegistry(resourceKey);
    }

    public static <T> void registerRegistry(ResourceRegistry<T> registry){
        Services.REGISTRATION.registerRegistry(registry);
    }


    @ApiStatus.Internal
    public static void addRegistry(ResourceRegistry<?> registry){
        RESOURCE_REGISTRIES.add(registry);
    }
}
