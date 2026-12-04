/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;

class gW {
    static final /* synthetic */ int[] bfF;

    static {
        bfF = new int[Equipment$EquipmentSlot.values().length];
        try {
            gW.bfF[Equipment$EquipmentSlot.BOOTS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gW.bfF[Equipment$EquipmentSlot.LEGGINGS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gW.bfF[Equipment$EquipmentSlot.CHESTPLATE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

