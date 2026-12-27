package net.firemuffin303.ovenAPI.mixin.attack;

import com.llamalad7.mixinextras.sugar.Local;
import net.firemuffin303.ovenAPI.api.attack.PlayerCustomAttack;
import net.firemuffin303.ovenAPI.api.attack.PlayerCustomAttackRegistry;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin {

    /*
    @Inject(method = "attack",at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;causeExtraKnockback(Lnet/minecraft/world/entity/Entity;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/damagesource/DamageSource;FZ)V"))
    public void muffins$CustomAttack(Entity entity, CallbackInfo ci,
                                     @Local(name = "damageSource")DamageSource damageSource,
                                     @Local(name = "baseDamage")float baseDamage,
                                     @Local(name = "magicBoost")float magicBoost,
                                     @Local(name = "totalDamage")float totalDamage,
                                     @Local(name = "attackStrengthScale") float attackStrengthScale,
                                     @Local(name = "fullStrengthAttack") boolean fullStrengthAttack,
                                     @Local(name = "criticalAttack") boolean isCriticalAttack,
                                     @Local(name = "sweepAttack") boolean isSweepAttack
                                     ){
            Player player = (Player) (Object) this;
            float knockbackPower = player.getKnockback(entity,damageSource);

            for(PlayerCustomAttack playerCustomAttack : PlayerCustomAttackRegistry.getAttacks()){
                playerCustomAttack.attack(entity,damageSource,baseDamage,magicBoost,totalDamage,knockbackPower,
                        attackStrengthScale,fullStrengthAttack,isCriticalAttack,isSweepAttack);
            }
    }

     */
}
