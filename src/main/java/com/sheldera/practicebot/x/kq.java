/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.practicebot.x.kv;
import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;

class kq {
    private final Vector bwm;
    private final Vector bwn;

    public kq(Location location, kv kv2) {
        this(new Vector(location.getBlockX(), location.getBlockY(), location.getBlockZ()), kv2.getLocation().toVector());
    }

    public kq(Vector vector, Vector vector2) {
        this.bwm = vector;
        this.bwn = vector2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        kq kq2 = (kq)object;
        return Objects.equals(this.bwm, kq2.bwm) && Objects.equals(this.bwn, kq2.bwn);
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = n2 + (this.bwm == null ? 0 : this.bwm.hashCode());
        return n2 * n3 + (this.bwn == null ? 0 : this.bwn.hashCode());
    }

    public boolean a(World world, Iterable<Vector> iterable) {
        for (Vector vector : iterable) {
            if (MinecraftBlockExaminer.b(world.getBlockAt(vector.getBlockX(), vector.getBlockY() - 1, vector.getBlockZ()))) continue;
            return false;
        }
        return true;
    }
}

