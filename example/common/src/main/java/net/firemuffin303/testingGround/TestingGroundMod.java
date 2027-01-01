package net.firemuffin303.testingGround;

import net.firemuffin303.ovenAPI.api.controls.scrolling.MouseScrollManager;
import net.firemuffin303.ovenAPI.api.dripstone.DripstoneBehaviorRegistry;
import net.firemuffin303.ovenAPI.api.dripstone.DripstoneStateFluid;
import net.firemuffin303.ovenAPI.api.dripstone.DripstoneTransferBehavior;
import net.firemuffin303.ovenAPI.api.goalModify.MobGoalModifyEvent;
import net.firemuffin303.ovenAPI.api.goalModify.MobGoalModifyRegistry;
import net.firemuffin303.ovenAPI.api.modelRender.ModelRenderStateRegistry;
import net.firemuffin303.ovenAPI.api.travelState.TravelState;
import net.firemuffin303.ovenAPI.api.travelState.TravelStateRegistry;
import net.firemuffin303.ovenAPI.impl.attachment.AttachmentWrapper;
import net.firemuffin303.ovenAPI.impl.attachment.DataAttachment;
import net.firemuffin303.ovenAPI.api.controls.attackUsingItem.AttackWhileUsingItem;
import net.firemuffin303.ovenAPI.impl.render.fog.FogEnvironmentRegistry;
import net.firemuffin303.ovenAPI.network.CommonPacketHelper;
import net.firemuffin303.ovenAPI.network.camera.CameraShakePacket;
import net.firemuffin303.testingGround.chargeTimer.ChargeTimerAttachment;
import net.firemuffin303.testingGround.registry.ChargeFogEnvironment;
import net.firemuffin303.testingGround.registry.ModBlocks;
import net.firemuffin303.testingGround.registry.ModItems;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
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

    public static final AttachmentWrapper<ChargeTimerAttachment> CHARGE_TIMER = DataAttachment.create(Identifier.fromNamespaceAndPath(MODID,"charge_timer"),
            new DataAttachment.Builder<>(new ChargeTimerAttachment())
                    .persistent(ChargeTimerAttachment.CODEC)
                    .sync(ChargeTimerAttachment.STREAM));

    public static void init(){
        ModBlocks.BLOCKS.init();
        ModItems.ITEMS.init();

        FogEnvironmentRegistry.registerFog(new ChargeFogEnvironment());

        AttackWhileUsingItem.register(new AttackWhileUsingItem.AttackWhileUsingItemEvent() {
            @Override
            public InteractionResult attackWhileUsingItem(Level level, Player player, InteractionHand hand, ItemStack usingItem, int remainingTicks, int tickUsingItem) {
                if(usingItem.is(Items.SHIELD) && tickUsingItem >= 20){

                    int value = CHARGE_TIMER.getOrDefault(player,new ChargeTimerAttachment()).timer();
                    CHARGE_TIMER.setData(player,new ChargeTimerAttachment(value + 20));

                    player.setDeltaMovement(player.getDeltaMovement().add(Vec3.Y_AXIS).scale(0.5f));
                    if(player instanceof ServerPlayer serverPlayer){
                        CommonPacketHelper.sendServerToClient(serverPlayer,new CameraShakePacket(0.8f,1f));
                        serverPlayer.connection.send(new ClientboundSetEntityMotionPacket(serverPlayer));
                    }
                    return InteractionResult.SUCCESS;
                }

                return InteractionResult.FAIL;
            }
        });

        MobGoalModifyRegistry.register(new MobGoalModifyEvent() {
            @Override
            public <T extends Mob> void modify(EntityType<T> entityType, GoalSelector goalSelector, GoalSelector targetSelector) {

            }
        });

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

        TravelStateRegistry.register(new TravelState() {
            @Override
            public boolean shouldTravel(LivingEntity livingEntity, Vec3 input) {
                return CHARGE_TIMER.getOrDefault(livingEntity,new ChargeTimerAttachment()).timer() > 0;
            }

            @Override
            public void travel(LivingEntity livingEntity, Vec3 input) {
                livingEntity.move(MoverType.SELF,livingEntity.getDeltaMovement().add(new Vec3(0,0.1f,0)));
                int value = CHARGE_TIMER.getOrDefault(livingEntity,new ChargeTimerAttachment()).timer();
                CHARGE_TIMER.setData(livingEntity,new ChargeTimerAttachment(value - 1));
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

        MouseScrollManager.register(new MouseScrollManager.MouseScrollEvent() {
            @Override
            public InteractionResult scroll(double wheel, float step, LocalPlayer player) {
                if(player.isUsingItem() && player.getUseItem().is(Items.SPYGLASS)){
                    return InteractionResult.SUCCESS;
                }

                return InteractionResult.PASS;
            }
        });

    }
}
