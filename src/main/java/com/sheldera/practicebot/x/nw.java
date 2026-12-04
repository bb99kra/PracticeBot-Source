/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientGamePacketListener
 *  net.minecraft.server.level.ServerEntity$Synchronizer
 *  net.minecraft.server.level.ServerPlayer
 *  org.bukkit.Bukkit
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.kW;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerPlayer;
import org.bukkit.Bukkit;

public class nw
implements ServerEntity.Synchronizer {
    final /* synthetic */ kW bZy;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public nw(NMSImpl nMSImpl, kW kW2) {
        this.bZy = kW2;
    }

    public void sendToTrackingPlayers(Packet<? super ClientGamePacketListener> packet) {
        this.bZy.ao(packet);
    }

    public void sendToTrackingPlayersAndSelf(Packet<? super ClientGamePacketListener> packet) {
        this.bZy.ao(packet);
    }

    public void sendToTrackingPlayersFiltered(Packet<? super ClientGamePacketListener> packet, Predicate<ServerPlayer> predicate) {
        this.bZy.a(packet, uUID -> predicate.test((ServerPlayer)NMSImpl.getHandle(Bukkit.getEntity((UUID)uUID))));
    }

    public void sendToTrackingPlayersFilteredAndSelf(Packet<? super ClientGamePacketListener> packet, Predicate<ServerPlayer> predicate) {
        this.bZy.a(packet, uUID -> predicate.test((ServerPlayer)NMSImpl.getHandle(Bukkit.getEntity((UUID)uUID))));
    }
}

