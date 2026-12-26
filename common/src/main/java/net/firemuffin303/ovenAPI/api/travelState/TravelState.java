package net.firemuffin303.ovenAPI.api.travelState;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public interface TravelState {

    boolean shouldTravel(LivingEntity livingEntity, Vec3 input);

    void travel(LivingEntity livingEntity, Vec3 input);
}
