/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import com.sheldera.practicebot.x.kF;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.kP;
import com.sheldera.practicebot.x.kx;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;

public class kv {
    @Persist(required=true)
    private Location location;
    @Persist
    private List<kN> triggers;
    private static final /* synthetic */ String bwR;
    private static final /* synthetic */ String bwS;
    private static final /* synthetic */ String bwT;
    private static final /* synthetic */ String bwU;
    private static final /* synthetic */ String bwV;
    private static final /* synthetic */ String bwW;
    private static final /* synthetic */ String bwX;
    private static final /* synthetic */ String bwY;
    private static final /* synthetic */ String bwZ;

    public kv() {
    }

    public kv(Location location) {
        this.location = location.clone();
    }

    public void a(kN kN2) {
        if (this.triggers == null) {
            this.triggers = new ArrayList<kN>();
        }
        this.triggers.add(kN2);
    }

    public void q(CommandSender commandSender) {
        String string = bwR;
        if (this.triggers == null) {
            return;
        }
        for (int i2 = 0; i2 < this.triggers.size(); ++i2) {
            string = string + bwS + this.triggers.get(i2).fM() + bwT + i2 + bwU;
        }
        Messaging.b(commandSender, bwV, string);
    }

    public double e(kv kv2) {
        return this.location.distance(kv2.location);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        kv kv2 = (kv)object;
        return Objects.equals(this.location, kv2.location) && Objects.equals(this.triggers, kv2.triggers);
    }

    public Location getLocation() {
        return this.location.clone();
    }

    public List<kN> su() {
        return this.triggers == null ? Collections.emptyList() : this.triggers;
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = n2 + (this.location == null ? 0 : this.location.hashCode());
        return n2 * n3 + (this.triggers == null ? 0 : this.triggers.hashCode());
    }

    public void by(NPC nPC) {
        if (this.triggers == null) {
            return;
        }
        this.b(nPC, 0);
    }

    private void b(NPC nPC, int n2) {
        kN[] kNArray = this.triggers.toArray(new kN[0]);
        for (int i2 = n2; i2 < kNArray.length; ++i2) {
            int n3;
            kN kN2 = kNArray[i2];
            kN2.g(nPC, this.location.clone());
            if (!(kN2 instanceof kF) || (n3 = ((kF)kN2).sk()) <= 0) continue;
            kx kx2 = nPC.l(Waypoints.class).getCurrentProvider();
            kx2.q(true);
            int n4 = i2 + 1;
            NexusCoreAPI.in().a(nPC.jw(), () -> {
                kx2.q(false);
                this.b(nPC, n4);
            }, (long)n3);
            break;
        }
    }

    public String toString() {
        return bwW + this.location + (this.triggers == null ? bwX : bwY + this.triggers.size() + bwZ);
    }

    static {
        bwR = nL.h("6w==", -1364755870);
        bwS = nL.h("plxmshqc3Q==", -525814605);
        bwT = nL.h("v27D3jD/MDys2xkHr1sJ52QNUhJDiWa8v46wZEZQQUN8SRlvPeDCWQ/MIiWXS5DBUG70iVfpE/Q5icU2oopsF/RPuZHwXY8pKqtZ3HxV", -318436408);
        bwU = nL.h("ttgD4YJC75urmvW5up9j2DcIiG5Y4H9Shab9", 1200170854);
        bwV = nL.h("GQfXE9X6vBqMTpiThZTJx7rAd0AFVuIzNAcouRSNLpYuXQTpORQUSQ==", -1127858502);
        bwW = nL.h("Er4c+v6eIgayMg==", -1674099589);
        bwX = nL.h("Cw==", 531199582);
        bwY = nL.h("zSg=", 1984754180);
        bwZ = nL.h("hC0TtZitZKkSaA==", -1430007831);
        PersistenceLoader.a(kN.class, kP.class);
    }
}

