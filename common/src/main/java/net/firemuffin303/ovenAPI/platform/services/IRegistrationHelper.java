package net.firemuffin303.ovenAPI.platform.services;

import net.firemuffin303.ovenAPI.api.registration.ResourceRegistry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public interface IRegistrationHelper {

    <T> void registerRegistry(ResourceRegistry<T> registry);

    <T> Registry<T> buildRegistry(ResourceKey<Registry<T>> resourceKey);
}
