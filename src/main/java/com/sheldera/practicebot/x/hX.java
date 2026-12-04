/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hT;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.lp;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import org.bukkit.entity.Player;

class hX {
    final Set<hZ> bmB = ConcurrentHashMap.newKeySet();
    boolean bmC;
    Location location = new Location(null, 0.0, 0.0, 0.0);
    float bmD;
    int bmE;
    float bmF;
    float bmG;

    hX(Player player) {
        this.y(player);
    }

    synchronized void y(Player player) {
        this.bmC = false;
        this.bmE = 0;
        this.bmF = 0.0f;
        this.bmG = 0.0f;
        this.bmD = 0.0f;
        this.bmB.clear();
        this.z(player);
    }

    synchronized void z(Player player) {
        player.getLocation(this.location);
        if (this.bmE < 3) {
            float f2;
            float f3 = gw.NPC_SKIN_ROTATION_UPDATE_DEGREES.asFloat();
            this.bmF = f2 = lp.o(this.location.getYaw());
            this.bmG = lp.o(f2 + f3);
            this.bmD = lp.o(f2 - f3);
            if ((double)this.bmG == -180.0 && this.bmF > 0.0f) {
                this.bmG = 0.0f;
            }
        }
    }

    synchronized boolean aa(Player player) {
        if (hT.bml && !this.location.isWorldLoaded()) {
            this.y(player);
            return true;
        }
        Location location = player.getLocation();
        if (!location.getWorld().equals((Object)this.location.getWorld())) {
            this.y(player);
            return true;
        }
        if (!this.bmC) {
            this.bmC = true;
            return true;
        }
        if (this.bmE < 3) {
            boolean bl2;
            float f2 = lp.o(location.getYaw());
            if (this.bmF - 90.0f < -180.0f || this.bmF + 90.0f > 180.0f) {
                bl2 = f2 > this.bmD && f2 < this.bmG;
            } else {
                boolean bl3 = bl2 = f2 < this.bmD || f2 > this.bmG;
            }
            if (bl2) {
                ++this.bmE;
                this.z(player);
                return true;
            }
        }
        if (location.distance(this.location) > 25.0) {
            this.z(player);
            return true;
        }
        return false;
    }
}

