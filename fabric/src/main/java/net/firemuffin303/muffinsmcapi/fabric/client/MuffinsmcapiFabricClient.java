package net.firemuffin303.muffinsmcapi.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.firemuffin303.muffinsmcapi.MuffinsMcAPI;
import net.firemuffin303.muffinsmcapi.api.BoatRegistry;
import net.firemuffin303.muffinsmcapi.client.MuffinMcAPIClient;
import net.firemuffin303.muffinsmcapi.common.data.bedrockParity.BedrockEntityModelLoader;
import net.firemuffin303.muffinsmcapi.common.data.bedrockParity.EntityAnimationLoader;
import net.firemuffin303.muffinsmcapi.fabric.network.ModRecipePacket;
import net.firemuffin303.muffinsmcapi.network.CameraShakePacket;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.ChestRaftModel;
import net.minecraft.client.model.RaftModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public final class MuffinsmcapiFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        MuffinMcAPIClient.init();

        ClientPlayNetworking.registerGlobalReceiver(CameraShakePacket.TYPE,(cameraShakePacket, context) -> CameraShakePacket.handle(cameraShakePacket));

        BoatRegistry.OVEN_BOAT_REGISTRY.entrySet().forEach(resourceKeyOvenBoatVariantEntry -> {
            ResourceLocation id = resourceKeyOvenBoatVariantEntry.getKey().location();
            boolean isRaft = resourceKeyOvenBoatVariantEntry.getValue().raft();
            EntityModelLayerRegistry.registerModelLayer(new ModelLayerLocation(id.withPrefix("boat/"),"main"),isRaft ?  RaftModel::createBodyModel : BoatModel::createBodyModel);
            EntityModelLayerRegistry.registerModelLayer(new ModelLayerLocation(id.withPrefix("chest_boat/"),"main"),isRaft ?  ChestRaftModel::createBodyModel : ChestBoatModel::createBodyModel);
        });


        ClientPlayNetworking.registerGlobalReceiver(ModRecipePacket.TYPE,(payload, context) -> payload.handle());


        ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(new IdentifiableResourceReloadListener() {
            final BedrockEntityModelLoader dripstoneDataManager = new BedrockEntityModelLoader();

            @Override
            public ResourceLocation getFabricId() {
                return MuffinsMcAPI.modid("models");
            }

            @Override
            public CompletableFuture<Void> reload(PreparationBarrier preparationBarrier, ResourceManager resourceManager, ProfilerFiller profilerFiller, ProfilerFiller profilerFiller2, Executor executor, Executor executor2) {
                return this.dripstoneDataManager.reload(preparationBarrier, resourceManager, profilerFiller, profilerFiller2, executor, executor2);
            }
        });

        ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(new IdentifiableResourceReloadListener() {
            final EntityAnimationLoader dripstoneDataManager = new EntityAnimationLoader();

            @Override
            public ResourceLocation getFabricId() {
                return MuffinsMcAPI.modid("animations");
            }

            @Override
            public CompletableFuture<Void> reload(PreparationBarrier preparationBarrier, ResourceManager resourceManager, ProfilerFiller profilerFiller, ProfilerFiller profilerFiller2, Executor executor, Executor executor2) {
                return this.dripstoneDataManager.reload(preparationBarrier, resourceManager, profilerFiller, profilerFiller2, executor, executor2);
            }
        });
    }
}
