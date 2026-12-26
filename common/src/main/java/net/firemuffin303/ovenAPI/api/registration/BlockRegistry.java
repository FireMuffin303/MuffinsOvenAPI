package net.firemuffin303.ovenAPI.api.registration;

import net.firemuffin303.ovenAPI.impl.registry.RegistryHolder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class BlockRegistry extends ResourceRegistry<Block> {

    protected BlockRegistry(String modId) {
        super(Registries.BLOCK, modId);
    }

    public static BlockRegistry create(String modId){
        return new BlockRegistry(modId);
    }

    public RegistryHolder<Block> register(String id, Function<BlockBehaviour.Properties,Block> blockFunction, BlockBehaviour.Properties properties){
        ResourceKey<Block> resourceKey = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(this.modId,id));
        return register(id,() -> blockFunction.apply(properties.setId(resourceKey)));
    }
}
