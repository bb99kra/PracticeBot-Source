/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 */
package com.sheldera.nexusnpc.api.ai;

import org.bukkit.entity.Entity;

public interface EntityTarget {
    public Entity getTarget();

    public boolean isAggressive();
}

