package net.firemuffin303.ovenAPI;


import net.firemuffin303.ovenAPI.api.registration.OvenRegistration;
import net.firemuffin303.ovenAPI.api.registration.ResourceRegistry;
import net.firemuffin303.ovenAPI.network.CommonPacketRegistryHelper;
import net.firemuffin303.ovenAPI.platform.NeoForgeAttachmentHelper;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.MainThreadPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Map;

@Mod(Constants.MOD_ID)
public class OvenAPINeoforgeMod {

    public OvenAPINeoforgeMod(IEventBus eventBus) {
        MuffinsOvenAPICommon.init();

        eventBus.addListener(this::registerObject);
        eventBus.addListener(this::registerCustomRegistryObject);
        eventBus.addListener(this::registerPacket);
    }

    public void registerObject(RegisterEvent event){
        OvenRegistration.RESOURCE_REGISTRIES.forEach(registry -> registerResources(registry,event));

        for(Map.Entry<Identifier,AttachmentType<?>> attachmentTypeEntry : NeoForgeAttachmentHelper.ATTACHMENT_TYPE_MAP.entrySet()){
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

        CommonPacketRegistryHelper.initialClientToServerPacket(new CommonPacketRegistryHelper.ClientToServerPacketInfo() {
            @Override
            public void register(CustomPacketPayload.Type type, StreamCodec streamCodec, CommonPacketRegistryHelper.ClientToServerPacketHandler clientToServerPacketHandler) {

                registrar.playToServer(type,streamCodec, new MainThreadPayloadHandler<>((payload, context) -> {
                    MinecraftServer minecraftServer = context.player().level().getServer();
                    if (minecraftServer != null && context.player() instanceof ServerPlayer serverPlayer) {
                        clientToServerPacketHandler.handle(payload, minecraftServer, serverPlayer);
                    }
                }));
            }
        });

    }
}