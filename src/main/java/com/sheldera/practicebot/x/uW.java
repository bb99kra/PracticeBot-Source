/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.inventory.InventoryAction
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.uP;
import com.sheldera.practicebot.x.uR;
import org.bukkit.event.inventory.InventoryAction;

class uW {
    static final /* synthetic */ int[] dBd;
    static final /* synthetic */ int[] dBe;
    static final /* synthetic */ int[] dBf;
    static final /* synthetic */ int[] dBg;

    static {
        dBg = new int[InventoryAction.values().length];
        try {
            uW.dBg[InventoryAction.MOVE_TO_OTHER_INVENTORY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBg[InventoryAction.HOTBAR_SWAP.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBg[InventoryAction.COLLECT_TO_CURSOR.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dBf = new int[uP.values().length];
        try {
            uW.dBf[uP.DESPAWN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBf[uP.RESPAWN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBf[uP.NONE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dBe = new int[uR.values().length];
        try {
            uW.dBe[uR.NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBe[uR.BOT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBe[uR.REQUIRED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dBd = new int[nN.values().length];
        try {
            uW.dBd[nN.CPVP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBd[nN.MACE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBd[nN.CART.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBd[nN.UHC.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBd[nN.DUMMY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            uW.dBd[nN.NORMAL.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

