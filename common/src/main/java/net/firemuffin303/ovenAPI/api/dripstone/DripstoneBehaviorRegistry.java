package net.firemuffin303.ovenAPI.api.dripstone;

import net.minecraft.world.level.material.Fluid;
import org.apache.logging.log4j.util.InternalApi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DripstoneBehaviorRegistry {
    private static final List<DripstoneTransferBehavior> DRIPSTONE_TRANSFER_BEHAVIOR_LIST = new ArrayList<>();
    private static final Map<DripstoneStateFluid,Fluid> DRIPSTONE_STATE_FLUIDS = new HashMap<>();

    public static void registerTransfer(DripstoneTransferBehavior dripstoneTransferBehavior){
        DRIPSTONE_TRANSFER_BEHAVIOR_LIST.add(dripstoneTransferBehavior);
    }

    public static void registerStateFluid(DripstoneStateFluid dripstoneStateFluid,Fluid fluid){
        DRIPSTONE_STATE_FLUIDS.put(dripstoneStateFluid, fluid);
    }

    @InternalApi
    public static Map<DripstoneStateFluid, Fluid> getDripstoneStateFluids() {
        return DRIPSTONE_STATE_FLUIDS;
    }

    @InternalApi
    public static List<DripstoneTransferBehavior> getDripstoneTransferBehaviorList() {
        return DRIPSTONE_TRANSFER_BEHAVIOR_LIST;
    }

    public record DripstoneStateFluidInfo(Fluid fluid, boolean isSource){

    }
}
