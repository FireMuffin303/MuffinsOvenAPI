package net.firemuffin303.ovenAPI.mixin.dripstone;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.firemuffin303.ovenAPI.api.dripstone.DripstoneStateFluid;
import net.firemuffin303.ovenAPI.api.dripstone.DripstoneTransferBehavior;
import net.firemuffin303.ovenAPI.api.dripstone.DripstoneBehaviorRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.block.SpeleothemBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Debug(export = true)
@Mixin(PointedDripstoneBlock.class)
public abstract class PointedDripstoneBlockMixin {

    @Shadow
    private static Optional<BlockPos> findRootBlock(Level level, BlockPos pos, BlockState dripStoneState, int maxSearchLength) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Shadow
    private static Optional<PointedDripstoneBlock.FluidInfo> getFluidAboveStalactite(Level level, BlockPos stalactitePos, BlockState stalactiteState) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Inject(method = "maybeTransferFluid",at = @At(value = "INVOKE", target = "Ljava/util/Optional;isEmpty()Z",ordinal = 0), cancellable = true)
    private static void muffins$fasfags(BlockState state, ServerLevel level, BlockPos pos, float randomValue, CallbackInfo ci,
                                        @Local(name = "fluidInfoOpt") Optional<PointedDripstoneBlock.FluidInfo> fluidInfo){
        boolean bl = false;
        Optional<BlockPos> optionalBlockPos = findRootBlock(level,pos,state,11);
        if(optionalBlockPos.isPresent()){
            BlockPos blockPos = optionalBlockPos.get().above();
            BlockState sourceState = level.getBlockState(blockPos);
            BlockPos stalactiteTipPos = SpeleothemBlock.findTip(state, level, pos, 11, false);

            for(DripstoneTransferBehavior dripstoneTransferBehavior : DripstoneBehaviorRegistry.getDripstoneTransferBehaviorList()){
                if(dripstoneTransferBehavior.transfer(level,blockPos,sourceState,fluidInfo.isEmpty() ? Fluids.EMPTY : fluidInfo.get().fluid(),stalactiteTipPos,randomValue)){
                    bl = true;
                    break;
                }
            }
        }

        if(bl){
            ci.cancel();
        }
    }

    @ModifyReturnValue(method = "lambda$getFluidAboveStalactite$0",at = @At("RETURN"))
    private static PointedDripstoneBlock.FluidInfo muffins$setFluidInfo(PointedDripstoneBlock.FluidInfo original,@Local(argsOnly = true) Level level){
        for(DripstoneStateFluid dripstoneTransferBehavior : DripstoneBehaviorRegistry.getDripstoneStateFluids().keySet()){
            if(dripstoneTransferBehavior.getDripstoneStateFluid(level,original.pos(),original.sourceState())){
                return new PointedDripstoneBlock.FluidInfo(original.pos(),DripstoneBehaviorRegistry.getDripstoneStateFluids().get(dripstoneTransferBehavior),true,original.sourceState());
            }
        }
        return original;
    }
}
