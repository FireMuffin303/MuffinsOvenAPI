package net.firemuffin303.ovenAPI;


import com.google.common.reflect.TypeToken;
import com.mojang.brigadier.CommandDispatcher;
import net.firemuffin303.ovenAPI.api.command.CommandHandler;
import net.firemuffin303.ovenAPI.api.command.CommandRegistry;
import net.firemuffin303.ovenAPI.api.registration.OvenRegistration;
import net.firemuffin303.ovenAPI.api.registration.ResourceRegistry;
import net.firemuffin303.ovenAPI.impl.camera.CameraAPI;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.RenderStateManager;
import net.firemuffin303.ovenAPI.impl.render.modelRenderState.RenderStateWrapper;
import net.firemuffin303.ovenAPI.impl.shoulder.MobOnShoulderLayer;
import net.firemuffin303.ovenAPI.network.CommonPacketHelper;
import net.firemuffin303.ovenAPI.platform.NeoForgeDataHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.renderstate.AvatarRenderStateModifier;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.MainThreadPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Map;
import java.util.function.Function;

@Mod(Constants.MOD_ID)
public class OvenAPINeoforgeMod {

    public OvenAPINeoforgeMod(IEventBus eventBus) {
        MuffinsOvenAPICommon.init();

        eventBus.addListener(this::registerObject);
        eventBus.addListener(this::registerCustomRegistryObject);
        eventBus.addListener(this::registerPacket);
        eventBus.addListener(this::registerRenderState);
        eventBus.addListener(this::registerModelLayer);
        NeoForge.EVENT_BUS.addListener(this::localPlayerTick);
        NeoForge.EVENT_BUS.addListener(this::registerCommand);
    }

    public void registerObject(RegisterEvent event){
        OvenRegistration.RESOURCE_REGISTRIES.forEach(registry -> registerResources(registry,event));

        for(Map.Entry<Identifier,AttachmentType<?>> attachmentTypeEntry : NeoForgeDataHelper.ATTACHMENT_TYPE_MAP.entrySet()){
            event.register(NeoForgeRegistries.Keys.ATTACHMENT_TYPES,helper -> helper.register(attachmentTypeEntry.getKey(),attachmentTypeEntry.getValue()));
        }
    }

    public void registerCustomRegistryObject(NewRegistryEvent newRegistryEvent){
        OvenRegistration.REGISTRY_LIST.forEach(newRegistryEvent::register);
    }

    private static  <T> void registerResources(ResourceRegistry<T> registry, RegisterEvent event) {
        registry.getValues().forEach(((holder, t) -> {
            event.register(registry.getResource(), holder.getResourceLocation(),t);
            holder.createHolder(false);
        }));
    }

    private void registerPacket(RegisterPayloadHandlersEvent event){
        PayloadRegistrar registrar = event.registrar("1");

        CommonPacketHelper.initialClientToServerPacket(new CommonPacketHelper.ClientToServerPacketInfo() {
            @Override
            public void register(CustomPacketPayload.Type type, StreamCodec streamCodec, CommonPacketHelper.ClientToServerPacketHandler clientToServerPacketHandler) {

                registrar.playToServer(type,streamCodec, new MainThreadPayloadHandler<>((payload, context) -> {
                    MinecraftServer minecraftServer = context.player().level().getServer();
                    if (minecraftServer != null && context.player() instanceof ServerPlayer serverPlayer) {
                        clientToServerPacketHandler.handle(payload, minecraftServer, serverPlayer);
                    }
                }));
            }
        });

        CommonPacketHelper.initialServerToClientPacket(new CommonPacketHelper.ServerToClientPacketInfo() {
            @Override
            public void register(CustomPacketPayload.Type type, StreamCodec streamCodec, CommonPacketHelper.ServerToClientPacketHandler serverToClientPacketHandler) {
                registrar.playToClient(type,streamCodec,new MainThreadPayloadHandler<CustomPacketPayload>((payload, context) -> {
                    Player player = context.player();
                    Minecraft minecraft = Minecraft.getInstance();
                    if(minecraft != null && player instanceof LocalPlayer localPlayer){
                        serverToClientPacketHandler.handle(payload, Minecraft.getInstance(),localPlayer);
                    }
                }));
            }
        });

    }

    private void registerCommand(RegisterCommandsEvent event){
        CommandDispatcher<CommandSourceStack> commandSourceStack = event.getDispatcher();
        CommandBuildContext commandBuildContext = event.getBuildContext();
        Commands.CommandSelection commandSelection = event.getCommandSelection();

        for(CommandHandler commandHandler : CommandRegistry.getCommandHandlers()){
            commandHandler.handle(commandSourceStack,commandBuildContext,commandSelection);
        }

    }

    private void localPlayerTick(PlayerTickEvent.Post event){
        Player player = event.getEntity();
        if(player.level().isClientSide()){
            CameraAPI.tick((LocalPlayer) player);
        }
    }

    private void registerRenderState(RegisterRenderStateModifiersEvent event){
        RenderStateManager.initial(new RenderStateManager.RenderStateRegister() {
            @Override
            public <T> void register(Identifier identifier, Class<? extends EntityRenderer<? extends Entity, ? extends EntityRenderState>> e, Function<Entity, T> data) {
                event.registerEntityModifier(TypeToken.of(e), (entity, entityRenderState) -> {
                    entityRenderState.setRenderData(createContextKey(identifier), data.apply(entity));
                });
            }
        }, new RenderStateManager.AvatarRenderStateRegister() {
            @Override
            public <T> void register(Identifier identifier, Function<Entity, T> data) {
                event.registerAvatarEntityModifier(new AvatarRenderStateModifier() {
                    @Override
                    public <T extends Avatar & ClientAvatarEntity> void accept(T avatar, AvatarRenderState renderState) {
                        renderState.setRenderData(createContextKey(identifier),data.apply(avatar));
                    }
                });
            }
        });
    }

    private <T> ContextKey<T> createContextKey(Identifier identifier){
        ContextKey<T> contextKey = new ContextKey<>(identifier);
        NeoForgeDataHelper.RENDER_STATE_DATA_KEY.put(identifier,contextKey);
        return contextKey;
    }

    private void registerModelLayer(EntityRenderersEvent.AddLayers layerEvent){
        for(PlayerModelType modelType : PlayerModelType.values()){
            AvatarRenderer<AbstractClientPlayer> avatarRenderer = layerEvent.getPlayerRenderer(modelType);
            if(avatarRenderer != null){
                avatarRenderer.addLayer(new MobOnShoulderLayer(avatarRenderer));
            }
        }
    }
}