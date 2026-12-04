/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.AbstractChannel
 *  io.netty.channel.AbstractChannel$AbstractUnsafe
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelConfig
 *  io.netty.channel.ChannelMetadata
 *  io.netty.channel.ChannelOutboundBuffer
 *  io.netty.channel.DefaultChannelConfig
 *  io.netty.channel.EventLoop
 */
package com.sheldera.practicebot.x;

import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.EventLoop;
import java.net.SocketAddress;

public class kT
extends AbstractChannel {
    private final ChannelConfig bzo = new DefaultChannelConfig((Channel)this);

    public kT(Channel channel) {
        super(channel);
    }

    public ChannelConfig config() {
        this.bzo.setAutoRead(true);
        return this.bzo;
    }

    protected void doBeginRead() {
    }

    protected void doBind(SocketAddress socketAddress) {
    }

    protected void doClose() {
    }

    protected void doDisconnect() {
    }

    protected void doWrite(ChannelOutboundBuffer channelOutboundBuffer) {
    }

    public boolean isActive() {
        return false;
    }

    protected boolean isCompatible(EventLoop eventLoop) {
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

    protected AbstractChannel.AbstractUnsafe newUnsafe() {
        return null;
    }

    protected SocketAddress remoteAddress0() {
        return null;
    }
}

