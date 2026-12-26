package net.firemuffin303.ovenAPI.platform;

import net.firemuffin303.ovenAPI.OvenAPIFabricMod;
import net.firemuffin303.ovenAPI.api.registration.ResourceRegistry;
import net.firemuffin303.ovenAPI.platform.services.IRegistrationHelper;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public class FabricRegistrationHelper implements IRegistrationHelper {

    @Override
    public <T> void registerRegistry(ResourceRegistry<T> registry) {
        registry.getValues().forEach((holder, supplier) -> {
            Registry.register(OvenAPIFabricMod.getCustomRegistryHelper().get(registry.getResource()),holder.getResourceLocation(),supplier.get());
            holder.createHolder(false);
        });
    }

    @Override
    public <T> Registry<T> buildRegistry(ResourceKey<Registry<T>> resourceKey) {
        //Registry<T> registry = FabricRegistryBuilder.createSimple(resourceKey).attribute(RegistryAttribute.SYNCED).buildAndRegister();
        //OvenAPIFabricMod.getCustomRegistryHelper().register(resourceKey,registry);
        //return registry;
        return null;
    }

}
