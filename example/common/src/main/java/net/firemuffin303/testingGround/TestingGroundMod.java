package net.firemuffin303.testingGround;

import net.firemuffin303.ovenAPI.api.dripstone.DripstoneBehaviorRegistry;
import net.firemuffin303.ovenAPI.api.dripstone.DripstoneStateFluid;
import net.firemuffin303.ovenAPI.api.dripstone.DripstoneTransferBehavior;
import net.firemuffin303.ovenAPI.api.modelRender.ModelRenderStateRegistry;
import net.firemuffin303.ovenAPI.api.travelState.TravelState;
import net.firemuffin303.ovenAPI.api.travelState.TravelStateRegistry;
import net.firemuffin303.testingGround.registry.ModBlocks;
import net.firemuffin303.testingGround.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;

import java.util.OptionalDouble;

public class TestingGroundMod {
    public static final String MODID = "muffins_tg";

    public static void init(){
        ModBlocks.BLOCKS.init();
        ModItems.ITEMS.init();


        ModelRenderStateRegistry.registerHumanoidRenderer(new NewItemRender());
        ModelRenderStateRegistry.registerFirstPersonRenderer(new NewItemRender());

        TravelStateRegistry.register(new TravelState() {
            @Override
            public boolean shouldTravel(LivingEntity livingEntity, Vec3 input) {
                return livingEntity.getItemInHand(InteractionHand.MAIN_HAND).is(ModItems.A_BLOCK.get());
            }

            @Override
            public void travel(LivingEntity livingEntity, Vec3 input) {
                livingEntity.move(MoverType.SELF,livingEntity.getDeltaMovement().add(new Vec3(0,0.1f,0)));
            }
        });

        DripstoneBehaviorRegistry.registerTransfer(new DripstoneTransferBehavior() {
            @Override
            public boolean transfer(Level level, BlockPos sourcePos, BlockState sourceState,Fluid fluid, BlockPos stalactiteTipPos, float randomValue) {
                OptionalDouble optionalDouble = Fluids.LAVA.dripstoneTransferProbability();
                if(sourceState.is(Blocks.CRYING_OBSIDIAN) && optionalDouble.isPresent() && randomValue < optionalDouble.getAsDouble() && fluid == Fluids.LAVA){
                    BlockPos blockPos = findBlockStateBelowStalactiteTip(level,blockState -> blockState.is(Blocks.OBSIDIAN),stalactiteTipPos);
                    if(blockPos != null){
                        BlockState newState = Blocks.CRYING_OBSIDIAN.defaultBlockState();

                        level.levelEvent(1504, stalactiteTipPos, 0);
                        level.setBlockAndUpdate(blockPos,newState);
                        level.gameEvent(GameEvent.BLOCK_CHANGE,blockPos, GameEvent.Context.of(newState));
                        return true;
                    }
                }

                return false;
            }
        });

        DripstoneBehaviorRegistry.registerStateFluid(new DripstoneStateFluid() {
            @Override
            public boolean getDripstoneStateFluid(Level level, BlockPos sourcePos, BlockState sourceState) {
                if(sourceState.is(Blocks.CRYING_OBSIDIAN) && level.environmentAttributes().getValue(EnvironmentAttributes.WATER_EVAPORATES,sourcePos)){
                    return true;
                }

                return false;
            }
        },Fluids.LAVA);
    }
}
