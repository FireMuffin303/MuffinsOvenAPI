package net.firemuffin303.testingGround.registry;

import net.firemuffin303.ovenAPI.api.registration.BlockRegistry;
import net.firemuffin303.ovenAPI.impl.registry.RegistryHolder;
import net.firemuffin303.testingGround.TestingGroundMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static final BlockRegistry BLOCKS = BlockRegistry.create(TestingGroundMod.MODID);
    public static final RegistryHolder<Block> A_BLOCK = BLOCKS.register("a_block",Block::new,BlockBehaviour.Properties.of());

}
