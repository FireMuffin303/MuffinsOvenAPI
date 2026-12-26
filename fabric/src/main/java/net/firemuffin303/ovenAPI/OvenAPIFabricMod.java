package net.firemuffin303.ovenAPI;

import net.fabricmc.api.ModInitializer;
import net.firemuffin303.ovenAPI.impl.CustomRegistryHelper;

public class OvenAPIFabricMod implements ModInitializer {
    private static final CustomRegistryHelper CUSTOM_REGISTRY_HELPER = new CustomRegistryHelper();


    @Override
    public void onInitialize() {
        // Use Fabric to bootstrap the Common mod.
        Constants.LOG.info("Hello Fabric world!");
        CommonClass.init();
    }

    public static CustomRegistryHelper getCustomRegistryHelper(){
        return CUSTOM_REGISTRY_HELPER;
    }
}
