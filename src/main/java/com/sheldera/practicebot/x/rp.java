/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

final class rp {
    final int cPm;
    final Set<UUID> cPn = ConcurrentHashMap.newKeySet();

    rp(int n2) {
        this.cPm = n2;
    }
}

