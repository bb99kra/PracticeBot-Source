/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.PacketListenerPlayOut
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.server.level.EntityTrackerEntry$a
 *  org.bukkit.Bukkit
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.kW;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketListenerPlayOut;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.EntityTrackerEntry;
import org.bukkit.Bukkit;

public class lV
implements EntityTrackerEntry.a {
    final /* synthetic */ kW bRa;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public lV(NMSImpl nMSImpl, kW kW2) {
        this.bRa = kW2;
    }

    public void a(Packet<? super PacketListenerPlayOut> packet) {
        this.bRa.ao(packet);
    }

    public void b(Packet<? super PacketListenerPlayOut> packet) {
        this.bRa.ao(packet);
    }

    public void a(Packet<? super PacketListenerPlayOut> packet, Predicate<EntityPlayer> predicate) {
        this.bRa.a(packet, (UUID uUID) -> predicate.test((EntityPlayer)NMSImpl.getHandle(Bukkit.getEntity((UUID)uUID))));
    }

    public void sendToTrackingPlayersFilteredAndSelf(Packet<? super PacketListenerPlayOut> packet, Predicate<EntityPlayer> predicate) {
        this.bRa.a(packet, (UUID uUID) -> predicate.test((EntityPlayer)NMSImpl.getHandle(Bukkit.getEntity((UUID)uUID))));
    }
}

