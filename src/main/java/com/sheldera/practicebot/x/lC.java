/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.server.network.CommonListenerCookie
 *  net.minecraft.server.network.PlayerConnection
 */
package com.sheldera.practicebot.x;

import net.minecraft.network.NetworkManager;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.PlayerConnection;

public class lC
extends PlayerConnection {
    public lC(MinecraftServer minecraftServer, NetworkManager networkManager, EntityPlayer entityPlayer, CommonListenerCookie commonListenerCookie) {
        super(minecraftServer, networkManager, entityPlayer, commonListenerCookie);
    }

    public void g() {
    }

    public void b(Packet<?> packet) {
    }
}

