/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;

public class kJ
implements kN {
    @Persist(required=true)
    private Location location;
    private static final /* synthetic */ String byb;

    public kJ() {
    }

    public kJ(Location location) {
        this.location = location;
    }

    @Override
    public String fM() {
        return String.format(byb, this.location.getWorld().getName(), this.location.getBlockX(), this.location.getBlockY(), this.location.getBlockZ());
    }

    @Override
    public void g(NPC nPC, Location location) {
        if (this.location != null) {
            nPC.a(this.location, PlayerTeleportEvent.TeleportCause.PLUGIN);
        }
    }

    static {
        byb = nL.h("9dHsPEMjhV/7dnnFazO12BZhLj9oYqjD5qW435Bd29g=", 265292046);
    }
}

