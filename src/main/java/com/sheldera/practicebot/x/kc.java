/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Ocelot$Type
 */
package com.sheldera.practicebot.x;

import org.bukkit.entity.Ocelot;

public class kc {
    public static final /* synthetic */ int[] buE;

    static {
        buE = new int[Ocelot.Type.values().length];
        try {
            kc.buE[Ocelot.Type.WILD_OCELOT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kc.buE[Ocelot.Type.BLACK_CAT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kc.buE[Ocelot.Type.RED_CAT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kc.buE[Ocelot.Type.SIAMESE_CAT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

