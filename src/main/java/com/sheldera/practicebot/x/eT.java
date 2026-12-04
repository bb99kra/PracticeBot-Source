/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

final class eT
extends Enum<eT> {
    public static final /* enum */ eT PASS;
    public static final /* enum */ eT INFO;
    public static final /* enum */ eT WARN;
    public static final /* enum */ eT FAIL;
    private static final /* synthetic */ eT[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public static eT[] values() {
        return (eT[])$VALUES.clone();
    }

    public static eT valueOf(String string) {
        return Enum.valueOf(eT.class, string);
    }

    private static /* synthetic */ eT[] $values() {
        return new eT[]{PASS, INFO, WARN, FAIL};
    }

    static {
        $e$0 = nL.h("uB2nQA==", -673273798);
        $e$1 = nL.h("1zATcQ==", 1924763485);
        $e$2 = nL.h("IV6WSA==", 303042288);
        $e$3 = nL.h("ZKe1GA==", -1458106667);
        PASS = new eT();
        INFO = new eT();
        WARN = new eT();
        FAIL = new eT();
        $VALUES = eT.$values();
    }
}

