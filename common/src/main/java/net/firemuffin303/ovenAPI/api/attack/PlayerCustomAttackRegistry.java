package net.firemuffin303.ovenAPI.api.attack;

import org.apache.logging.log4j.util.InternalApi;

import java.util.ArrayList;
import java.util.List;

public class PlayerCustomAttackRegistry {

    private static final List<PlayerCustomAttack> ATTACKS = new ArrayList<>();

    public void register(PlayerCustomAttack playerCustomAttack){
        ATTACKS.add(playerCustomAttack);
    }

    @InternalApi
    public static List<PlayerCustomAttack> getAttacks() {
        return ATTACKS;
    }
}
