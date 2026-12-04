/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.F;
import com.sheldera.practicebot.x.aq;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.lang.reflect.Array;

public class E {
    private static final Object[] dQ = new Object[0];
    private static final F dR = new F(aq.k0, aq.k1);

    private E() {
    }

    public static int s(int n2) {
        int n3 = n2 + aq.j0;
        int n4 = aq.i0 * 2;
        n3 = n3 / n4 * n4;
        return n3;
    }

    public static <T> T[] a(T[] TArray, int n2) {
        T[] TArray2 = E.am(n2);
        System.arraycopy(TArray, 0, TArray2, 0, TArray.length);
        dR.b(TArray);
        return TArray2;
    }

    public static <T> T[] b(T[] TArray, int n2) {
        Object[] objectArray = dR.an(n2);
        System.arraycopy(TArray, 0, objectArray, 0, TArray.length);
        dR.b(TArray);
        return objectArray;
    }

    public static <T> T[] am(int n2) {
        return dR.an(E.s(n2));
    }

    public static <T> T[] c(T[] TArray, int n2) {
        if (E.d(TArray, n2)) {
            return TArray;
        }
        return E.a(TArray, n2);
    }

    public static <T> T[] a(T[] TArray, T[] TArray2) {
        if (TArray != null) {
            dR.b(TArray);
        }
        return TArray2;
    }

    public static <T> T[] a(T[] TArray) {
        T[] TArray2 = E.am(TArray.length);
        System.arraycopy(TArray, 0, TArray2, 0, TArray.length);
        return TArray2;
    }

    private static <T> boolean d(T[] TArray, int n2) {
        return TArray.length >= n2;
    }

    public static <T> T[] e(T[] TArray, int n2) {
        int n3 = E.s(n2);
        if (TArray.length == n3) {
            return TArray;
        }
        Object[] objectArray = dR.an(n3);
        System.arraycopy(TArray, 0, objectArray, 0, n3);
        dR.b(TArray);
        return objectArray;
    }

    public static <T> void a(T[] TArray, int n2, T t2) {
        E.b(TArray, n2, TArray, n2 + 1, TArray.length - n2 - 1);
        TArray[n2] = t2;
    }

    public static <T> T[] a(T[] TArray, int n2, int n3) {
        T[] TArray2 = TArray;
        if (n3 > TArray.length) {
            TArray2 = E.am(n3);
            E.b(TArray, 0, TArray2, 0, n2);
        }
        E.b(TArray, n2, TArray2, n2 + 1, n3 - 1 - n2);
        return TArray2;
    }

    public static <T> void f(T[] TArray, int n2) {
        if (n2 < TArray.length - 1) {
            E.a(TArray, n2 + 1, TArray, n2, TArray.length - n2 - 1);
        }
    }

    public static <T> T[] b(T[] TArray, int n2, int n3) {
        int n4 = E.s(n3);
        Object[] objectArray = TArray;
        if (n4 < TArray.length) {
            objectArray = dR.an(n4);
            E.a(TArray, 0, objectArray, 0, n2);
        }
        E.a(TArray, n2 + 1, objectArray, n2, n3 - n2);
        return objectArray;
    }

    private static <T> void a(T[] TArray, int n2, T[] TArray2, int n3, int n4) {
        if (n4 >= 7) {
            System.arraycopy(TArray, n2, TArray2, n3, n4);
        } else {
            for (int i2 = 0; i2 < n4; ++i2) {
                TArray2[n3 + i2] = TArray[n2 + i2];
            }
        }
    }

    private static <T> void b(T[] TArray, int n2, T[] TArray2, int n3, int n4) {
        if (n4 >= 7) {
            System.arraycopy(TArray, n2, TArray2, n3, n4);
        } else {
            for (int i2 = n4 - 1; i2 >= 0; --i2) {
                TArray2[n3 + i2] = TArray[n2 + i2];
            }
        }
    }

    public static <T> void a(T[] TArray, ObjectOutput objectOutput) {
        objectOutput.writeInt(TArray.length);
        for (int i2 = 0; i2 < TArray.length; ++i2) {
            objectOutput.writeObject(TArray[i2]);
        }
    }

    public static <T> T[] a(ObjectInput objectInput) {
        int n2 = objectInput.readInt();
        Object[] objectArray = dR.an(n2);
        try {
            for (int i2 = 0; i2 < n2; ++i2) {
                objectArray[i2] = objectInput.readObject();
            }
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new IllegalStateException(classNotFoundException);
        }
        return objectArray;
    }

    public static <T> T[] a(Class<T> clazz, int n2) {
        return (Object[])Array.newInstance(clazz, n2);
    }

    static /* synthetic */ Object[] aQ() {
        return dQ;
    }
}

