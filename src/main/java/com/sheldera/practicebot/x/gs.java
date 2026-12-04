/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.retrooper.packetevents.event.PacketListener
 *  com.github.retrooper.packetevents.event.PacketSendEvent
 *  com.github.retrooper.packetevents.protocol.packettype.PacketType$Play$Server
 *  com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityHeadLook
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRelativeMoveAndRotation
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRotation
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityTeleport
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityHeadLook;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRelativeMoveAndRotation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRotation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityTeleport;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.practicebot.x.gn;
import com.sheldera.practicebot.x.iV;
import java.util.Set;
import org.bukkit.entity.Player;

class gs
implements PacketListener {
    final /* synthetic */ Set aTV;
    final /* synthetic */ gn aTW;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    gs(gn gn2, Set set) {
        this.aTV = set;
        this.aTW = gn2;
    }

    private iV a(int n2, Player player) {
        RotationTrait rotationTrait = this.aTW.aTE.get(n2);
        if (rotationTrait == null) {
            return null;
        }
        iV iV2 = rotationTrait.getPacketSession(player);
        if (iV2 == null || !iV2.isActive()) {
            return null;
        }
        return iV2;
    }

    public void a(PacketSendEvent packetSendEvent) {
        if (!this.aTV.contains(packetSendEvent.getPacketType())) {
            return;
        }
        PacketTypeCommon packetTypeCommon = packetSendEvent.getPacketType();
        iV iV2 = null;
        if (packetTypeCommon == PacketType.Play.Server.ENTITY_HEAD_LOOK) {
            WrapperPlayServerEntityHeadLook wrapperPlayServerEntityHeadLook = new WrapperPlayServerEntityHeadLook(packetSendEvent);
            iV2 = this.a(wrapperPlayServerEntityHeadLook.getEntityId(), (Player)packetSendEvent.getPlayer());
            if (iV2 == null) {
                return;
            }
            wrapperPlayServerEntityHeadLook.setHeadYaw(iV2.qz());
            wrapperPlayServerEntityHeadLook.write();
        } else if (packetTypeCommon == PacketType.Play.Server.ENTITY_RELATIVE_MOVE_AND_ROTATION) {
            WrapperPlayServerEntityRelativeMoveAndRotation wrapperPlayServerEntityRelativeMoveAndRotation = new WrapperPlayServerEntityRelativeMoveAndRotation(packetSendEvent);
            iV2 = this.a(wrapperPlayServerEntityRelativeMoveAndRotation.getEntityId(), (Player)packetSendEvent.getPlayer());
            if (iV2 == null) {
                return;
            }
            wrapperPlayServerEntityRelativeMoveAndRotation.setYaw(iV2.getBodyYaw());
            wrapperPlayServerEntityRelativeMoveAndRotation.setPitch(iV2.qA());
            wrapperPlayServerEntityRelativeMoveAndRotation.write();
        } else if (packetTypeCommon == PacketType.Play.Server.ENTITY_ROTATION) {
            WrapperPlayServerEntityRotation wrapperPlayServerEntityRotation = new WrapperPlayServerEntityRotation(packetSendEvent);
            iV2 = this.a(wrapperPlayServerEntityRotation.getEntityId(), (Player)packetSendEvent.getPlayer());
            if (iV2 == null) {
                return;
            }
            wrapperPlayServerEntityRotation.setYaw(iV2.getBodyYaw());
            wrapperPlayServerEntityRotation.setPitch(iV2.qA());
            wrapperPlayServerEntityRotation.write();
        } else if (packetTypeCommon == PacketType.Play.Server.ENTITY_TELEPORT) {
            WrapperPlayServerEntityTeleport wrapperPlayServerEntityTeleport = new WrapperPlayServerEntityTeleport(packetSendEvent);
            iV2 = this.a(wrapperPlayServerEntityTeleport.getEntityId(), (Player)packetSendEvent.getPlayer());
            if (iV2 == null) {
                return;
            }
            wrapperPlayServerEntityTeleport.setYaw(iV2.getBodyYaw());
            wrapperPlayServerEntityTeleport.setPitch(iV2.qA());
            wrapperPlayServerEntityTeleport.write();
        }
        iV2.qC();
    }
}

