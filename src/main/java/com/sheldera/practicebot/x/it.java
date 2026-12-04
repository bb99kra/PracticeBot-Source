/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.block.Action
 */
package com.sheldera.practicebot.x;

import org.bukkit.event.block.Action;

public class it {
    public static final /* synthetic */ int[] bod;

    static {
        bod = new int[Action.values().length];
        try {
            it.bod[Action.RIGHT_CLICK_BLOCK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            it.bod[Action.RIGHT_CLICK_AIR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            it.bod[Action.LEFT_CLICK_BLOCK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            it.bod[Action.LEFT_CLICK_AIR.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

