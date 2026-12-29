package net.firemuffin303.ovenAPI.impl.camera;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.firemuffin303.ovenAPI.MuffinsOvenAPICommon;
import net.firemuffin303.ovenAPI.api.OvenMath;
import net.firemuffin303.ovenAPI.api.command.CommandHandler;
import net.firemuffin303.ovenAPI.api.command.CommandRegistry;
import net.firemuffin303.ovenAPI.impl.attachment.DataAttachment;
import net.firemuffin303.ovenAPI.network.CommonPacketHelper;
import net.firemuffin303.ovenAPI.network.camera.CameraShakePacket;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.FloatArgument;
import net.minecraft.commands.arguments.coordinates.Vec3Argument;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec2;

public class CameraAPI {

    //TODO: Axis specific shake
    public static final Identifier CAMERA_SHAKE = DataAttachment.create(MuffinsOvenAPICommon.createID("camera"),new DataAttachment.Builder<>(new OvenCamera()));

    public static void init(){
        CommonPacketHelper.registerServerToClientPacket(CameraShakePacket.TYPE,CameraShakePacket.STREAM_CODEC,
                (packet, minecraft, player) -> {
                    float intensity = packet.intensity() / 10f;
                    float startTick = player.tickCount;
                    float end = player.tickCount + packet.time() * 20;

                    DataAttachment.setData(player,CAMERA_SHAKE, new OvenCamera(intensity,intensity,startTick,end));

                });


        CommandRegistry.register(new CommandHandler() {
            @Override
            public void handle(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext buildContext, Commands.CommandSelection selection) {
                dispatcher.register(
                        Commands.literal("ovenAPI:cameraShake")
                                .then(Commands.argument("player", EntityArgument.players())
                                        .then(Commands.argument("intensity", FloatArgument.floatArg())
                                                .then(Commands.argument("time",FloatArgument.floatArg())
                                                        .executes(context -> {
                                                            ServerPlayer serverPlayer = EntityArgument.getPlayer(context,"player");
                                                            float intensity = FloatArgument.getFloat(context,"intensity");
                                                            float time = FloatArgument.getFloat(context,"time");

                                                            CommonPacketHelper.sendServerToClient(serverPlayer,new CameraShakePacket(intensity,time));
                                                            return Command.SINGLE_SUCCESS;
                                                        })

                                                )
                                        )
                                )
                );

                dispatcher.register(Commands.literal("ovenAPI:cameraShakeImpact")
                        .then(Commands.argument("position", Vec3Argument.vec3())

                        )
                );
            }
        });
    }

    public static void tick(LocalPlayer player){
        OvenCamera ovenCamera = (OvenCamera) DataAttachment.getData(player,CAMERA_SHAKE).getOrDefault(new OvenCamera());
        if(ovenCamera.tickTimer() > 0 && ovenCamera.endTick() > ovenCamera.tickTimer() && player.tickCount < ovenCamera.endTick()){
            float intensity = OvenMath.remap(ovenCamera.tickTimer(), ovenCamera.endTick(), ovenCamera.startIntensity(),0f,player.tickCount);
            DataAttachment.setData(player,CAMERA_SHAKE,new OvenCamera(intensity, ovenCamera.startIntensity(), ovenCamera.tickTimer(), ovenCamera.endTick()));
        }
    }

    public static Vec2 handleShake(float xRot, float yaw, LocalPlayer player) {
        OvenCamera ovenCamera = (OvenCamera) DataAttachment.getData(player,CAMERA_SHAKE).getOrDefault(new OvenCamera());

        if(ovenCamera.tickTimer() > 0 && ovenCamera.endTick() > ovenCamera.tickTimer() && player.tickCount < ovenCamera.endTick()){
            float yRad = yaw * (Mth.PI/180);
            float xRad = xRot * (Mth.PI/180);

            RandomSource randomSource = player.getRandom();

            float rad = (float) Mth.atan2(ovenCamera.intensity(),1);
            float wave = Mth.sin(ovenCamera.endTick() - player.tickCount);

            float randomnessYRot = randomSource.nextBoolean() ? randomSource.nextFloat() : -randomSource.nextFloat();
            float randomnessXRot = randomSource.nextBoolean() ? randomSource.nextFloat() : -randomSource.nextFloat();

            float yDegree = (yRad + ( rad * wave ) * randomnessYRot ) * (180/Mth.PI);
            float xDegree = (xRad + ( rad * wave ) * randomnessXRot ) * (180/Mth.PI);
            return new Vec2(xDegree,yDegree);
        }
        return new Vec2(0,0);
    }
}
