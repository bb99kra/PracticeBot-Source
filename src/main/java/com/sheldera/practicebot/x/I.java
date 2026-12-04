/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.J;
import com.sheldera.practicebot.x.aq;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class I {
    private static final long[] ea = new long[0];
    private static final J eb = new J(aq.k0, aq.k1);

    private I() {
    }

    private static int s(int n2) {
        return n2;
    }

    public static long[] v(int n2) {
        return eb.w(I.s(n2));
    }

    public static long[] o(long[] lArray, long[] lArray2) {
        if (lArray != null) {
            eb.o(lArray);
        }
        return lArray2;
    }

    public static long[] m(long[] lArray) {
        long[] lArray2 = I.v(lArray.length);
        I.c(lArray, 0, lArray2, 0, lArray.length);
        return lArray2;
    }

    public static void d(long[] lArray, long[] lArray2, int n2) {
        I.c(lArray, 0, lArray2, n2, lArray.length);
    }

    public static void b(long[] lArray, int n2, long[] lArray2, int n3, int n4) {
        I.c(lArray, n2, lArray2, n3, n4);
    }

    public static void e(long[] lArray, int n2, long[] lArray2) {
        I.c(lArray, n2, lArray2, 0, lArray2.length);
    }

    public static long[] e(long[] lArray, long[] lArray2, int n2) {
        long[] lArray3 = I.v(lArray.length + lArray2.length);
        I.c(lArray, 0, lArray3, 0, n2);
        I.c(lArray2, 0, lArray3, n2, lArray2.length);
        I.c(lArray, n2, lArray3, n2 + lArray2.length, lArray.length - n2);
        eb.o(lArray);
        return lArray3;
    }

    public static long[] e(long[] lArray, int n2, int n3) {
        long[] lArray2 = I.v(lArray.length - n3);
        I.c(lArray, 0, lArray2, 0, n2);
        I.c(lArray, n2 + n3, lArray2, n2, lArray2.length - n2);
        eb.o(lArray);
        return lArray2;
    }

    public static void c(long[] lArray, int n2, long[] lArray2, int n3, int n4) {
        if (n4 < 10) {
            for (int i2 = 0; i2 < n4; ++i2) {
                lArray2[n3 + i2] = lArray[n2 + i2];
            }
        } else {
            System.arraycopy(lArray, n2, lArray2, n3, n4);
        }
    }

    public static void a(long[] lArray, ObjectOutput objectOutput) {
        objectOutput.writeInt(lArray.length);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            objectOutput.writeLong(lArray[i2]);
        }
    }

    public static long[] c(ObjectInput objectInput) {
        int n2 = objectInput.readInt();
        long[] lArray = eb.w(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            lArray[i2] = objectInput.readLong();
        }
        return lArray;
    }

    static /* synthetic */ long[] aS() {
        return ea;
    }
}

