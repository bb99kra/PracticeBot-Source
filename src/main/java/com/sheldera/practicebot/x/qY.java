/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Pose
 */
package com.sheldera.practicebot.x;

import org.bukkit.entity.Pose;

class qY {
    static final /* synthetic */ int[] cMD;

    static {
        cMD = new int[Pose.values().length];
        try {
            qY.cMD[Pose.SNEAKING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qY.cMD[Pose.SLEEPING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qY.cMD[Pose.SWIMMING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qY.cMD[Pose.FALL_FLYING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qY.cMD[Pose.SPIN_ATTACK.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

