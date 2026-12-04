/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.practicebot.x.nL;

public final class NexusTrigger
extends Enum<NexusTrigger> {
    public static final /* enum */ NexusTrigger ANY_CLICK;
    public static final /* enum */ NexusTrigger LEFT_CLICK;
    public static final /* enum */ NexusTrigger RIGHT_CLICK;
    private static final /* synthetic */ NexusTrigger[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public static NexusTrigger[] values() {
        return (NexusTrigger[])$VALUES.clone();
    }

    public static NexusTrigger valueOf(String string) {
        return Enum.valueOf(NexusTrigger.class, string);
    }

    private static /* synthetic */ NexusTrigger[] $values() {
        return new NexusTrigger[]{ANY_CLICK, LEFT_CLICK, RIGHT_CLICK};
    }

    static {
        $e$0 = nL.h("L2i9xoxX0z0K", 1268610570);
        $e$1 = nL.h("//c3Ul929R93mQ==", 1412563820);
        $e$2 = nL.h("A7EFINEy/D+N+Q4=", -1225094902);
        ANY_CLICK = new NexusTrigger();
        LEFT_CLICK = new NexusTrigger();
        RIGHT_CLICK = new NexusTrigger();
        $VALUES = NexusTrigger.$values();
    }
}

