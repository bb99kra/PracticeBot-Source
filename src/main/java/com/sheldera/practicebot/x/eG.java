/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.eD;
import com.sheldera.practicebot.x.nL;
import java.util.Locale;

final class eG
extends Enum<eG> {
    public static final /* enum */ eG ANY_CLICK;
    public static final /* enum */ eG LEFT_CLICK;
    public static final /* enum */ eG RIGHT_CLICK;
    private static final /* synthetic */ eG[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public static eG[] values() {
        return (eG[])$VALUES.clone();
    }

    public static eG valueOf(String string) {
        return Enum.valueOf(eG.class, string);
    }

    static eG parse(String string) {
        if (string == null) {
            return null;
        }
        String string2 = eD.normalize(string);
        for (eG eG2 : eG.values()) {
            if (!eG2.name().toLowerCase(Locale.ROOT).equals(string2)) continue;
            return eG2;
        }
        return null;
    }

    private static /* synthetic */ eG[] $values() {
        return new eG[]{ANY_CLICK, LEFT_CLICK, RIGHT_CLICK};
    }

    static {
        $e$0 = nL.h("GLsecNEWI/uI", -1291533390);
        $e$1 = nL.h("yxaoBe98p98ecA==", 2082201124);
        $e$2 = nL.h("59ebqpSEMzilitY=", -10400466);
        ANY_CLICK = new eG();
        LEFT_CLICK = new eG();
        RIGHT_CLICK = new eG();
        $VALUES = eG.$values();
    }
}

