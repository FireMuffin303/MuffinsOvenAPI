package net.firemuffin303.ovenAPI.impl.shoulder;

import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.NotNull;

public record ClientShoulderData(CompoundTag leftShoulder,CompoundTag rightShoulder) {

    public ClientShoulderData(){
        this(new CompoundTag(),new CompoundTag());
    }

    @Override
    public @NotNull String toString() {
        return String.format("Left : %s, Right : %s",leftShoulder,rightShoulder) ;
    }

    public Mutable toMutable(){
        return new Mutable(this.leftShoulder,this.rightShoulder);
    }

    public class Mutable{
        private CompoundTag leftShoulder;
        private CompoundTag rightShoulder;

        private Mutable(CompoundTag leftShoulder,CompoundTag rightShoulder){
            this.leftShoulder = leftShoulder;
            this.rightShoulder = rightShoulder;
        }

        public void setLeftShoulder(CompoundTag leftShoulder) {
            this.leftShoulder = leftShoulder;
        }

        public void setRightShoulder(CompoundTag rightShoulder) {
            this.rightShoulder = rightShoulder;
        }

        public ClientShoulderData toImmutable(){
            return new ClientShoulderData(this.leftShoulder,this.rightShoulder);
        }
    }
}
