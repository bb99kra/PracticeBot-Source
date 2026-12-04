package com.sheldera.practicebot.x;

import net.minecraft.network.NetworkManager;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.PlayerConnection;

public class lC extends PlayerConnection {
   public lC(MinecraftServer var1, NetworkManager var2, EntityPlayer var3, CommonListenerCookie var4) {
      super(var1, var2, var3, var4);
   }

   public void g() {
   }

   public void b(Packet<?> var1) {
   }
}
