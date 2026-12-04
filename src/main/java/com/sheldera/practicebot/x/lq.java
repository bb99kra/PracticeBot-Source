/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.practicebot.x;

import org.bukkit.entity.EntityType;

class lq {
    static final /* synthetic */ int[] bNP;

    static {
        bNP = new int[EntityType.values().length];
        try {
            lq.bNP[EntityType.BAT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lq.bNP[EntityType.BLAZE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lq.bNP[EntityType.ENDER_DRAGON.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lq.bNP[EntityType.WITHER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

