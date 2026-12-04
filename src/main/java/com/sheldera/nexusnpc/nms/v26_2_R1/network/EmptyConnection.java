/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelFutureListener
 *  net.minecraft.network.Connection
 *  net.minecraft.network.PacketListener
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.PacketFlow
 */
package com.sheldera.nexusnpc.nms.v26_2_R1.network;

import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.kT;
import com.sheldera.practicebot.x.nc;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;

public class EmptyConnection
extends Connection {
    public EmptyConnection(PacketFlow packetFlow) {
        super(packetFlow);
        this.channel = new kT(null);
        this.address = new nc(this);
    }

    public void flushChannel() {
    }

    public boolean isConnected() {
        return true;
    }

    public void send(Packet packet) {
    }

    public void send(Packet packet, ChannelFutureListener channelFutureListener) {
    }

    public void send(Packet packet, ChannelFutureListener channelFutureListener, boolean bl2) {
    }

    public void setListenerForServerboundHandshake(PacketListener packetListener) {
        try {
            NMSImpl.CONNECTION_PACKET_LISTENER.invoke(this, packetListener);
            NMSImpl.CONNECTION_DISCONNECT_LISTENER.invoke(this, null);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

