/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class qp {
    private static final long cIs = 50L;

    private qp() {
    }

    static int bl(long l2) {
        if (l2 <= 0L) {
            return 0;
        }
        long l3 = (l2 + 50L - 1L) / 50L;
        return (int)Math.min(Integer.MAX_VALUE, l3);
    }

    static long c(long l2, long l3, long l4) {
        long l5;
        long l6 = Math.max(0L, l4);
        try {
            l5 = Math.addExact(l3, l6);
        }
        catch (ArithmeticException arithmeticException) {
            l5 = Long.MAX_VALUE;
        }
        return Math.max(l2, l5);
    }

    static boolean e(long l2, long l3, int n2) {
        return l2 < l3 || n2 > 0;
    }
}

