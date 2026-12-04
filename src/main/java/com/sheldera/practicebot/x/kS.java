/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Chunk
 *  org.bukkit.Location
 *  org.bukkit.World
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;

public class kS {
    public final UUID bzg;
    public final int bzh;
    public final int bzi;
    private static boolean bzj;
    private static final /* synthetic */ String bzk;
    private static final /* synthetic */ String bzl;
    private static final /* synthetic */ String bzm;
    private static final /* synthetic */ String bzn;

    public kS(Chunk chunk) {
        this(chunk.getWorld().getUID(), chunk.getX(), chunk.getZ());
    }

    public kS(Location location) {
        this(location.getWorld().getUID(), location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }

    public kS(UUID uUID, int n2, int n3) {
        this.bzh = n2;
        this.bzi = n3;
        this.bzg = uUID;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        kS kS2 = (kS)object;
        if (!Objects.equals(this.bzg, kS2.bzg)) {
            return false;
        }
        return this.bzh == kS2.bzh && this.bzi == kS2.bzi;
    }

    public Chunk sC() {
        World world = this.getWorld();
        return world != null ? world.getChunkAt(this.bzh, this.bzi) : null;
    }

    public World getWorld() {
        return Bukkit.getWorld((UUID)this.bzg);
    }

    public int hashCode() {
        return 31 * (31 * (31 + (this.bzg == null ? 0 : this.bzg.hashCode())) + this.bzh) + this.bzi;
    }

    public void av(boolean bl2) {
        if (!bzj) {
            return;
        }
        Chunk chunk = this.sC();
        if (chunk != null) {
            NexusCoreAPI.in().i(() -> chunk.setForceLoaded(bl2));
        }
    }

    public String toString() {
        return bzk + this.bzh + bzl + this.bzi + bzm;
    }

    static {
        bzk = nL.h("pA==", -1509658113);
        bzl = nL.h("aA==", 306073697);
        bzm = nL.h("ag==", 325359650);
        bzn = nL.h("6V9GjjV3H71vIbjAkRs=", 1380599798);
        bzj = true;
        try {
            Chunk.class.getMethod(bzn, Boolean.TYPE);
        }
        catch (NoSuchMethodException | SecurityException exception) {
            bzj = false;
        }
    }
}

