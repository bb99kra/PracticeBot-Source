/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;
import java.util.function.IntFunction;

public class P<T> {
    private final T[] ev = new Object[0];
    private final int ew;
    private final int ex;
    private T[][][] dU;
    private int[] cL;
    private final IntFunction<T[]> ey;

    public static <T> P<T> aX() {
        return new P<T>(aq.k0, aq.k1, Object[]::new);
    }

    public static <T> P<T> a(IntFunction<T[]> intFunction) {
        return new P<T>(aq.k0, aq.k1, intFunction);
    }

    private P(int n2, int n3, IntFunction<T[]> intFunction) {
        this.ey = intFunction;
        this.ew = aq.j1 ? n2 : 0;
        this.ex = aq.j1 ? n3 : 0;
        this.dU = new Object[n2 + 1][n3][];
        this.cL = new int[n2 + 1];
    }

    public T[] an(int n2) {
        if (n2 == 0) {
            return this.ev;
        }
        if (n2 > this.ew) {
            return this.ey.apply(n2);
        }
        int n3 = this.cL[n2];
        if (n3 > 0) {
            int n4 = n2;
            this.cL[n4] = this.cL[n4] - 1;
            T[] TArray = this.dU[n2][n3 - 1];
            this.dU[n2][n3 - 1] = null;
            return TArray;
        }
        return this.ey.apply(n2);
    }

    public void b(T[] TArray) {
        int n2 = TArray.length;
        if (n2 == 0 || n2 > this.ew) {
            return;
        }
        int n3 = this.cL[n2];
        if (n3 < this.ex) {
            Arrays.fill(TArray, null);
            this.dU[n2][n3] = TArray;
            int n4 = n2;
            this.cL[n4] = this.cL[n4] + 1;
        }
    }

    public int s(int n2) {
        int n3 = n2 + aq.j0;
        int n4 = aq.i0 * 2;
        n3 = n3 / n4 * n4;
        return n3;
    }

    public T[] a(T[] TArray, int n2) {
        T[] TArray2 = this.am(n2);
        System.arraycopy(TArray, 0, TArray2, 0, TArray.length);
        this.b(TArray);
        return TArray2;
    }

    public T[] b(T[] TArray, int n2) {
        T[] TArray2 = this.an(n2);
        System.arraycopy(TArray, 0, TArray2, 0, TArray.length);
        this.b(TArray);
        return TArray2;
    }

    public T[] am(int n2) {
        return this.an(this.s(n2));
    }

    public T[] a(T[] TArray, T[] TArray2) {
        if (TArray != null) {
            this.b(TArray);
        }
        return TArray2;
    }

    public void c(T[] TArray) {
        if (TArray != null) {
            this.b(TArray);
        }
    }

    public T[] a(T[] TArray) {
        T[] TArray2 = this.am(TArray.length);
        System.arraycopy(TArray, 0, TArray2, 0, TArray.length);
        return TArray2;
    }

    public T[] a(T[] TArray, int n2, int n3) {
        T[] TArray2 = TArray;
        if (n3 > TArray.length) {
            TArray2 = this.am(n3);
            this.b(TArray, 0, TArray2, 0, n2);
        }
        this.b(TArray, n2, TArray2, n2 + 1, n3 - 1 - n2);
        return TArray2;
    }

    public T[] b(T[] TArray, int n2, int n3) {
        int n4 = this.s(n3);
        T[] TArray2 = TArray;
        if (n4 < TArray.length) {
            TArray2 = this.an(n4);
            this.a(TArray, 0, TArray2, 0, n2);
        }
        this.a(TArray, n2 + 1, TArray2, n2, n3 - n2);
        return TArray2;
    }

    private void a(T[] TArray, int n2, T[] TArray2, int n3, int n4) {
        if (n4 >= 7) {
            System.arraycopy(TArray, n2, TArray2, n3, n4);
        } else {
            for (int i2 = 0; i2 < n4; ++i2) {
                TArray2[n3 + i2] = TArray[n2 + i2];
            }
        }
    }

    private void b(T[] TArray, int n2, T[] TArray2, int n3, int n4) {
        if (n4 >= 7) {
            System.arraycopy(TArray, n2, TArray2, n3, n4);
        } else {
            for (int i2 = n4 - 1; i2 >= 0; --i2) {
                TArray2[n3 + i2] = TArray[n2 + i2];
            }
        }
    }

    public void a(T[] TArray, ObjectOutput objectOutput) {
        objectOutput.writeInt(TArray.length);
        for (int i2 = 0; i2 < TArray.length; ++i2) {
            objectOutput.writeObject(TArray[i2]);
        }
    }

    public T[] a(ObjectInput objectInput) {
        int n2 = objectInput.readInt();
        T[] TArray = this.an(n2);
        try {
            for (int i2 = 0; i2 < n2; ++i2) {
                TArray[i2] = objectInput.readObject();
            }
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new IllegalStateException(classNotFoundException);
        }
        return TArray;
    }
}

