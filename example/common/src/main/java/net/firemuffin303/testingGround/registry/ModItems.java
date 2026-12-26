package net.firemuffin303.testingGround.registry;

import net.firemuffin303.ovenAPI.api.registration.ItemRegistry;
import net.firemuffin303.ovenAPI.impl.registry.RegistryHolder;
import net.firemuffin303.testingGround.TestingGroundMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public class ModItems {
    public static final ItemRegistry ITEMS = ItemRegistry.create(TestingGroundMod.MODID);
    public static final RegistryHolder<Item> A_BLOCK = ITEMS.register("a_block", properties -> new BlockItem(ModBlocks.A_BLOCK.get(), properties),new Item.Properties());
}
