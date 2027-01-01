package net.firemuffin303.ovenAPI.impl.shoulder;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntitySpawnRequest;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BaseSpawner;
import net.minecraft.world.level.Level;

public class MobOnShoulderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private EntityRenderDispatcher entityRenderDispatcher;
    private ClientLevel level;
    private EntityModel<?> leftModel;
    private EntityModel<?> rightModel;

    public MobOnShoulderLayer(RenderLayerParent<AvatarRenderState, PlayerModel> renderer) {
        super(renderer);
        this.entityRenderDispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        this.level = Minecraft.getInstance().level;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, AvatarRenderState avatarRenderState, float v, float v1) {
        CompoundTag leftShoulderTag = EntityOnShoulderManager.LEFT_SHOULDER_STATE.getDataOrDefault(avatarRenderState,new CompoundTag());
        CompoundTag RightShoulderTag = EntityOnShoulderManager.RIGHT_SHOULDER_STATE.getDataOrDefault(avatarRenderState,new CompoundTag());
        if(!leftShoulderTag.isEmpty()){
            if (leftShoulderTag.getString("id").isPresent()) {
                //TODO : maybe find a way to get entity render state somehow.

                /*
                Entity entity = EntityType.loadEntityRecursive(
                        leftShoulderTag, level, new EntitySpawnRequest(EntitySpawnReason.TRIAL_SPAWNER, true), BaseSpawner.SET_DISPLAY_ENTITY_ID
                );

                 */


                //this.entityRenderDispatcher.getRenderer(entity).submit();
            }

        }


    }
}
