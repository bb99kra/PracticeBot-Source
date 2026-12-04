/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 *  org.jetbrains.annotations.NotNull
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

public class NPCMoveEvent
extends Event
implements Cancellable {
    private boolean aqm;
    private Location atX;
    private final NPC azr;
    private Location aua;
    private static final HandlerList azs;
    private static final /* synthetic */ String azt;
    private static final /* synthetic */ String azu;
    private static final /* synthetic */ String azv;
    private static final /* synthetic */ String azw;
    private static final /* synthetic */ String azx;
    private static final /* synthetic */ String azy;
    private static final /* synthetic */ String azz;
    private static final /* synthetic */ String azA;

    public NPCMoveEvent(NPC nPC, Location location, Location location2) {
        this.azr = nPC;
        this.atX = location;
        this.aua = location2;
    }

    public Location lt() {
        return this.atX;
    }

    @NotNull
    public HandlerList getHandlers() {
        return azs;
    }

    public NPC getNPC() {
        return this.azr;
    }

    public Location lu() {
        return this.aua;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public void e(Location location) {
        Objects.requireNonNull(location, azt);
        Objects.requireNonNull(location.getWorld(), azu);
        this.atX = location;
    }

    public void f(Location location) {
        Objects.requireNonNull(location, azv);
        Objects.requireNonNull(location.getWorld(), azw);
        this.aua = location;
    }

    public String toString() {
        return azx + this.azr + azy + this.atX + azz + this.aua + azA + this.aqm + '}';
    }

    public static HandlerList getHandlerList() {
        return azs;
    }

    static {
        azt = nL.h("iVLXlfjZDroZfSYmve7RR51EJA==", -929027412);
        azu = nL.h("EoZfHn06RRzKOuRaS5zf/+gb+UMWVgJGV/u93PJK", -187068378);
        azv = nL.h("t4MdH4LWdKI/lvjgt9e3ktw=", -1901263147);
        azw = nL.h("HcANQ6C5/qw0r63TNZvXa5XVJR1gG6oTmOw4aA==", -806223325);
        azx = nL.h("H5kOX8psa4lC6yh61gtmFRk=", -1225333906);
        azy = nL.h("U4ad1OabUw==", 130494888);
        azz = nL.h("LVSYzwU=", -408662670);
        azA = nL.h("b6JhW7NHPs0T8+nQ", -324619582);
        azs = new HandlerList();
    }
}

