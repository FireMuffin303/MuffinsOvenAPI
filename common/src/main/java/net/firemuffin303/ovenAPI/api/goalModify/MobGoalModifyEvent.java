package net.firemuffin303.ovenAPI.api.goalModify;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.GoalSelector;

public interface MobGoalModifyEvent {

    <T extends Mob> void modify(EntityType<T> entityType, GoalSelector goalSelector, GoalSelector targetSelector);
}
