package net.firemuffin303.ovenAPI.api.goalModify;

import java.util.ArrayList;
import java.util.List;

public class MobGoalModifyRegistry {
    private static List<MobGoalModifyEvent> EVENTS = new ArrayList<>();

    public static void register(MobGoalModifyEvent event){
        EVENTS.add(event);
    }

    public static List<MobGoalModifyEvent> getEvents() {
        return EVENTS;
    }
}
