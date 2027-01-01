package net.firemuffin303.ovenAPI.impl.shoulder;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import net.firemuffin303.ovenAPI.MuffinsOvenAPICommon;
import net.firemuffin303.ovenAPI.api.command.CommandHandler;
import net.firemuffin303.ovenAPI.api.command.CommandRegistry;
import net.firemuffin303.ovenAPI.impl.attachment.AttachmentWrapper;
import net.firemuffin303.ovenAPI.impl.attachment.DataAttachment;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.RenderStateManager;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.RenderStateWrapper;
import net.firemuffin303.ovenAPI.mixin.shoulder.ServerPlayerAccessor;
import net.firemuffin303.ovenAPI.network.CommonPacketHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.TagValueOutput;
import org.jspecify.annotations.Nullable;

public class EntityOnShoulderManager {

    private static final AttachmentWrapper<ClientShoulderData> CLIENT_SHOULDER_DATA = DataAttachment.create(MuffinsOvenAPICommon.createID("client_shoulder_data"),
            new DataAttachment.Builder<>(new ClientShoulderData()));

    public static final RenderStateWrapper<CompoundTag> LEFT_SHOULDER_STATE = RenderStateManager.registerAvatar(
            MuffinsOvenAPICommon.createID("left_shoulder"),entity -> {
                return CLIENT_SHOULDER_DATA.getOrDefault(entity,new ClientShoulderData()).leftShoulder();
            });
    public static final RenderStateWrapper<CompoundTag> RIGHT_SHOULDER_STATE = RenderStateManager.registerAvatar(
            MuffinsOvenAPICommon.createID("right_shoulder"),entity -> {
                return CLIENT_SHOULDER_DATA.getOrDefault(entity,new ClientShoulderData()).rightShoulder();
            });

    public static void init(){
        CommandRegistry.register(new CommandHandler() {
            @Override
            public void handle(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext buildContext, Commands.CommandSelection selection) {
                dispatcher.register(
                        Commands.literal("ovenAPI:shoulder")
                                .then(Commands.literal("set")
                                        .then(Commands.argument("player", EntityArgument.player())
                                                .then(Commands.literal("left")
                                                        .then(Commands.argument("entity", EntityArgument.entity())
                                                                .executes(context -> {
                                                                    ServerPlayer player = EntityArgument.getPlayer(context,"player");
                                                                    return applyShoulder(player,false,context);
                                                                })
                                                        )
                                                )
                                                .then(Commands.literal("right")
                                                        .then(Commands.argument("entity", EntityArgument.entity())
                                                                .executes(context -> {
                                                                    ServerPlayer player = EntityArgument.getPlayer(context,"player");
                                                                    return applyShoulder(player,true,context);
                                                                })
                                                        )
                                                )
                                        )
                                )
                                .then(Commands.literal("unset")
                                        .then(Commands.argument("player",EntityArgument.player())
                                                .then(Commands.literal("left")
                                                        .executes(context -> {
                                                            return Command.SINGLE_SUCCESS;
                                                        })
                                                )
                                                .then(Commands.literal("right")
                                                        .executes(context -> {
                                                            return Command.SINGLE_SUCCESS;
                                                        })
                                                )
                                        )
                                )
                );
            }
        });

        CommonPacketHelper.registerServerToClientPacket(ShoulderDataPacket.TYPE, ShoulderDataPacket.CODEC, new CommonPacketHelper.ServerToClientPacketHandler<ShoulderDataPacket>() {
            @Override
            public void handle(ShoulderDataPacket packet, Minecraft minecraft, LocalPlayer player) {
                ClientShoulderData.Mutable clientShoulderData = CLIENT_SHOULDER_DATA.getOrDefault(player,new ClientShoulderData()).toMutable();
                if(packet.isRight()){
                    clientShoulderData.setRightShoulder(packet.entityTag());
                }else{
                    clientShoulderData.setLeftShoulder(packet.entityTag());
                }

                CLIENT_SHOULDER_DATA.setData(player,clientShoulderData.toImmutable());
            }
        });
    }

    private static int applyShoulder(ServerPlayer serverPlayer,boolean isRight,CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Entity entity = EntityArgument.getEntity(context,"entity");

        if(entity instanceof Player){
            return Command.SINGLE_SUCCESS;
        }

        ServerPlayerAccessor serverPlayerAccessor = (ServerPlayerAccessor) serverPlayer;
        try(ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(entity.problemPath(),LogUtils.getLogger())) {
            TagValueOutput output = TagValueOutput.createWithContext(reporter,entity.registryAccess());
            entity.saveWithoutId(output);
            output.putString("id",EntityOnShoulderManager.getEncodeId(entity));

            if ( setShoulder(serverPlayer,serverPlayerAccessor,output.buildResult(),isRight) ) {
                entity.discard();

                CompoundTag tag = serverPlayer.getShoulderEntityLeft();
                if(isRight){
                    tag = serverPlayer.getShoulderEntityRight();
                }

                CommonPacketHelper.sendServerToClient(serverPlayer,new ShoulderDataPacket(tag,isRight));
                return Command.SINGLE_SUCCESS;
            }
        }

        return Command.SINGLE_SUCCESS;
    }

    private static boolean setShoulder(ServerPlayer serverPlayer, ServerPlayerAccessor serverPlayerAccessor, CompoundTag tag, boolean isRight){
        if(!isRight){
            if(serverPlayer.getShoulderEntityLeft().isEmpty()){
                serverPlayer.setShoulderEntityLeft(tag);
                serverPlayerAccessor.setTimeEntitySatOnShoulder(serverPlayer.level().getGameTime());
                return true;
            }
            return false;
        }

        if(serverPlayer.getShoulderEntityRight().isEmpty()){
            serverPlayer.setShoulderEntityRight(tag);
            serverPlayerAccessor.setTimeEntitySatOnShoulder(serverPlayer.level().getGameTime());
            return true;
        }
        return false;
    }


    private static @Nullable String getEncodeId(Entity entity) {
        if (!entity.getType().canSerialize()) {
            return null;
        }

        ResourceKey<EntityType<?>> typeId = entity.typeHolder().unwrapKey().orElseThrow(() -> new IllegalStateException("Unregistered entity"));
        return typeId.identifier().toString();
    }
}
