package net.firemuffin303.ovenAPI.api.travelState;

import java.util.ArrayList;
import java.util.List;

public class TravelStateRegistry {
    private static final List<TravelState> TRAVEL_STATE = new ArrayList<>();

    public static void register(TravelState state){
        TRAVEL_STATE.add(state);
    }

    public static List<TravelState> getTravelState() {
        return TRAVEL_STATE;
    }
}
