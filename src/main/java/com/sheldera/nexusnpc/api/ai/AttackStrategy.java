/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.LivingEntity
 */
package com.sheldera.nexusnpc.api.ai;

import org.bukkit.entity.LivingEntity;

public interface AttackStrategy {
    public boolean handle(LivingEntity var1, LivingEntity var2);
}

