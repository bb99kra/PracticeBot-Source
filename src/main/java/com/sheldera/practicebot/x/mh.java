package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import java.util.Map;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket;
import net.minecraft.network.protocol.game.PacketPlayOutAnimation;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.EntityPose;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;

public class mh {
   private static final Map<lh, Integer> bRS = Maps.newEnumMap(lh.class);

   public static void play(lh var0, Player var1, Iterable<Player> var2) {
      EntityPlayer var3 = (EntityPlayer)NMSImpl.getHandle(var1);
      if (bRS.containsKey(var0)) {
         playDefaultAnimation(var3, var2, bRS.get(var0));
      } else {
         switch (var0) {
            case HURT:
               sendPacketNearby(new ClientboundHurtAnimationPacket(var3), var2);
               break;
            case SNEAK:
               var3.c(EntityPose.f);
               a(var2, var3);
               break;
            case START_ELYTRA:
               var3.gS();
               break;
            case STOP_ELYTRA:
               var3.fK();
               break;
            case START_USE_MAINHAND_ITEM:
               var3.c(EnumHand.a);
               a(var2, var3);
               var3.getBukkitEntity().setMetadata(bRT, new FixedMetadataValue(NexusCoreAPI.im(), var3.gc()));
               break;
            case START_USE_OFFHAND_ITEM:
               var3.c(EnumHand.b);
               a(var2, var3);
               var3.getBukkitEntity().setMetadata(bRT, new FixedMetadataValue(NexusCoreAPI.im(), var3.gc()));
               break;
            case STOP_SNEAKING:
               var3.c(EntityPose.a);
               a(var2, var3);
               break;
            case STOP_USE_ITEM:
               var3.gf();
               a(var2, var3);
               break;
            default:
               throw new UnsupportedOperationException();
         }
      }
   }

   protected static void playDefaultAnimation(EntityPlayer var0, Iterable<Player> var1, int var2) {
      PacketPlayOutAnimation var3 = new PacketPlayOutAnimation(var0, var2);
      sendPacketNearby(var3, var1);
   }

   private static void a(Iterable<Player> var0, EntityPlayer var1) {
      if (var1.aD().a()) {
         sendPacketNearby(new PacketPlayOutEntityMetadata(var1.aA(), var1.aD().b()), var0);
      }
   }

   protected static void sendPacketNearby(Packet<?> var0, Iterable<Player> var1) {
      for (Player var3 : var1) {
         NMSImpl.sendPacket(var3, var0);
      }
   }

   static {
      bRS.put(lh.ARM_SWING, 0);
      bRS.put(lh.LEAVE_BED, 2);
      bRS.put(lh.ARM_SWING_OFFHAND, 3);
      bRS.put(lh.CRIT, 4);
      bRS.put(lh.MAGIC_CRIT, 5);
   }
}
