/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public interface PathStrategy {
    public void clearCancelReason();

    public CancelReason getCancelReason();

    public Location getCurrentDestination();

    public Iterable<Vector> getPath();

    public Location getTargetAsLocation();

    public TargetType getTargetType();

    public void stop();

    public boolean update();
}

