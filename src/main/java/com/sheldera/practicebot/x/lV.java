package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import java.util.function.Predicate;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketListenerPlayOut;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.Bukkit;

public class lV implements net.minecraft.server.level.EntityTrackerEntry.a {
   public lV(NMSImpl var1, kW var2) {
      this.bRa = var2;
   }

   public void a(Packet<? super PacketListenerPlayOut> var1) {
      this.bRa.ao(var1);
   }

   public void b(Packet<? super PacketListenerPlayOut> var1) {
      this.bRa.ao(var1);
   }

   public void a(Packet<? super PacketListenerPlayOut> var1, Predicate<EntityPlayer> var2) {
      this.bRa.a(var1, var1x -> var2.test((EntityPlayer)NMSImpl.getHandle(Bukkit.getEntity(var1x))));
   }

   public void sendToTrackingPlayersFilteredAndSelf(Packet<? super PacketListenerPlayOut> var1, Predicate<EntityPlayer> var2) {
      this.bRa.a(var1, var1x -> var2.test((EntityPlayer)NMSImpl.getHandle(Bukkit.getEntity(var1x))));
   }
}
