package com.sheldera.practicebot.x;

import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.EventLoop;
import io.netty.channel.AbstractChannel.AbstractUnsafe;
import java.net.SocketAddress;

public class kT extends AbstractChannel {
   private final ChannelConfig bzo = new DefaultChannelConfig(this);

   public kT(Channel var1) {
      super(var1);
   }

   public ChannelConfig config() {
      this.bzo.setAutoRead(true);
      return this.bzo;
   }

   protected void doBeginRead() {
   }

   protected void doBind(SocketAddress var1) {
   }

   protected void doClose() {
   }

   protected void doDisconnect() {
   }

   protected void doWrite(ChannelOutboundBuffer var1) {
   }

   public boolean isActive() {
      return false;
   }

   protected boolean isCompatible(EventLoop var1) {
      return false;
   }

   public boolean isOpen() {
      return false;
   }

   protected SocketAddress localAddress0() {
      return null;
   }

   public ChannelMetadata metadata() {
      return new ChannelMetadata(true);
   }

   protected AbstractUnsafe newUnsafe() {
      return null;
   }

   protected SocketAddress remoteAddress0() {
      return null;
   }
}
