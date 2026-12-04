/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public class L {
    public static long aU() {
        long l2 = Runtime.getRuntime().totalMemory();
        long l3 = Runtime.getRuntime().freeMemory();
        long l4 = l2 - l3;
        return l4;
    }

    public static long a(String string, long l2, int n2) {
        long l3 = L.aU();
        System.out.println(string + ": " + (l3 - l2) + "   per item: " + (n2 == 0 ? "NaN" : Long.valueOf((l3 - l2) / (long)n2)));
        return l3 - l2;
    }

    public static long a(int n2, long l2) {
        long l3 = 0L;
        for (int i2 = 0; i2 < 5; ++i2) {
            l3 = L.a("MemTree", l2, n2);
            System.gc();
            try {
                Thread.sleep(100L);
                continue;
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
        return l3;
    }
}

