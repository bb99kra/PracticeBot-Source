/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class jn
extends Enum<jn> {
    public static final /* enum */ jn CHEST_1X9;
    public static final /* enum */ jn CHEST_2X9;
    public static final /* enum */ jn CHEST_3X9;
    public static final /* enum */ jn CHEST_4X9;
    public static final /* enum */ jn DEFAULT;
    public static final /* enum */ jn TRADER;
    final int editSlotIndex;
    final int inventorySize;
    final int nextSlotIndex;
    final int prevSlotIndex;
    private static final /* synthetic */ jn[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;

    public static jn[] values() {
        return (jn[])$VALUES.clone();
    }

    public static jn valueOf(String string) {
        return Enum.valueOf(jn.class, string);
    }

    private jn(int n3) {
        this(n3, n3 - 9 + 3, n3 - 9 + 4, n3 - 9 + 5);
    }

    private jn(int n3, int n4, int n5, int n6) {
        this.inventorySize = n3;
        this.prevSlotIndex = n4;
        this.editSlotIndex = n5;
        this.nextSlotIndex = n6;
    }

    public int getInventorySize() {
        return this.inventorySize;
    }

    public int getNextSlotIndex() {
        return this.nextSlotIndex;
    }

    public int getPreviousSlotIndex() {
        return this.prevSlotIndex;
    }

    private static /* synthetic */ jn[] $values() {
        return new jn[]{CHEST_1X9, CHEST_2X9, CHEST_3X9, CHEST_4X9, DEFAULT, TRADER};
    }

    static {
        $e$0 = nL.h("Xze2AgKa/Ypo", -2010794489);
        $e$1 = nL.h("s8DhTMtI9JCK", -744161852);
        $e$2 = nL.h("B6YxkZvBngkr", -1517728708);
        $e$3 = nL.h("62Qem9N8zdpM", 1132436549);
        $e$4 = nL.h("5JSyWW5aCg==", -1353871593);
        $e$5 = nL.h("Af0kPxVM", -1103235700);
        CHEST_1X9 = new jn(9, 7, 6, 8);
        CHEST_2X9 = new jn(18);
        CHEST_3X9 = new jn(27);
        CHEST_4X9 = new jn(36);
        DEFAULT = new jn(45);
        TRADER = new jn(45);
        $VALUES = jn.$values();
    }
}

