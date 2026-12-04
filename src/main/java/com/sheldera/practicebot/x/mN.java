/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.inventory.InventoryType
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.jZ;
import com.sheldera.practicebot.x.kb;
import com.sheldera.practicebot.x.ld;
import org.bukkit.event.inventory.InventoryType;

public class mN {
    public static final /* synthetic */ int[] bVA;
    public static final /* synthetic */ int[] bVB;
    public static final /* synthetic */ int[] bVC;
    public static final /* synthetic */ int[] bVD;

    static {
        bVD = new int[InventoryType.values().length];
        try {
            mN.bVD[InventoryType.ANVIL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.BARREL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.BEACON.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.BLAST_FURNACE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.BREWING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.CARTOGRAPHY.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.CHEST.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.PLAYER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.CRAFTING.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.CREATIVE.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.DISPENSER.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.DROPPER.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.ENCHANTING.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.ENDER_CHEST.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.FURNACE.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.GRINDSTONE.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.HOPPER.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.LECTERN.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.LOOM.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.MERCHANT.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.SHULKER_BOX.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.SMITHING.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.SMITHING_NEW.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.SMOKER.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.STONECUTTER.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.WORKBENCH.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.CHISELED_BOOKSHELF.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.CRAFTER.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.JUKEBOX.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVD[InventoryType.COMPOSTER.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bVC = new int[ld.values().length];
        try {
            mN.bVC[ld.GROUND.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVC[ld.WALL_CLIMB.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bVB = new int[kb.values().length];
        try {
            mN.bVB[kb.STANDING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVB[kb.SITTING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVB[kb.PANIC.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bVA = new int[jZ.values().length];
        try {
            mN.bVA[jZ.IDLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVA[jZ.ROLLING_UP.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVA[jZ.ROLLING_OUT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mN.bVA[jZ.SCARED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

