/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.bS;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.cv;
import com.sheldera.practicebot.x.cx;
import com.sheldera.practicebot.x.cz;
import com.sheldera.practicebot.x.f;
import com.sheldera.practicebot.x.h;
import com.sheldera.practicebot.x.y0;
import java.util.List;

public class cu<T>
implements f {
    static final boolean kj = true;
    static final boolean kk = true;
    public static final Object kl = new Object();
    private static int gH = 0;
    protected final y0 km = new y0(0);
    private final int kn;
    private cz<T> ko = null;

    private cu(int n2) {
        if (n2 < 1 || n2 > 64) {
            throw new UnsupportedOperationException("keyBitWidth=" + n2);
        }
        this.kn = n2;
        this.ko = cz.by(this.w());
    }

    public static <T> cu<T> bv(int n2) {
        return new cu<T>(n2);
    }

    private static <T> T a(cz<T> cz2, long l2, long[] lArray, Object object, y0 y02) {
        T t2 = cu.a(cz2, l2, lArray, object, (bT)null);
        if (t2 == null) {
            y02.aB();
        }
        return t2;
    }

    public static <T> T a(cz<T> cz2, long l2, long[] lArray, Object object, bT bT2) {
        Object object2;
        int n2;
        cz cz3 = cz2;
        while (true) {
            long l3;
            if ((n2 = cz3.d(l3 = cz.e(l2, cz3.bM()), 8)) < 0) {
                cz3.a(n2, l3, l2, lArray, object);
                cu.g(bT2);
                return null;
            }
            object2 = cz3.bk(n2);
            boolean bl2 = object2 instanceof cz;
            long l4 = 0L;
            int n3 = 0;
            cz cz4 = null;
            if (bl2) {
                cz4 = (cz)object2;
                if (cz3.bM() - cz4.bM() > 1) {
                    l4 = cz3.d(n2, l3);
                    n3 = cz.c(l2, l4, cz3.bM(), cz4.bM());
                }
            } else {
                l4 = cz3.e(n2, l3);
                n3 = cz.c(l2, l4, cz3.bM());
            }
            if (n3 != 0) {
                int n4 = n3 - 1;
                cz cz5 = cz.o(n4, lArray.length);
                cz3.a(n2, l3, l2, cz5);
                long l5 = cz.e(l2, n4);
                long l6 = cz.e(l4, n4);
                cz5.a(l5, l2, lArray, object);
                long[] lArray2 = new long[lArray.length];
                cz3.h(n2, lArray2);
                cz5.a(l6, l4, lArray2, object2);
                cu.g(bT2);
                return null;
            }
            if (!bl2) break;
            cz3 = cz4;
        }
        if (bT2 == null) {
            return (T)cz3.a(n2, lArray, object);
        }
        if (object2 instanceof bT) {
            bT bT3 = (bT)object2;
            long l7 = bT2.ax(bT3.bM());
            return (T)cu.a(lArray, object, object2, n2, l7, cz3, bT2);
        }
        if (bT2.bM() > 0) {
            long l8 = bT2.bC();
            return (T)cu.a(lArray, object, object2, n2, l8, cz3, bT2);
        }
        cz3.d(n2, object);
        return (T)object;
    }

    private static void g(bT bT2) {
        if (bT2 != null) {
            bT2.bI();
        }
    }

    private static Object a(long[] lArray, Object object, Object object2, int n2, long l2, cz<?> cz2, bT bT2) {
        if (l2 == 0L) {
            return object2;
        }
        long[] lArray2 = new long[lArray.length];
        cz2.h(n2, lArray2);
        int n3 = bT.b(lArray, lArray2, l2);
        if (n3 == 0) {
            if (!(object2 instanceof bT)) {
                cz2.d(n2, object);
            }
            return object2;
        }
        bT bT3 = bT2.b(lArray, object, lArray2, object2, n3);
        cz2.a(n2, lArray, bT3);
        return null;
    }

    public static <T> Object a(cz<T> cz2, long l2, int n2, y0 y02) {
        Object object = cu.a(cz2, l2, n2, null, null, null, (bT)null);
        if (object != null) {
            y02.aC();
        }
        return object;
    }

    public static <T> Object a(cz<T> cz2, long l2, int n2, long[] lArray, long[] lArray2, int[] nArray, bT bT2) {
        int n3;
        Object object;
        Object object2;
        long l3;
        int n4;
        cz cz3 = null;
        int n5 = -1;
        long l4 = -1L;
        cz cz4 = cz2;
        while (true) {
            long l5;
            if ((n4 = cz4.d(l3 = cz.e(l2, cz4.bM()), 8)) < 0) {
                return null;
            }
            object2 = cz4.bk(n4);
            boolean bl2 = object2 instanceof cz;
            boolean bl3 = false;
            cz cz5 = null;
            if (bl2) {
                cz5 = (cz)object2;
                if (cz4.bM() - cz5.bM() > 1) {
                    l5 = cz4.d(n4, l3);
                    bl3 = cz.d(l2, l5, cz4.bM(), cz5.bM());
                }
            } else {
                l5 = cz4.e(n4, l3);
                bl3 = cz.d(l2, l5, cz4.bM());
            }
            if (bl3) {
                return null;
            }
            if (!bl2) break;
            cz3 = cz4;
            n5 = n4;
            l4 = l3;
            cz4 = cz5;
        }
        if (bT2 != null) {
            object = cu.a(lArray, cz4, n4, object2, bT2);
            if (object instanceof bT) {
                return object;
            }
            if (object == null) {
                return null;
            }
            if (lArray2 != null) {
                n3 = bT.b(lArray, lArray2, -1L);
                if (n3 <= bT2.bM()) {
                    return cz4.b(n4, lArray2, object2);
                }
                nArray[0] = n3;
            }
            bT2.bH();
        }
        object = cz4.a(l3, n4, n2, 8);
        if (cz3 != null && cz4.bG() == 1) {
            n3 = cz4.bl(8);
            long l6 = cz4.bj(n3);
            Object object3 = cz4.bk(n3);
            int n6 = cz4.bM() * 8;
            long l7 = n6 + 8 == 64 ? 0L : -1L << n6 + 8;
            long l8 = l2 & l7;
            l8 |= l6 << n6;
            l8 = object3 instanceof cz ? (l8 |= cz4.d(n3, l6)) : (l8 |= cz4.e(n3, l6));
            cz3.a(n5, l4, l8, 8);
            long[] lArray3 = new long[n2];
            cz4.h(n3, lArray3);
            cz3.a(n5, lArray3, object3);
            cz4.bA();
        }
        return object;
    }

    private static Object a(long[] lArray, cz<?> cz2, int n2, Object object, bT bT2) {
        if (object instanceof bT) {
            bT bT3 = (bT)object;
            long l2 = bT2.ax(bT3.bM());
            if (!cz2.b(n2, lArray, l2)) {
                return null;
            }
            return object;
        }
        long l3 = bT2.bC();
        if (!cz2.b(n2, lArray, l3)) {
            return null;
        }
        return object;
    }

    public static <T> Object a(cz<T> cz2, long l2, long[] lArray, long[] lArray2, bT bT2) {
        Object object;
        int n2;
        cz cz3 = cz2;
        while (true) {
            long l3;
            long l4;
            if ((n2 = cz3.d(l4 = cz.e(l2, cz3.bM()), 8)) < 0) {
                return null;
            }
            object = lArray != null ? cz3.f(n2, lArray) : cz3.bk(n2);
            boolean bl2 = object instanceof cz;
            boolean bl3 = false;
            cz cz4 = null;
            if (bl2) {
                cz4 = (cz)object;
                if (cz3.bM() - cz4.bM() > 1) {
                    l3 = cz3.d(n2, l4);
                    bl3 = cz.d(l2, l3, cz3.bM(), cz4.bM());
                }
            } else {
                l3 = cz3.e(n2, l4);
                bl3 = cz.d(l2, l3, cz3.bM());
            }
            if (bl3) {
                return null;
            }
            if (!bl2) break;
            cz3 = cz4;
        }
        if (lArray2 != null && cu.a(lArray2, cz3, n2, object, bT2) == null) {
            return null;
        }
        return object;
    }

    public static <T> T a(cz<T> cz2, long l2, Object object) {
        int n2;
        cz cz3 = cz2;
        while (true) {
            long l3;
            long l4;
            if ((n2 = cz3.d(l4 = cz.e(l2, cz3.bM()), 8)) < 0) {
                throw new IllegalArgumentException();
            }
            Object object2 = cz3.bk(n2);
            boolean bl2 = object2 instanceof cz;
            int n3 = 0;
            cz cz4 = null;
            if (bl2) {
                cz4 = (cz)object2;
                if (cz3.bM() - cz4.bM() > 1) {
                    l3 = cz3.d(n2, l4);
                    n3 = cz.c(l2, l3, cz3.bM(), cz4.bM());
                }
            } else {
                l3 = cz3.e(n2, l4);
                n3 = cz.c(l2, l3, cz3.bM());
            }
            if (n3 != 0) {
                throw new IllegalArgumentException();
            }
            if (!bl2) break;
            cz3 = cz4;
        }
        return (T)cz3.d(n2, object);
    }

    static long a(long l2, long l3, long l4) {
        long l5 = l2 | l4 ^ 0xFFFFFFFFFFFFFFFFL;
        return ++l5 & l4 | l3;
    }

    @Override
    public int size() {
        return this.km.aD();
    }

    void cw() {
        this.km.aB();
    }

    void cx() {
        this.km.aC();
    }

    @Override
    public int w() {
        return this.kn;
    }

    public cz<T> dv() {
        return this.ko;
    }

    public T e(long l2, long[] lArray, T t2) {
        return cu.a(this.ko, l2, lArray, t2 == null ? kl : t2, this.km);
    }

    public boolean d(long l2, long[] lArray) {
        return cu.a(this.ko, l2, lArray, kl, this.km) != null;
    }

    public boolean e(long l2, long[] lArray) {
        return cu.a(this.ko, l2, lArray, null, null) != null;
    }

    public T f(long l2, long[] lArray) {
        Object object = cu.a(this.ko, l2, lArray, null, null);
        return (T)(object == kl ? null : object);
    }

    public T c(long l2) {
        Object object = cu.a(this.ko, l2, this.w(), this.km);
        return (T)(object == kl ? null : object);
    }

    public boolean l(long l2) {
        Object object = cu.a(this.ko, l2, this.w(), this.km);
        return object != null;
    }

    public String u() {
        K k2 = new K();
        this.a(k2, this.ko);
        return k2.toString();
    }

    private void a(K k2, cz<T> cz2) {
        int n2 = cz.bi(this.w()) - cz2.bM();
        String string = "";
        for (int i2 = 0; i2 < n2; ++i2) {
            string = string + "-";
        }
        k2.b(string + "pl=" + cz2.bM());
        k2.b(";ec=" + cz2.bG());
        k2.c("; ID=" + cz2);
        long[] lArray = new long[this.w()];
        for (int i3 = 0; i3 < 256; ++i3) {
            int n3 = cz2.d((long)i3, 8);
            if (n3 < 0) continue;
            Object object = cz2.f(n3, lArray);
            if (object instanceof cz) {
                k2.b(string + i3 + " ");
                this.a(k2, (cz)object);
                continue;
            }
            k2.c(string + i3 + " " + bS.l(lArray) + " v=" + object);
        }
    }

    public cv<T> i(long l2, long l3) {
        cv<T> cv2 = new cv<T>(this.w());
        cv2.a(this.ko, l2, l3);
        return cv2;
    }

    public h<T> b(long l2, long l3) {
        cx<T> cx2 = new cx<T>(this.w());
        cx2.b(this.ko, l2, l3);
        return cx2;
    }

    public h<T> ac() {
        cx<T> cx2 = new cx<T>(this.w());
        cx2.b(this.ko, Long.MIN_VALUE, Long.MAX_VALUE);
        return cx2;
    }

    public boolean ad() {
        System.err.println("Not implemented: checkTree()");
        return true;
    }

    public static void a(cz<?> cz2, D d2, int n2, List<Object> list) {
        int n3 = 4;
        ++d2.dH;
        d2.dK += (long)aq.i(28);
        int n4 = 0;
        for (Object object : cz2.bO()) {
            if (object == null) continue;
            ++n4;
            if (object instanceof cz) {
                cu.a((cz)object, d2, n2, list);
                continue;
            }
            list.add(object);
        }
        if (n4 != cz2.bG()) {
            System.err.println("WARNING: entry count mismatch: found/ntec=" + n4 + "/" + cz2.bG());
        }
        d2.dK += (long)(16 + aq.i(cz2.eK.length * 8));
        d2.dK += (long)(16 + aq.i(cz2.bO().length * 4));
        d2.dK += (long)(16 + aq.i(cz2.cF().length * 8));
        if (n2 <= 31 && (long)cz2.bG() > 1L << n2) {
            System.err.println("WARNING: Over-populated node found: ntec=" + cz2.bG());
        }
        int n5 = cz2.e(cz2.bG(), 8);
        if ((n5 = bS.s(n5)) != cz2.eK.length) {
            System.err.println("Array too large in NT(" + ++gH + "): " + cz2.eK.length + " - " + n5 + " = " + (cz2.eK.length - n5));
        }
    }

    @Override
    public /* synthetic */ Object aa() {
        return this.dv();
    }
}

