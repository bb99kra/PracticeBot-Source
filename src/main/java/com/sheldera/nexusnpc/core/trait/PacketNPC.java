/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.LocationLookup$PerPlayerMetadata;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.RemoveReason;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.hb;
import com.sheldera.practicebot.x.iS;
import com.sheldera.practicebot.x.kV;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ls;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Player;

@TraitName(value="packet")
public class PacketNPC
extends Trait {
    public kV packetTracker;
    public boolean spawned = false;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public PacketNPC() {
        super($e$0);
    }

    public kV getPacketTracker() {
        return this.packetTracker;
    }

    @Override
    public void onRemove(RemoveReason removeReason) {
        if (removeReason == RemoveReason.REMOVAL) {
            this.npc.a(DespawnReason.PENDING_RESPAWN);
            NexusCoreAPI.in().b(this.npc.nr(), () -> {
                if (this.npc.nr() != null) {
                    this.npc.a(this.npc.nr(), SpawnReason.RESPAWN);
                }
            });
        }
    }

    @Override
    public void onSpawn() {
        this.packetTracker = lc.o(this.npc.jw());
        this.spawned = true;
    }

    @Override
    public void run() {
        if (!this.spawned) {
            return;
        }
        if (!ls.c1(this.npc)) {
            return;
        }
        LocationLookup$PerPlayerMetadata<Boolean> locationLookup$PerPlayerMetadata = NexusCoreAPI.ii().a($e$1, null);
        for (Player player : NexusCoreAPI.ii().y(this.npc)) {
            if (locationLookup$PerPlayerMetadata.b(player.getUniqueId(), this.npc.iE().toString())) continue;
            this.packetTracker.link(player);
            locationLookup$PerPlayerMetadata.a(player.getUniqueId(), this.npc.iE().toString(), true);
        }
        this.packetTracker.run();
    }

    public hb wrap(hb hb2) {
        if (!(hb2 instanceof iS)) {
            return new iS(this, hb2);
        }
        return hb2;
    }

    public static /* synthetic */ NPC access$000(PacketNPC packetNPC) {
        return packetNPC.npc;
    }

    public static /* synthetic */ NPC access$100(PacketNPC packetNPC) {
        return packetNPC.npc;
    }

    static {
        $e$0 = nL.h("JBExumZM", -725657722);
        $e$1 = nL.h("zHi5k99JzLbf", 2024819441);
    }
}

