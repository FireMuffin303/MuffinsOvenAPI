package net.firemuffin303.testingGround.registry;

import net.firemuffin303.ovenAPI.impl.attachment.DataAttachment;
import net.firemuffin303.testingGround.TestingGroundMod;
import net.firemuffin303.testingGround.chargeTimer.ChargeTimerAttachment;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.FogType;
import org.jspecify.annotations.Nullable;

public class ChargeFogEnvironment extends FogEnvironment {
    @Override
    public void setupFog(FogData fogData, Camera camera, ClientLevel clientLevel, float v, DeltaTracker deltaTracker) {
        float distance = 50f;
        float patialTick = deltaTracker.getGameTimeDeltaPartialTick(false);
        fogData.environmentalStart = distance;
        fogData.environmentalEnd = distance*2;
        fogData.skyEnd = distance;
        fogData.cloudEnd = distance;
    }

    @Override
    public boolean isApplicable(@Nullable FogType fogType, Entity entity) {
        int chargeTime = TestingGroundMod.CHARGE_TIMER.getOrDefault(entity,new ChargeTimerAttachment()).timer();
        if(entity instanceof LivingEntity livingEntity){
            ItemStack itemStack = livingEntity.getMainHandItem();
            return chargeTime > 0;
        }

        return false;
    }
}
