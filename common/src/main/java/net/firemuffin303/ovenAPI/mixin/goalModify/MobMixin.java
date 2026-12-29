package net.firemuffin303.ovenAPI.mixin.goalModify;

import net.firemuffin303.ovenAPI.api.goalModify.MobGoalModifyEvent;
import net.firemuffin303.ovenAPI.api.goalModify.MobGoalModifyRegistry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mob.class)
public abstract class MobMixin {

    @Shadow
    @Final
    protected GoalSelector goalSelector;

    @Shadow
    @Final
    protected GoalSelector targetSelector;

    @Inject(method = "<init>",at = @At(value = "TAIL"))
    public void muffins$modifyGoal(EntityType<? extends Mob> type, Level level, CallbackInfo ci){
        Mob mob = (Mob) (Object) this;

        if(level instanceof ServerLevel){
            if(mob.getBrain().isBrainDead()){
                for(MobGoalModifyEvent mobGoalModifyEvent : MobGoalModifyRegistry.getEvents()){
                    mobGoalModifyEvent.modify(type,this.goalSelector,this.targetSelector);
                }
            }
        }
    }
}
