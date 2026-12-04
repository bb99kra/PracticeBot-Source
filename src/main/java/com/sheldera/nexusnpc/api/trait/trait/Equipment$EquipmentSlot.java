/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.EquipmentSlot
 */
package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.practicebot.x.nL;
import org.bukkit.inventory.EquipmentSlot;

public final class Equipment$EquipmentSlot
extends Enum<Equipment$EquipmentSlot> {
    public static final /* enum */ Equipment$EquipmentSlot BODY;
    public static final /* enum */ Equipment$EquipmentSlot BOOTS;
    public static final /* enum */ Equipment$EquipmentSlot CHESTPLATE;
    public static final /* enum */ Equipment$EquipmentSlot HAND;
    public static final /* enum */ Equipment$EquipmentSlot HELMET;
    public static final /* enum */ Equipment$EquipmentSlot LEGGINGS;
    public static final /* enum */ Equipment$EquipmentSlot OFF_HAND;
    public static final /* enum */ Equipment$EquipmentSlot SADDLE;
    private final int index;
    private static final /* synthetic */ Equipment$EquipmentSlot[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;

    public static Equipment$EquipmentSlot[] values() {
        return (Equipment$EquipmentSlot[])$VALUES.clone();
    }

    public static Equipment$EquipmentSlot valueOf(String string) {
        return Enum.valueOf(Equipment$EquipmentSlot.class, string);
    }

    private Equipment$EquipmentSlot(int n3) {
        this.index = n3;
    }

    int getIndex() {
        return this.index;
    }

    public EquipmentSlot toBukkit() {
        switch (this.ordinal()) {
            case 0: {
                return EquipmentSlot.BODY;
            }
            case 7: {
                return EquipmentSlot.SADDLE;
            }
            case 1: {
                return EquipmentSlot.FEET;
            }
            case 2: {
                return EquipmentSlot.CHEST;
            }
            case 3: {
                return EquipmentSlot.HAND;
            }
            case 4: {
                return EquipmentSlot.HEAD;
            }
            case 5: {
                return EquipmentSlot.LEGS;
            }
            case 6: {
                return EquipmentSlot.OFF_HAND;
            }
        }
        return null;
    }

    private static /* synthetic */ Equipment$EquipmentSlot[] $values() {
        return new Equipment$EquipmentSlot[]{BODY, BOOTS, CHESTPLATE, HAND, HELMET, LEGGINGS, OFF_HAND, SADDLE};
    }

    static {
        $e$0 = nL.h("3mf4gQ==", -561827205);
        $e$1 = nL.h("kQVlzcg=", -1759082237);
        $e$2 = nL.h("9oOtOhMzQn535A==", 166833800);
        $e$3 = nL.h("z6q/aA==", 1283378837);
        $e$4 = nL.h("r69PlwI1", -803306884);
        $e$5 = nL.h("A+uujCPqj8k=", 1656350200);
        $e$6 = nL.h("ZJEfwIa1x6E=", -192560749);
        $e$7 = nL.h("uQ9mr0iD", -560765882);
        BODY = new Equipment$EquipmentSlot(6);
        BOOTS = new Equipment$EquipmentSlot(4);
        CHESTPLATE = new Equipment$EquipmentSlot(2);
        HAND = new Equipment$EquipmentSlot(0);
        HELMET = new Equipment$EquipmentSlot(1);
        LEGGINGS = new Equipment$EquipmentSlot(3);
        OFF_HAND = new Equipment$EquipmentSlot(5);
        SADDLE = new Equipment$EquipmentSlot(7);
        $VALUES = Equipment$EquipmentSlot.$values();
    }
}

