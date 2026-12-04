package com.sheldera.nexusnpc.nms.v26_2_R1.network;

import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.kT;
import com.sheldera.practicebot.x.nc;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;

public class EmptyConnection extends Connection {
   public EmptyConnection(PacketFlow var1) {
      super(var1);
      this.channel = new kT(null);
      this.address = new nc(this);
   }

   public void flushChannel() {
   }

   public boolean isConnected() {
      return true;
   }

   public void send(Packet var1) {
   }

   public void send(Packet var1, ChannelFutureListener var2) {
   }

   public void send(Packet var1, ChannelFutureListener var2, boolean var3) {
   }

   public void setListenerForServerboundHandshake(PacketListener var1) {
      try {
         NMSImpl.CONNECTION_PACKET_LISTENER.invoke((EmptyConnection)this, (PacketListener)var1);
         NMSImpl.CONNECTION_DISCONNECT_LISTENER.invoke((EmptyConnection)this, (Void)null);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }
}
