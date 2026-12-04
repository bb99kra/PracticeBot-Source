/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.npc;

import com.sheldera.practicebot.x.nL;

public final class RemoveReason
extends Enum<RemoveReason> {
    public static final /* enum */ RemoveReason DESTROYED;
    public static final /* enum */ RemoveReason REMOVAL;
    private static final /* synthetic */ RemoveReason[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public static RemoveReason[] values() {
        return (RemoveReason[])$VALUES.clone();
    }

    public static RemoveReason valueOf(String string) {
        return Enum.valueOf(RemoveReason.class, string);
    }

    private static /* synthetic */ RemoveReason[] $values() {
        return new RemoveReason[]{DESTROYED, REMOVAL};
    }

    static {
        $e$0 = nL.h("yaYrOs0c89Ra", -2042708673);
        $e$1 = nL.h("XgnRxOUG4g==", 329904757);
        DESTROYED = new RemoveReason();
        REMOVAL = new RemoveReason();
        $VALUES = RemoveReason.$values();
    }
}

