/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ForwardingSet
 *  net.minecraft.server.network.ServerPlayerConnection
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 */
package com.sheldera.nexusnpc.nms.v26_1_R1.util;

import com.google.common.collect.ForwardingSet;
import com.sheldera.nexusnpc.api.event.NPCLinkToPlayerEvent;
import com.sheldera.nexusnpc.api.event.NPCUnlinkFromPlayerEvent;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NexusEntityTracker;
import com.sheldera.practicebot.x.hz;
import java.util.Set;
import net.minecraft.server.network.ServerPlayerConnection;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

class NexusEntityTracker$1
extends ForwardingSet<ServerPlayerConnection> {
    final /* synthetic */ NexusEntityTracker bWb;

    NexusEntityTracker$1(NexusEntityTracker nexusEntityTracker) {
        this.bWb = nexusEntityTracker;
    }

    public boolean add(ServerPlayerConnection serverPlayerConnection) {
        boolean bl2 = super.add((Object)serverPlayerConnection);
        if (bl2 && NPCLinkToPlayerEvent.getHandlerList().getRegisteredListeners().length > 0) {
            Bukkit.getPluginManager().callEvent((Event)new NPCLinkToPlayerEvent(((hz)this.bWb.bVS).getNPC(), (Player)serverPlayerConnection.getPlayer().getBukkitEntity(), !Bukkit.isPrimaryThread()));
        }
        return bl2;
    }

    protected Set<ServerPlayerConnection> delegate() {
        return this.bWb.bVR;
    }

    public boolean remove(Object object) {
        boolean bl2 = super.remove(object);
        if (bl2 && NPCUnlinkFromPlayerEvent.getHandlerList().getRegisteredListeners().length > 0) {
            Bukkit.getPluginManager().callEvent((Event)new NPCUnlinkFromPlayerEvent(((hz)this.bWb.bVS).getNPC(), (Player)((ServerPlayerConnection)object).getPlayer().getBukkitEntity()));
        }
        return bl2;
    }
}

