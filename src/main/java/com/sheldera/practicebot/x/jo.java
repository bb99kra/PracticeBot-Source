/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.util.EnumSet;
import java.util.Set;

public final class jo
extends Enum<jo> {
    public static final /* enum */ jo CAPE;
    public static final /* enum */ jo HAT;
    public static final /* enum */ jo JACKET;
    public static final /* enum */ jo LEFT_PANTS;
    public static final /* enum */ jo LEFT_SLEEVE;
    public static final /* enum */ jo RIGHT_PANTS;
    public static final /* enum */ jo RIGHT_SLEEVE;
    int flag;
    private static final /* synthetic */ jo[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;

    public static jo[] values() {
        return (jo[])$VALUES.clone();
    }

    public static jo valueOf(String string) {
        return Enum.valueOf(jo.class, string);
    }

    private jo(int n3) {
        this.flag = 1 << n3;
    }

    public static Set<jo> fromByte(byte by2) {
        EnumSet<jo> enumSet = EnumSet.noneOf(jo.class);
        for (jo jo2 : jo.values()) {
            if ((by2 & jo2.flag) != 0) continue;
            enumSet.add(jo2);
        }
        return enumSet;
    }

    public static byte toByte(Set<jo> set) {
        byte by2 = 0;
        for (jo jo2 : set) {
            by2 = (byte)(by2 | jo2.flag);
        }
        return by2;
    }

    private static /* synthetic */ jo[] $values() {
        return new jo[]{CAPE, HAT, JACKET, LEFT_PANTS, LEFT_SLEEVE, RIGHT_PANTS, RIGHT_SLEEVE};
    }

    static {
        $e$0 = nL.h("zzSV3w==", -1224562204);
        $e$1 = nL.h("RqWl", -2087010723);
        $e$2 = nL.h("TKFuivkn", -1573666240);
        $e$3 = nL.h("Ra+fh0IlijLmbQ==", 496759908);
        $e$4 = nL.h("MQfeQV3oqG/W3ig=", -128083311);
        $e$5 = nL.h("SBQzaeRraQMmXpE=", -1743668143);
        $e$6 = nL.h("K0jTRrt0Uux/s8fU", -228557116);
        CAPE = new jo(0);
        HAT = new jo(6);
        JACKET = new jo(1);
        LEFT_PANTS = new jo(4);
        LEFT_SLEEVE = new jo(2);
        RIGHT_PANTS = new jo(5);
        RIGHT_SLEEVE = new jo(3);
        $VALUES = jo.$values();
    }
}

