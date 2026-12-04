/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.vs;

final class vr {
    private vr() {
    }

    static vs a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, long l2, long l3) {
        if (bl3) {
            return vs.YIELD_SURVIVAL;
        }
        if (!bl2 || !bl5) {
            return vs.ABORT;
        }
        if (!bl4) {
            return vs.WAIT_REACTION;
        }
        if (bl6) {
            return vs.EXECUTE;
        }
        if (l3 > 0L && l2 > l3) {
            return vs.ABORT;
        }
        return vs.AIM;
    }

    static long ai(long l2, long l3) {
        if (l2 < 0L || l3 < 1L) {
            throw new IllegalArgumentException("invalid placement aim window");
        }
        if (l2 > Long.MAX_VALUE - l3) {
            return Long.MAX_VALUE;
        }
        return l2 + l3;
    }

    static boolean a(boolean bl2, boolean bl3, int n2, int n3, int n4) {
        if (!bl2) {
            return false;
        }
        if (!bl3) {
            return true;
        }
        return Math.abs(n2) > 1 || Math.abs(n3) > 1 || Math.abs(n4) > 1;
    }
}

