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

public class lZ {
    public static final /* synthetic */ int[] bRo;
    public static final /* synthetic */ int[] bRp;
    public static final /* synthetic */ int[] bRq;
    public static final /* synthetic */ int[] bRr;

    static {
        bRr = new int[InventoryType.values().length];
        try {
            lZ.bRr[InventoryType.ANVIL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.BARREL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.BEACON.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.BLAST_FURNACE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.BREWING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.CARTOGRAPHY.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.CHEST.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.PLAYER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.CRAFTING.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.CREATIVE.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.DISPENSER.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.DROPPER.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.ENCHANTING.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.ENDER_CHEST.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.FURNACE.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.GRINDSTONE.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.HOPPER.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.LECTERN.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.LOOM.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.MERCHANT.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.SHULKER_BOX.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.SMITHING.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.SMITHING_NEW.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.SMOKER.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.STONECUTTER.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.WORKBENCH.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.CHISELED_BOOKSHELF.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.CRAFTER.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.JUKEBOX.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRr[InventoryType.COMPOSTER.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bRq = new int[ld.values().length];
        try {
            lZ.bRq[ld.GROUND.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRq[ld.WALL_CLIMB.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bRp = new int[kb.values().length];
        try {
            lZ.bRp[kb.STANDING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRp[kb.SITTING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRp[kb.PANIC.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bRo = new int[jZ.values().length];
        try {
            lZ.bRo[jZ.IDLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRo[jZ.ROLLING_UP.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRo[jZ.ROLLING_OUT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lZ.bRo[jZ.SCARED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

