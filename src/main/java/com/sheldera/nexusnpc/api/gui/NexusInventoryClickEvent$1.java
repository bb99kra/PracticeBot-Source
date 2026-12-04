/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.inventory.InventoryAction
 */
package com.sheldera.nexusnpc.api.gui;

import org.bukkit.event.inventory.InventoryAction;

class NexusInventoryClickEvent$1 {
    static final /* synthetic */ int[] aCM;

    static {
        aCM = new int[InventoryAction.values().length];
        try {
            NexusInventoryClickEvent$1.aCM[InventoryAction.PICKUP_ONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NexusInventoryClickEvent$1.aCM[InventoryAction.PICKUP_SOME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NexusInventoryClickEvent$1.aCM[InventoryAction.PICKUP_HALF.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NexusInventoryClickEvent$1.aCM[InventoryAction.PICKUP_ALL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NexusInventoryClickEvent$1.aCM[InventoryAction.PLACE_ALL.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NexusInventoryClickEvent$1.aCM[InventoryAction.PLACE_SOME.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NexusInventoryClickEvent$1.aCM[InventoryAction.PLACE_ONE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

