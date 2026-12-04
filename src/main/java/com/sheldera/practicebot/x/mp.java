package com.sheldera.practicebot.x;

import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerGamePacketListenerImpl;

public class mp extends ServerGamePacketListenerImpl {
   public mp(MinecraftServer var1, Connection var2, ServerPlayer var3, CommonListenerCookie var4) {
      super(var1, var2, var3, var4);
   }

   public void resumeFlushing() {
   }

   public void send(Packet<?> var1) {
   }
}
