/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.practicebot.x;

import org.bukkit.entity.EntityType;

public class iT {
    static final /* synthetic */ int[] bph;

    static {
        bph = new int[EntityType.values().length];
        try {
            iT.bph[EntityType.PHANTOM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iT.bph[EntityType.ENDER_DRAGON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

