/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelFutureListener
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.PacketListener
 *  net.minecraft.network.protocol.EnumProtocolDirection
 *  net.minecraft.network.protocol.Packet
 */
package com.sheldera.nexusnpc.nms.v1_21_R7.network;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.kT;
import com.sheldera.practicebot.x.lB;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.EnumProtocolDirection;
import net.minecraft.network.protocol.Packet;

public class EmptyConnection
extends NetworkManager {
    public EmptyConnection(EnumProtocolDirection enumProtocolDirection) {
        super(enumProtocolDirection);
        this.k = new kT(null);
        this.l = new lB(this);
    }

    public void a() {
    }

    public boolean i() {
        return true;
    }

    public void a(Packet packet) {
    }

    public void a(Packet packet, ChannelFutureListener channelFutureListener) {
    }

    public void a(Packet packet, ChannelFutureListener channelFutureListener, boolean bl2) {
    }

    public void a(PacketListener packetListener) {
        try {
            NMSImpl.CONNECTION_PACKET_LISTENER.invoke(this, packetListener);
            NMSImpl.CONNECTION_DISCONNECT_LISTENER.invoke(this, null);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

