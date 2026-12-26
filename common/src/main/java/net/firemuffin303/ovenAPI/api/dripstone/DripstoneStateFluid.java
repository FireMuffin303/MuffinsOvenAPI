package net.firemuffin303.ovenAPI.api.dripstone;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public interface DripstoneStateFluid {

    boolean getDripstoneStateFluid(Level level, BlockPos sourcePos, BlockState sourceState);
}
