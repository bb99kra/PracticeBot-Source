/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import org.bukkit.Location;

public final class AsyncChunkCache$PathRequest {
    final Location aub;
    final int auc;
    final NavigatorParameters aud;
    final int aue;
    final Location auf;

    public AsyncChunkCache$PathRequest(Location location, Location location2, int n2, NavigatorParameters navigatorParameters) {
        this(location, location2, n2, navigatorParameters, -1);
    }

    public AsyncChunkCache$PathRequest(Location location, Location location2, int n2, NavigatorParameters navigatorParameters, int n3) {
        this.aub = location;
        this.auf = location2;
        this.aud = navigatorParameters;
        this.aue = n2;
        this.auc = n3;
    }
}

