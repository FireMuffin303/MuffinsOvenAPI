package net.firemuffin303.testingGround;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(TestingGroundMod.MODID)
public class TestingGroundNeoForgeMod {
    public TestingGroundNeoForgeMod(IEventBus eventBus) {
        TestingGroundMod.init();

    }
}
