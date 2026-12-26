package net.firemuffin303.ovenAPI;


import net.firemuffin303.ovenAPI.api.registration.OvenRegistration;
import net.firemuffin303.ovenAPI.api.registration.ResourceRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(Constants.MOD_ID)
public class OvenAPINeoforgeMod {

    public OvenAPINeoforgeMod(IEventBus eventBus) {
        CommonClass.init();

        eventBus.addListener(this::registerObject);
        eventBus.addListener(this::registerCustomRegistryObject);
    }

    public void registerObject(RegisterEvent event){
        OvenRegistration.RESOURCE_REGISTRIES.forEach(registry -> registerResources(registry,event));
    }

    public void registerCustomRegistryObject(NewRegistryEvent newRegistryEvent){
        OvenRegistration.REGISTRY_LIST.forEach(newRegistryEvent::register);
    }

    private static  <T> void registerResources(ResourceRegistry<T> registry, RegisterEvent event) {
        registry.getValues().forEach(((holder, t) -> {
            event.register(registry.getResource(), holder.getResourceLocation(),t);
            holder.createHolder(false);
        }));
    }
}