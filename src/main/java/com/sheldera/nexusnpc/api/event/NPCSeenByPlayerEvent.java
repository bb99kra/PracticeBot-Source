/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCSeenByPlayerEvent
extends NPCEvent
implements Cancellable {
    private boolean azS;
    private final Player azT;
    private static final HandlerList azU = new HandlerList();

    public NPCSeenByPlayerEvent(NPC nPC, Player player) {
        super(nPC);
        this.azT = player;
    }

    public HandlerList getHandlers() {
        return azU;
    }

    public Player le() {
        return this.azT;
    }

    public boolean isCancelled() {
        return this.azS;
    }

    public void setCancelled(boolean bl2) {
        this.azS = bl2;
    }

    public static HandlerList getHandlerList() {
        return azU;
    }
}

