/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class sQ {
    private final Map<UUID, float[]> cZt = new ConcurrentHashMap<UUID, float[]>();

    public float[] a(UUID uUID2, float f2, float f3) {
        return this.cZt.computeIfAbsent(uUID2, uUID -> new float[]{f2, f3});
    }

    public float[] a(UUID uUID, Function<UUID, float[]> function) {
        return this.cZt.computeIfAbsent(uUID, function);
    }

    public float[] ao(UUID uUID) {
        return this.cZt.get(uUID);
    }

    public void ap(UUID uUID) {
        this.cZt.remove(uUID);
    }
}

