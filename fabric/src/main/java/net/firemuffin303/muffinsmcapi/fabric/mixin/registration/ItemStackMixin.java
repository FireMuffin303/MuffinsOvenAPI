package net.firemuffin303.muffinsmcapi.fabric.mixin.registration;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @Shadow public abstract boolean is(Item item);

    @ModifyReturnValue(method = "is(Lnet/minecraft/core/Holder;)Z",at = @At("RETURN"))
    public boolean muffins$isHolder(boolean original, @Local(argsOnly = true)Holder<Item> holder){
        return this.is(holder.value());
    }
}
