package net.firemuffin303.ovenAPI.api.registration;

import net.firemuffin303.ovenAPI.impl.registry.RegistryHolder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ItemRegistry extends ResourceRegistry<Item> {
    protected ItemRegistry(String modId) {
        super(Registries.ITEM, modId);
    }

    public static ItemRegistry create(String modId){
        return new ItemRegistry(modId);
    }

    public RegistryHolder<Item> register(String id, Function<Item.Properties,Item> itemFunction, Item.Properties properties){
        ResourceKey<Item> resourceKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(this.modId,id));
        return register(id,() -> itemFunction.apply(properties.setId(resourceKey)));
    }
}
