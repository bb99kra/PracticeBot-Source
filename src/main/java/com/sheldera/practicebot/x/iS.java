/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.LocationLookup$PerPlayerMetadata;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.practicebot.x.hb;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lk;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class iS
implements hb {
    private final hb bpe;
    final /* synthetic */ PacketNPC bpf;
    private static final /* synthetic */ String bpg;

    public iS(PacketNPC packetNPC, hb hb2) {
        this.bpf = packetNPC;
        this.bpe = hb2;
    }

    @Override
    public void create(Location location, NPC nPC) {
        this.bpe.create(location, nPC);
    }

    @Override
    public void die() {
        this.bpe.die();
        if (!this.bpf.spawned) {
            return;
        }
        lk.w(this.getBukkitEntity());
        LocationLookup$PerPlayerMetadata locationLookup$PerPlayerMetadata = NexusCoreAPI.ii().a(bpg, null);
        this.bpf.packetTracker.unlinkAll(player -> locationLookup$PerPlayerMetadata.c(player.getUniqueId(), PacketNPC.access$000(this.bpf).iE().toString()));
        this.bpf.spawned = false;
    }

    @Override
    public Entity getBukkitEntity() {
        return this.bpe.getBukkitEntity();
    }

    @Override
    public void remove() {
        if (!this.bpf.spawned) {
            return;
        }
        lk.w(this.getBukkitEntity());
        LocationLookup$PerPlayerMetadata locationLookup$PerPlayerMetadata = NexusCoreAPI.ii().a(bpg, null);
        this.bpf.packetTracker.unlinkAll(player -> locationLookup$PerPlayerMetadata.c(player.getUniqueId(), PacketNPC.access$100(this.bpf).iE().toString()));
        this.bpe.remove();
        this.bpf.spawned = false;
    }

    @Override
    public void spawn(Location location, Consumer<Boolean> consumer) {
        lc.setLocationDirectly(this.bpe.getBukkitEntity(), location);
        lk.x(this.getBukkitEntity());
        consumer.accept(true);
    }

    static {
        bpg = nL.h("e/mboytBh5z3", -1153833318);
    }
}

