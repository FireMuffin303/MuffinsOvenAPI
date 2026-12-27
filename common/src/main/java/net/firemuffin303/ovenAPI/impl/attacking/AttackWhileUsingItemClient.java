package net.firemuffin303.ovenAPI.impl.attacking;

import com.mojang.logging.LogUtils;
import net.firemuffin303.ovenAPI.network.AttackWhileUsingItemPacket;
import net.firemuffin303.ovenAPI.network.CommonPacketRegistryHelper;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPunchPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import org.apache.logging.log4j.util.InternalApi;

public class AttackWhileUsingItemClient {

    //Client Sided
    @InternalApi
    public static void startAttack(LocalPlayer player){
        if(player.isSpectator()) return;
        
        Level level = player.level();
        InteractionHand interactionHand = player.getUsedItemHand();
        ItemStack itemStack = player.getUseItem();
        int remainingTicks = player.getUseItemRemainingTicks();
        int tickUsingItem = player.getTicksUsingItem();
        SwingAnimation swingAnimation = itemStack.getAttackAnimation();

        CommonPacketRegistryHelper.sendClientToServer(new AttackWhileUsingItemPacket(swingAnimation,interactionHand));

        boolean bl = false;
        for(AttackWhileUsingItem.AttackWhileUsingItemEvent attackWhileUsingItemEvent : AttackWhileUsingItem.EVENTS){
            if(attackWhileUsingItemEvent.attackWhileUsingItem(level,player,interactionHand,itemStack,remainingTicks,tickUsingItem).consumesAction()){
                bl = true;
            }
        }

        if(bl){
            player.swing(interactionHand,swingAnimation,false);
            player.resetAttackStrengthTicker();
            player.connection.send(ServerboundPunchPacket.INSTANCE);
        }


    }
}
