/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.um;
import java.util.function.Supplier;
import org.bukkit.Location;

public interface ug {
    public ug avoidWater(boolean var1);

    public ug baseSpeed(float var1);

    public ug distanceMargin(double var1);

    public ug fallDistance(int var1);

    public ug lookAt(Supplier<Location> var1);

    public ug clearLookAt();

    public ug pathDistanceMargin(double var1);

    public ug pathfinderType(um var1);

    public ug range(float var1);

    public ug speedModifier(float var1);

    public ug stationaryTicks(int var1);

    public ug straightLineTargetingDistance(float var1);

    public ug stuckAction(Object var1);

    public ug updatePathRate(int var1);

    public ug useNewPathfinder(boolean var1);
}

