/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathfinderType;
import com.sheldera.nexusnpc.api.ai.StuckAction;
import com.sheldera.practicebot.x.ug;
import com.sheldera.practicebot.x.um;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Location;

final class NexusNavigatorParameters
implements ug {
    private final NavigatorParameters delegate;

    NexusNavigatorParameters(NavigatorParameters navigatorParameters) {
        this.delegate = navigatorParameters;
    }

    @Override
    public ug avoidWater(boolean bl2) {
        this.delegate.r(bl2);
        return this;
    }

    @Override
    public ug baseSpeed(float f2) {
        this.delegate.c(f2);
        return this;
    }

    @Override
    public ug distanceMargin(double d2) {
        this.delegate.j(d2);
        return this;
    }

    @Override
    public ug fallDistance(int n2) {
        this.delegate.x1(n2);
        return this;
    }

    @Override
    public ug lookAt(Supplier<Location> supplier) {
        this.delegate.c(supplier == null ? null : navigator -> (Location)supplier.get());
        return this;
    }

    @Override
    public ug clearLookAt() {
        this.delegate.c((Function<Navigator, Location>)null);
        return this;
    }

    @Override
    public ug pathDistanceMargin(double d2) {
        this.delegate.k(d2);
        return this;
    }

    @Override
    public ug pathfinderType(um um2) {
        if (um2 == null) {
            throw new IllegalArgumentException("pathfinder type cannot be null");
        }
        switch (um2) {
            default: {
                throw new MatchException(null, null);
            }
            case MINECRAFT: 
        }
        this.delegate.a(PathfinderType.MINECRAFT);
        return this;
    }

    @Override
    public ug range(float f2) {
        this.delegate.e(f2);
        return this;
    }

    @Override
    public ug speedModifier(float f2) {
        this.delegate.g(f2);
        return this;
    }

    @Override
    public ug stationaryTicks(int n2) {
        this.delegate.y0(n2);
        return this;
    }

    @Override
    public ug straightLineTargetingDistance(float f2) {
        this.delegate.h(f2);
        return this;
    }

    @Override
    public ug stuckAction(Object object) {
        if (object == null || object instanceof StuckAction) {
            this.delegate.a((StuckAction)object);
            return this;
        }
        throw new IllegalArgumentException("unsupported stuck action: " + object.getClass().getName());
    }

    @Override
    public ug updatePathRate(int n2) {
        this.delegate.y1(n2);
        return this;
    }

    @Override
    public ug useNewPathfinder(boolean bl2) {
        this.delegate.t(bl2);
        return this;
    }
}

