/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.vU;
import org.bukkit.Material;

class vx {
    static final /* synthetic */ int[] dDf;
    static final /* synthetic */ int[] dDg;

    static {
        dDg = new int[Material.values().length];
        try {
            vx.dDg[Material.COBWEB.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vx.dDg[Material.WATER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dDf = new int[vU.values().length];
        try {
            vx.dDf[vU.MELEE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vx.dDf[vU.PROJECTILE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vx.dDf[vU.COBWEB.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vx.dDf[vU.LAVA.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vx.dDf[vU.WATER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

