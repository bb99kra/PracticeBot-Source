package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import java.util.Map;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Pose;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;

public class mV {
   private static final Map<lh, Integer> bWd = Maps.newEnumMap(lh.class);

   public static void play(lh var0, Player var1, Iterable<Player> var2) {
      ServerPlayer var3 = (ServerPlayer)NMSImpl.getHandle(var1);
      if (bWd.containsKey(var0)) {
         playDefaultAnimation(var3, var2, bWd.get(var0));
      } else {
         switch (var0) {
            case HURT:
               sendPacketNearby(new ClientboundHurtAnimationPacket(var3), var2);
               break;
            case SNEAK:
               var3.setPose(Pose.CROUCHING);
               a(var2, var3);
               break;
            case START_ELYTRA:
               var3.startFallFlying();
               break;
            case STOP_ELYTRA:
               var3.stopFallFlying();
               break;
            case START_USE_MAINHAND_ITEM:
               var3.startUsingItem(InteractionHand.MAIN_HAND);
               a(var2, var3);
               var3.getBukkitEntity().setMetadata(bWe, new FixedMetadataValue(NexusCoreAPI.im(), var3.getUseItemRemainingTicks()));
               break;
            case START_USE_OFFHAND_ITEM:
               var3.startUsingItem(InteractionHand.OFF_HAND);
               a(var2, var3);
               var3.getBukkitEntity().setMetadata(bWe, new FixedMetadataValue(NexusCoreAPI.im(), var3.getUseItemRemainingTicks()));
               break;
            case STOP_SNEAKING:
               var3.setPose(Pose.STANDING);
               a(var2, var3);
               break;
            case STOP_USE_ITEM:
               var3.stopUsingItem();
               a(var2, var3);
               break;
            default:
               throw new UnsupportedOperationException();
         }
      }
   }

   protected static void playDefaultAnimation(ServerPlayer var0, Iterable<Player> var1, int var2) {
      ClientboundAnimatePacket var3 = new ClientboundAnimatePacket(var0, var2);
      sendPacketNearby(var3, var1);
   }

   private static void a(Iterable<Player> var0, ServerPlayer var1) {
      if (var1.getEntityData().isDirty()) {
         sendPacketNearby(new ClientboundSetEntityDataPacket(var1.getId(), var1.getEntityData().packDirty()), var0);
      }
   }

   protected static void sendPacketNearby(Packet<?> var0, Iterable<Player> var1) {
      for (Player var3 : var1) {
         NMSImpl.sendPacket(var3, var0);
      }
   }

   static {
      bWd.put(lh.ARM_SWING, 0);
      bWd.put(lh.LEAVE_BED, 2);
      bWd.put(lh.ARM_SWING_OFFHAND, 3);
      bWd.put(lh.CRIT, 4);
      bWd.put(lh.MAGIC_CRIT, 5);
   }
}
