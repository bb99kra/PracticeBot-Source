/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class jZ
extends Enum<jZ> {
    public static final /* enum */ jZ IDLE;
    public static final /* enum */ jZ ROLLING_OUT;
    public static final /* enum */ jZ ROLLING_UP;
    public static final /* enum */ jZ SCARED;
    private static final /* synthetic */ jZ[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public static jZ[] values() {
        return (jZ[])$VALUES.clone();
    }

    public static jZ valueOf(String string) {
        return Enum.valueOf(jZ.class, string);
    }

    private static /* synthetic */ jZ[] $values() {
        return new jZ[]{IDLE, ROLLING_OUT, ROLLING_UP, SCARED};
    }

    static {
        $e$0 = nL.h("mUOdJA==", -1028994073);
        $e$1 = nL.h("Kikva3O3iLXUREI=", -649639011);
        $e$2 = nL.h("rYWVtWjq1m5olQ==", -2024206376);
        $e$3 = nL.h("Nd2Ns+GV", -1727100664);
        IDLE = new jZ();
        ROLLING_OUT = new jZ();
        ROLLING_UP = new jZ();
        SCARED = new jZ();
        $VALUES = jZ.$values();
    }
}

