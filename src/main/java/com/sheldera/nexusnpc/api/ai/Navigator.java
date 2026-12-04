/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.EntityTarget;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public interface Navigator {
    public void cancelNavigation();

    public void a(CancelReason var1);

    public boolean c(Location var1);

    public boolean a(Location var1, NavigatorParameters var2);

    public NavigatorParameters iI();

    public EntityTarget iJ();

    public NavigatorParameters iK();

    public NPC getNPC();

    public PathStrategy iL();

    public Location getTargetAsLocation();

    public TargetType getTargetType();

    public boolean isNavigating();

    public boolean iH();

    public void q(boolean var1);

    public void a(Entity var1, boolean var2);

    public void d(Location var1);

    public void b(Entity var1, boolean var2);

    public void a(Function<NavigatorParameters, PathStrategy> var1);

    public void a(Iterable<Vector> var1);

    public void setTarget(Location var1);
}

