/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.inventory.InventoryAction
 *  org.bukkit.event.inventory.InventoryType
 */
package com.sheldera.nexusnpc.api.gui;

import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryType;

class InventoryMenu$1 {
    static final /* synthetic */ int[] aCa;
    static final /* synthetic */ int[] aCb;

    static {
        aCb = new int[InventoryAction.values().length];
        try {
            InventoryMenu$1.aCb[InventoryAction.COLLECT_TO_CURSOR.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCb[InventoryAction.DROP_ONE_SLOT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCb[InventoryAction.DROP_ALL_SLOT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCb[InventoryAction.DROP_ONE_CURSOR.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCb[InventoryAction.DROP_ALL_CURSOR.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCb[InventoryAction.UNKNOWN.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aCa = new int[InventoryType.values().length];
        try {
            InventoryMenu$1.aCa[InventoryType.CHEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.ANVIL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.BLAST_FURNACE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.CARTOGRAPHY.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.FURNACE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.GRINDSTONE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.SMITHING.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.SMOKER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.BARREL.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.ENDER_CHEST.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.SHULKER_BOX.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.BEACON.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.LECTERN.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.BREWING.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.HOPPER.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.DISPENSER.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.DROPPER.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.ENCHANTING.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.STONECUTTER.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.LOOM.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.PLAYER.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryMenu$1.aCa[InventoryType.WORKBENCH.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

