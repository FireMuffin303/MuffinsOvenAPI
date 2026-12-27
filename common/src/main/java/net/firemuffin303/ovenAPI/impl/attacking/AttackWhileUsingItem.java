package net.firemuffin303.ovenAPI.impl.attacking;

import net.firemuffin303.ovenAPI.network.AttackWhileUsingItemPacket;
import net.firemuffin303.ovenAPI.network.CommonPacketRegistryHelper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.apache.logging.log4j.util.InternalApi;

import java.util.ArrayList;
import java.util.List;

public class AttackWhileUsingItem {

    @InternalApi
    protected static final List<AttackWhileUsingItemEvent> EVENTS = new ArrayList<>();

    public static void register(AttackWhileUsingItemEvent event){
        EVENTS.add(event);
    }

    @InternalApi
    public static void init(){
        CommonPacketRegistryHelper.registerClientToServerPacket(
                AttackWhileUsingItemPacket.TYPE,
                AttackWhileUsingItemPacket.CODEC,
                new CommonPacketRegistryHelper.ClientToServerPacketHandler<AttackWhileUsingItemPacket>() {
                    @Override
                    public void handle(AttackWhileUsingItemPacket packet, MinecraftServer server, ServerPlayer sender) {

                        ServerLevel level = sender.level();
                        InteractionHand hand = packet.hand();
                        ItemStack itemStack = sender.getUseItem();
                        int remainingTicks = sender.getUseItemRemainingTicks();
                        int tickUsingItem = sender.getTicksUsingItem();

                        boolean bl = false;
                        for(AttackWhileUsingItemEvent attackWhileUsingItemEvent : EVENTS){
                            if(attackWhileUsingItemEvent.attackWhileUsingItem(level,sender,hand,itemStack,remainingTicks,tickUsingItem).consumesAction()){
                                bl = true;
                            }
                        }

                        if(bl){
                            sender.swing(packet.hand(),packet.swingAnimation(),false);
                            sender.resetAttackStrengthTicker();
                        }
                    }
                }
        );
    }

    public interface AttackWhileUsingItemEvent{
        InteractionResult attackWhileUsingItem(Level level, Player player,InteractionHand hand,ItemStack usingItem,int remainingTicks,int tickUsingItem);
    }

}
