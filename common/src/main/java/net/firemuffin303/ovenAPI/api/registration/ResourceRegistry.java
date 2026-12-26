package net.firemuffin303.ovenAPI.api.registration;

import net.firemuffin303.ovenAPI.impl.registry.RegistryHolder;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ResourceRegistry<T> {
    private final ResourceKey<Registry<T>> resource;
    protected final String modId;
    private final Map<RegistryHolder<T>, Supplier<T>> values = new LinkedHashMap<>();

    protected ResourceRegistry(ResourceKey<Registry<T>> resourceKey,String modId){
        this.resource = resourceKey;
        this.modId = modId;
    }

    public static <T> ResourceRegistry<T> create(ResourceKey<Registry<T>> resourceKey, String modId){
        return new ResourceRegistry<>(resourceKey,modId);
    }


    public RegistryHolder<T> register(String id,Supplier<T> object){
        return this.register(Identifier.fromNamespaceAndPath(this.modId,id),object);
    }

    private RegistryHolder<T> register(Identifier resourceLocation, Supplier<T> object){
        return registerHolder(resourceLocation,object);
    }

    public RegistryHolder<T> registerHolder(String id,Supplier<T> object ){
        return registerHolder(Identifier.fromNamespaceAndPath(this.modId,id),object);
    }

    private RegistryHolder<T> registerHolder(Identifier resourceLocation, Supplier<T> supplier){
        RegistryHolder<T> registryHolder = new RegistryHolder<>(this.resource,resourceLocation);
        this.values.putIfAbsent(registryHolder,supplier);
        return registryHolder;
    }


    public ResourceKey<Registry<T>> getResource() {
        return resource;
    }

    public Map<RegistryHolder<T>,Supplier<T>> getValues() {
        return values;
    }

    public void init() {
        OvenRegistration.registerRegistry(this);
    }
}
