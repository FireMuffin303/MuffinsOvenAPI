package net.firemuffin303.ovenAPI.api.attack;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;

public interface PlayerCustomAttack {

    void attack(Entity entity, DamageSource damageSource, float baseDamage, float magicBoost, float totalDamage,
                float knockbackPower, float attackStrengthScale,boolean fullStrengthAttack,boolean isCriticalAttack,boolean isSweepAttack);
}
