package net.firemuffin303.ovenAPI.api.dripstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.block.SpeleothemBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public interface DripstoneTransferBehavior {

    default @Nullable BlockPos findBlockStateBelowStalactiteTip(Level level, Predicate<BlockState> blockStatePredicate, BlockPos stalactiteTipPos) {
        BiPredicate<BlockPos, BlockState> pathPredicate = (pos, state) -> PointedDripstoneBlock.canDripThrough(level, pos, state);
        return SpeleothemBlock.findBlockVertical(level, stalactiteTipPos, Direction.DOWN.getAxisDirection(), pathPredicate, blockStatePredicate, 11).orElse(null);
    }

    default int getDelay(BlockPos stalactiteTipPos,BlockPos blockPos){
        int fallDistance = stalactiteTipPos.getY() - blockPos.getY();
        return 50 + fallDistance;
    }

    boolean transfer(Level level, BlockPos sourcePos, BlockState sourceState, Fluid fluid, BlockPos stalactiteTipPos, float randomValue);
}
