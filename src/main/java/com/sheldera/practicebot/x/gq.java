/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.retrooper.packetevents.event.PacketListener
 *  com.github.retrooper.packetevents.event.PacketSendEvent
 *  com.github.retrooper.packetevents.manager.server.ServerVersion
 *  com.github.retrooper.packetevents.protocol.entity.data.EntityData
 *  com.github.retrooper.packetevents.protocol.packettype.PacketType$Play$Server
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata
 *  io.github.retrooper.packetevents.util.SpigotConversionUtil
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.entity.data.EntityData;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.gn;
import com.sheldera.practicebot.x.iI;
import io.github.retrooper.packetevents.util.SpigotConversionUtil;
import java.util.Optional;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

class gq
implements PacketListener {
    final /* synthetic */ gh aTS;
    final /* synthetic */ gn aTT;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    gq(gn gn2, gh gh2) {
        this.aTS = gh2;
        this.aTT = gn2;
    }

    public void a(PacketSendEvent packetSendEvent) {
        if (packetSendEvent.getPacketType() != PacketType.Play.Server.ENTITY_METADATA) {
            return;
        }
        WrapperPlayServerEntityMetadata wrapperPlayServerEntityMetadata = new WrapperPlayServerEntityMetadata(packetSendEvent);
        Entity entity = SpigotConversionUtil.getEntityById((World)((Player)packetSendEvent.getPlayer()).getWorld(), (int)wrapperPlayServerEntityMetadata.getEntityId());
        NPC nPC = this.aTS.il().e(entity);
        if (nPC == null || !nPC.mU().b(NPC$Metadata.HOLOGRAM_RENDERER)) {
            return;
        }
        int n2 = packetSendEvent.getUser().getPacketVersion().getProtocolVersion();
        iI iI2 = (iI)nPC.mU().a(NPC$Metadata.HOLOGRAM_RENDERER);
        String string = null;
        String string2 = iI2.c(nPC, (Player)packetSendEvent.getPlayer());
        string = n2 <= ServerVersion.V_1_12_2.getProtocolVersion() ? string2 : Optional.of(this.aTT.aE(string2));
        boolean bl2 = iI2.d(nPC, (Player)packetSendEvent.getPlayer());
        boolean bl3 = false;
        for (EntityData entityData : wrapperPlayServerEntityMetadata.getEntityMetadata()) {
            if (bl2 && entityData.getIndex() == 0) {
                byte by2 = (byte)(((Number)entityData.getValue()).byteValue() | 2);
                entityData.setValue((Object)by2);
                bl3 = true;
                continue;
            }
            if (string != null && entityData.getIndex() == 2) {
                entityData.setValue((Object)string);
                bl3 = true;
                continue;
            }
            if ((entityData.getIndex() != 22 || n2 > ServerVersion.V_1_19_4.getProtocolVersion()) && (entityData.getIndex() != 23 || n2 <= ServerVersion.V_1_19_4.getProtocolVersion()) || string == null || nPC.jw().getType() != EntityType.TEXT_DISPLAY) continue;
            entityData.setValue(((Optional)((Object)string)).get());
            bl3 = true;
        }
        if (bl3) {
            wrapperPlayServerEntityMetadata.write();
        }
    }
}

