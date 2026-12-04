/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.sR;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class sT {
    private final Map<UUID, sR> deA = new ConcurrentHashMap<UUID, sR>();

    public sR aq(UUID uUID2) {
        return this.deA.computeIfAbsent(uUID2, uUID -> new sR());
    }

    public sR b(UUID uUID, Function<UUID, sR> function) {
        return this.deA.computeIfAbsent(uUID, function);
    }

    public sR ar(UUID uUID) {
        return this.deA.get(uUID);
    }

    public void ap(UUID uUID) {
        this.deA.remove(uUID);
    }
}

