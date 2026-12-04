/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.util.Vector;

public interface hx {
    public Location getCurrentDestination();

    public Iterable<Vector> getPath();

    public void setPath();

    public void stop();

    public void update();
}

