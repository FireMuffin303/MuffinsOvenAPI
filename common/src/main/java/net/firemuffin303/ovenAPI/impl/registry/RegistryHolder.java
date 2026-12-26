package net.firemuffin303.ovenAPI.impl.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;

import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class RegistryHolder<T> extends Holder.Reference<T> implements Supplier<T> {
    private Holder.Reference<T> holderObject;
    protected final ResourceKey<T> key;

    public RegistryHolder(ResourceKey<? extends Registry<T>> registryKey, Identifier resourceLocation){
        super(Type.STAND_ALONE, (HolderOwner<T>) BuiltInRegistries.REGISTRY.getValue( (ResourceKey) registryKey ),ResourceKey.create(registryKey,resourceLocation),null);
        this.key = ResourceKey.create(registryKey,resourceLocation);
        createHolder(false);
    }

    @Override
    public T get() {
        return this.value();
    }

    @Override
    public T value() {
        createHolder(true);
        if (this.holderObject == null) {
            throw new NullPointerException("Trying to access unbound value: " + this.key);
        }

        return holderObject.value();
    }

    @Override
    public boolean isBound() {
        createHolder(false);
        return this.holderObject != null && this.holderObject.isBound();
    }

    @Override
    public boolean areComponentsBound() {
        return false;
    }

    @Override
    public boolean is(Identifier resourceLocation) {
        return resourceLocation.equals(this.key.identifier());
    }

    @Override
    public boolean is(ResourceKey<T> resourceKey) {
        return resourceKey == this.key;
    }

    @Override
    public boolean is(Predicate<ResourceKey<T>> predicate) {
        return predicate.test(this.key);
    }

    @Override
    public boolean is(TagKey<T> tagKey) {
        createHolder(false);
        return this.holderObject != null && this.holderObject.is(tagKey);
    }

    @Override
    public boolean is(Holder<T> holder) {
        createHolder(false);
        return this.holderObject != null && this.holderObject.is(holder);
    }

    @Override
    public Stream<TagKey<T>> tags() {
        createHolder(false);
        return this.holderObject != null ? this.holderObject.tags() : Stream.empty();
    }

    @Override
    public DataComponentMap components() {
        return null;
    }

    @Override
    public boolean canSerializeIn(HolderOwner<T> holderOwner) {
        createHolder(false);
        return this.holderObject != null && this.holderObject.canSerializeIn(holderOwner);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if(obj instanceof Holder<?> h){
            return h.kind() == Kind.REFERENCE && h.unwrapKey().orElse(null) == this.key;

        }

        return false;
    }

    @Override
    public int hashCode() {
        return this.key.hashCode();
    }

    @SuppressWarnings("unchecked")
    public void createHolder(boolean shouldThrow){
        if(this.holderObject != null) {
            return;
        }

        Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.getValue(this.key.registry());
        if(registry != null){
            this.holderObject = registry.get(this.key).orElse(null);
        }else if(shouldThrow){
            throw new IllegalStateException("Registry not present for " + this + ": " + this.key.registry());
        }
    }

    public Identifier getResourceLocation() {
        return this.key.identifier();
    }

    public ResourceKey<Registry<T>> getResourceKey(){
        return this.key.registryKey();
    }
}
