/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.LocationPersister$LazilyLoadedLocation;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.kS;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.UUID;
import org.bukkit.Location;

@TraitName(value="location")
public class CurrentLocation
extends Trait {
    @Persist
    private float bodyYaw = Float.NaN;
    @Persist(value="", required=true)
    private Location location = new Location(null, 0.0, 0.0, 0.0);
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public CurrentLocation() {
        super($e$0);
    }

    public float getBodyYaw() {
        return this.bodyYaw;
    }

    public kS getChunkCoord() {
        return new kS(this.getWorldUUID(), this.location.getBlockX() >> 4, this.location.getBlockZ() >> 4);
    }

    public Location getLocation() {
        return this.location.getWorld() == null ? null : this.location.clone();
    }

    public UUID getWorldUUID() {
        if (this.location.getWorld() == null) {
            if (this.location instanceof LocationPersister$LazilyLoadedLocation) {
                return ((LocationPersister$LazilyLoadedLocation)this.location).getWorldUUID();
            }
            return null;
        }
        return this.location.getWorld().getUID();
    }

    @Override
    public void load(DataKey dataKey) {
        dataKey.B($e$1);
    }

    @Override
    public void onSpawn() {
        if (!Float.isNaN(this.bodyYaw)) {
            lc.setBodyYaw(this.npc.jw(), this.bodyYaw);
        }
    }

    @Override
    public void run() {
        if (!this.npc.nv()) {
            return;
        }
        this.location = this.npc.jw().getLocation(this.location);
        this.bodyYaw = lc.getYaw(this.npc.jw());
    }

    public void setLocation(Location location) {
        this.location = location.clone();
    }

    public String toString() {
        return $e$2 + this.location + $e$3;
    }

    static {
        $e$0 = nL.h("IfrsKfFkzRc=", -483394250);
        $e$1 = nL.h("dqj02SKLhg==", 2071471729);
        $e$2 = nL.h("PQptsMVUnQdXya3cfQVXlg==", 1131836723);
        $e$3 = nL.h("bQ==", -2133693454);
    }
}

