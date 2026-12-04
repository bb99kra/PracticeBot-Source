package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import java.util.function.Predicate;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerEntity.Synchronizer;
import org.bukkit.Bukkit;

public class nw implements Synchronizer {
   public nw(NMSImpl var1, kW var2) {
      this.bZy = var2;
   }

   public void sendToTrackingPlayers(Packet<? super ClientGamePacketListener> var1) {
      this.bZy.ao(var1);
   }

   public void sendToTrackingPlayersAndSelf(Packet<? super ClientGamePacketListener> var1) {
      this.bZy.ao(var1);
   }

   public void sendToTrackingPlayersFiltered(Packet<? super ClientGamePacketListener> var1, Predicate<ServerPlayer> var2) {
      this.bZy.a(var1, var1x -> var2.test((ServerPlayer)NMSImpl.getHandle(Bukkit.getEntity(var1x))));
   }

   public void sendToTrackingPlayersFilteredAndSelf(Packet<? super ClientGamePacketListener> var1, Predicate<ServerPlayer> var2) {
      this.bZy.a(var1, var1x -> var2.test((ServerPlayer)NMSImpl.getHandle(Bukkit.getEntity(var1x))));
   }
}
