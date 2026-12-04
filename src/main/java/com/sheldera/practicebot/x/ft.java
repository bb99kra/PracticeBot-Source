/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.util.Locale;

final class ft
extends Enum<ft> {
    public static final /* enum */ ft RENAME;
    public static final /* enum */ ft SKIP;
    private static final /* synthetic */ ft[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public static ft[] values() {
        return (ft[])$VALUES.clone();
    }

    public static ft valueOf(String string) {
        return Enum.valueOf(ft.class, string);
    }

    static ft parse(String string) {
        if (string == null) {
            return null;
        }
        try {
            return ft.valueOf(string.toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    private static /* synthetic */ ft[] $values() {
        return new ft[]{RENAME, SKIP};
    }

    static {
        $e$0 = nL.h("mNLiYLJV", 1124103550);
        $e$1 = nL.h("FVQCUQ==", -356519027);
        RENAME = new ft();
        SKIP = new ft();
        $VALUES = ft.$values();
    }
}

