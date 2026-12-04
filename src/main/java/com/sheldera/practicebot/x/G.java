/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.H;
import com.sheldera.practicebot.x.aq;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class G {
    private static final byte[] dV = new byte[0];
    private static final H dW = new H(aq.k0, aq.k1);

    private G() {
    }

    private static int s(int n2) {
        return n2 + 7 & 0xFFFFFFF8;
    }

    public static byte[] ao(int n2) {
        return dW.ap(G.s(n2));
    }

    public static byte[] a(byte[] byArray, byte[] byArray2) {
        if (byArray != null) {
            dW.c(byArray);
        }
        return byArray2;
    }

    public static byte[] b(byte[] byArray) {
        byte[] byArray2 = G.ao(byArray.length);
        G.f(byArray, 0, byArray2, 0, byArray.length);
        return byArray2;
    }

    public static byte[] d(byte[] byArray, int n2, int n3) {
        byte[] byArray2 = byArray;
        if (n3 > byArray.length) {
            byArray2 = G.ao(n3);
            G.d(byArray, 0, byArray2, 0, n2);
        }
        G.d(byArray, n2, byArray2, n2 + 1, n3 - 1 - n2);
        return byArray2;
    }

    public static byte[] e(byte[] byArray, int n2, int n3) {
        int n4 = G.s(n3);
        byte[] byArray2 = byArray;
        if (n4 < byArray.length) {
            byArray2 = dW.ap(n4);
            G.c(byArray, 0, byArray2, 0, n2);
        }
        if (n2 < byArray.length - 1) {
            G.c(byArray, n2 + 1, byArray2, n2, n3 - n2);
        }
        return byArray2;
    }

    private static void c(byte[] byArray, int n2, byte[] byArray2, int n3, int n4) {
        if (n4 >= 7) {
            System.arraycopy(byArray, n2, byArray2, n3, n4);
        } else {
            for (int i2 = 0; i2 < n4; ++i2) {
                byArray2[n3 + i2] = byArray[n2 + i2];
            }
        }
    }

    private static void d(byte[] byArray, int n2, byte[] byArray2, int n3, int n4) {
        if (n4 >= 7) {
            System.arraycopy(byArray, n2, byArray2, n3, n4);
        } else {
            for (int i2 = n4 - 1; i2 >= 0; --i2) {
                byArray2[n3 + i2] = byArray[n2 + i2];
            }
        }
    }

    public static void a(byte[] byArray, byte[] byArray2, int n2) {
        G.f(byArray, 0, byArray2, n2, byArray.length);
    }

    public static void e(byte[] byArray, int n2, byte[] byArray2, int n3, int n4) {
        G.f(byArray, n2, byArray2, n3, n4);
    }

    public static void a(byte[] byArray, int n2, byte[] byArray2) {
        G.f(byArray, n2, byArray2, 0, byArray2.length);
    }

    public static byte[] b(byte[] byArray, byte[] byArray2, int n2) {
        byte[] byArray3 = G.ao(byArray.length + byArray2.length);
        G.f(byArray, 0, byArray3, 0, n2);
        G.f(byArray2, 0, byArray3, n2, byArray2.length);
        G.f(byArray, n2, byArray3, n2 + byArray2.length, byArray.length - n2);
        dW.c(byArray);
        return byArray3;
    }

    public static byte[] f(byte[] byArray, int n2, int n3) {
        byte[] byArray2 = G.ao(byArray.length - n3);
        G.f(byArray, 0, byArray2, 0, n2);
        G.f(byArray, n2 + n3, byArray2, n2, byArray2.length - n2);
        dW.c(byArray);
        return byArray2;
    }

    public static void f(byte[] byArray, int n2, byte[] byArray2, int n3, int n4) {
        if (n4 < 10) {
            for (int i2 = 0; i2 < n4; ++i2) {
                byArray2[n3 + i2] = byArray[n2 + i2];
            }
        } else {
            System.arraycopy(byArray, n2, byArray2, n3, n4);
        }
    }

    public static void a(byte[] byArray, ObjectOutput objectOutput) {
        objectOutput.writeInt(byArray.length);
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            objectOutput.writeByte(byArray[i2]);
        }
    }

    public static byte[] b(ObjectInput objectInput) {
        int n2 = objectInput.readInt();
        byte[] byArray = dW.ap(n2);
        objectInput.readFully(byArray);
        return byArray;
    }

    static /* synthetic */ byte[] aR() {
        return dV;
    }
}

