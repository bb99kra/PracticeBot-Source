/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.hpastar.HPAGraph;
import org.bukkit.Location;

public final class AsyncChunkCache$HPAPathRequest {
    final Location atX;
    final HPAGraph atY;
    final int atZ;
    final Location aua;

    public AsyncChunkCache$HPAPathRequest(HPAGraph hPAGraph, Location location, Location location2, int n2) {
        this.atY = hPAGraph;
        this.atX = location;
        this.aua = location2;
        this.atZ = n2;
    }

    public AsyncChunkCache$HPAPathRequest(Location location, Location location2, int n2) {
        this(null, location, location2, n2);
    }
}

