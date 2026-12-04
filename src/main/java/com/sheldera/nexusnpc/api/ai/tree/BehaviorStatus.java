/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.practicebot.x.nL;

public final class BehaviorStatus
extends Enum<BehaviorStatus> {
    public static final /* enum */ BehaviorStatus FAILURE;
    public static final /* enum */ BehaviorStatus RESET_AND_REMOVE;
    public static final /* enum */ BehaviorStatus RUNNING;
    public static final /* enum */ BehaviorStatus SUCCESS;
    private static final /* synthetic */ BehaviorStatus[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public static BehaviorStatus[] values() {
        return (BehaviorStatus[])$VALUES.clone();
    }

    public static BehaviorStatus valueOf(String string) {
        return Enum.valueOf(BehaviorStatus.class, string);
    }

    private static /* synthetic */ BehaviorStatus[] $values() {
        return new BehaviorStatus[]{FAILURE, RESET_AND_REMOVE, RUNNING, SUCCESS};
    }

    static {
        $e$0 = nL.h("uHIhQz55qw==", 451443771);
        $e$1 = nL.h("rnwSU5MbWWyiapQDNkHYyg==", 1793704634);
        $e$2 = nL.h("igw0H3caYA==", 171964261);
        $e$3 = nL.h("Fs/JWepLsQ==", -731695809);
        FAILURE = new BehaviorStatus();
        RESET_AND_REMOVE = new BehaviorStatus();
        RUNNING = new BehaviorStatus();
        SUCCESS = new BehaviorStatus();
        $VALUES = BehaviorStatus.$values();
    }
}

