/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class ic
extends Enum<ic> {
    public static final /* enum */ ic FAILED;
    public static final /* enum */ ic NOT_FOUND;
    public static final /* enum */ ic PENDING;
    public static final /* enum */ ic SUCCESS;
    public static final /* enum */ ic TOO_MANY_REQUESTS;
    private static final /* synthetic */ ic[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;

    public static ic[] values() {
        return (ic[])$VALUES.clone();
    }

    public static ic valueOf(String string) {
        return Enum.valueOf(ic.class, string);
    }

    private static /* synthetic */ ic[] $values() {
        return new ic[]{FAILED, NOT_FOUND, PENDING, SUCCESS, TOO_MANY_REQUESTS};
    }

    static {
        $e$0 = nL.h("DcREeQnG", 1997888185);
        $e$1 = nL.h("0f4tU5gUBYzW", 2039925035);
        $e$2 = nL.h("lcRYU7cBxw==", 414071222);
        $e$3 = nL.h("lqhirUitaw==", 1015154131);
        $e$4 = nL.h("aOJjjJwGf8xlZNn0MnXRX+4=", 621279935);
        FAILED = new ic();
        NOT_FOUND = new ic();
        PENDING = new ic();
        SUCCESS = new ic();
        TOO_MANY_REQUESTS = new ic();
        $VALUES = ic.$values();
    }
}

