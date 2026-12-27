package net.firemuffin303.testingGround;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.attachment.AttachmentType;

@Mod(TestingGroundMod.MODID)
public class TestingGroundNeoForgeMod {
    public static AttachmentType<Integer> TIMER = AttachmentType.<Integer>builder(() -> 0).build();

    public TestingGroundNeoForgeMod(IEventBus eventBus) {
        TestingGroundMod.init();



    }
}
