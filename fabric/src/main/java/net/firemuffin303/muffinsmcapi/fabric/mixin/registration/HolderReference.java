package net.firemuffin303.muffinsmcapi.fabric.mixin.registration;

import net.firemuffin303.muffinsmcapi.impl.registration.RegistryHolder;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Holder.Reference.class)
public abstract class HolderReference<T> {

    @Shadow @Nullable private ResourceKey<T> key;

    @Shadow public abstract ResourceKey<T> key();

    @Unique
    @Override
    public int hashCode() {
        return this.key.hashCode();
    }

    @Unique
    @Override
    public boolean equals(Object obj) {
        if(super.equals(obj)){
            return true;
        }

        if(obj instanceof RegistryHolder<?> registryHolder){
            return registryHolder.unwrapKey().orElse(null) == this.key();
        }

        return super.equals(obj);
    }
}
