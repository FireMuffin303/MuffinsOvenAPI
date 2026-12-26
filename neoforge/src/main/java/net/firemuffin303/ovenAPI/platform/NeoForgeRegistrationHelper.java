package net.firemuffin303.ovenAPI.platform;

import net.firemuffin303.ovenAPI.api.registration.OvenRegistration;
import net.firemuffin303.ovenAPI.api.registration.ResourceRegistry;
import net.firemuffin303.ovenAPI.platform.services.IRegistrationHelper;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.RegistryBuilder;

public class NeoForgeRegistrationHelper implements IRegistrationHelper {
    @Override
    public <T> void registerRegistry(ResourceRegistry<T> registry) {
        OvenRegistration.addRegistry(registry);
    }

    @Override
    public <T> Registry<T> buildRegistry(ResourceKey<Registry<T>> resourceKey) {
        return new RegistryBuilder<>(resourceKey).maxId(2048).create();
    }
}
