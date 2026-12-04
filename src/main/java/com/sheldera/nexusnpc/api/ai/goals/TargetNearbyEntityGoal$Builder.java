/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.ai.goals.TargetNearbyEntityGoal;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Set;
import java.util.function.Function;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public class TargetNearbyEntityGoal$Builder {
    private boolean apU;
    private Function<Entity, Boolean> filter = entity -> false;
    private final NPC apY;
    private double radius = 10.0;

    public TargetNearbyEntityGoal$Builder(NPC nPC) {
        this.apY = nPC;
    }

    public TargetNearbyEntityGoal$Builder u(boolean bl2) {
        this.apU = bl2;
        return this;
    }

    public TargetNearbyEntityGoal jq() {
        return new TargetNearbyEntityGoal(this.apY, this.apU, this.radius, this.filter);
    }

    public TargetNearbyEntityGoal$Builder m(double d2) {
        this.radius = d2;
        return this;
    }

    public TargetNearbyEntityGoal$Builder d(Function<Entity, Boolean> function) {
        this.filter = function;
        return this;
    }

    public TargetNearbyEntityGoal$Builder c(Set<EntityType> set) {
        this.filter = entity -> set.contains(entity.getType());
        return this;
    }
}

