package com.sheldera.nexusnpc.nms.v1_21_R7.network;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.kT;
import com.sheldera.practicebot.x.lB;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.EnumProtocolDirection;
import net.minecraft.network.protocol.Packet;

public class EmptyConnection extends NetworkManager {
   public EmptyConnection(EnumProtocolDirection var1) {
      super(var1);
      this.k = new kT(null);
      this.l = new lB(this);
   }

   public void a() {
   }

   public boolean i() {
      return true;
   }

   public void a(Packet var1) {
   }

   public void a(Packet var1, ChannelFutureListener var2) {
   }

   public void a(Packet var1, ChannelFutureListener var2, boolean var3) {
   }

   public void a(PacketListener var1) {
      try {
         NMSImpl.CONNECTION_PACKET_LISTENER.invoke((EmptyConnection)this, (PacketListener)var1);
         NMSImpl.CONNECTION_DISCONNECT_LISTENER.invoke((EmptyConnection)this, (Void)null);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }
}
