package net.firemuffin303.ovenAPI.api.controls.scrolling;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionResult;
import org.apache.logging.log4j.util.InternalApi;

import java.util.ArrayList;
import java.util.List;

public class MouseScrollManager {
    private static List<MouseScrollEvent> EVENTS = new ArrayList<>();

    public static void register(MouseScrollEvent event){
        EVENTS.add(event);
    }

    @InternalApi
    public static List<MouseScrollEvent> getEVENTS() {
        return EVENTS;
    }

    public interface MouseScrollEvent{
        InteractionResult scroll(double wheel, float step, LocalPlayer player);
    }
}
