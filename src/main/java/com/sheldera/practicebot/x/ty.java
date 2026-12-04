/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.entity.EntityDamageEvent$DamageCause
 */
package com.sheldera.practicebot.x;

import org.bukkit.event.entity.EntityDamageEvent;

class ty {
    static final /* synthetic */ int[] dkP;

    static {
        dkP = new int[EntityDamageEvent.DamageCause.values().length];
        try {
            ty.dkP[EntityDamageEvent.DamageCause.ENTITY_ATTACK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ty.dkP[EntityDamageEvent.DamageCause.ENTITY_SWEEP_ATTACK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ty.dkP[EntityDamageEvent.DamageCause.PROJECTILE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

