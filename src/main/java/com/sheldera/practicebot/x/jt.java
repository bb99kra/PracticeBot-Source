/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class jt
extends Enum<jt> {
    public static final /* enum */ jt ADD_OR_MODIFY;
    public static final /* enum */ jt REMOVE;
    public static final /* enum */ jt UPDATE;
    private final int value;
    private static final /* synthetic */ jt[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public static jt[] values() {
        return (jt[])$VALUES.clone();
    }

    public static jt valueOf(String string) {
        return Enum.valueOf(jt.class, string);
    }

    private jt(int n3) {
        this.value = n3;
    }

    public int getValue() {
        return this.value;
    }

    private static /* synthetic */ jt[] $values() {
        return new jt[]{ADD_OR_MODIFY, REMOVE, UPDATE};
    }

    static {
        $e$0 = nL.h("RMdos1lT5RUSRwLLLg==", -1758450133);
        $e$1 = nL.h("PRWqk6dM", 1731685349);
        $e$2 = nL.h("Ubpn8Rnp", -1403022006);
        ADD_OR_MODIFY = new jt(0);
        REMOVE = new jt(1);
        UPDATE = new jt(2);
        $VALUES = jt.$values();
    }
}

