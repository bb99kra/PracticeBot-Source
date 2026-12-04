/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.R;
import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.aP;
import com.sheldera.practicebot.x.aR;
import com.sheldera.practicebot.x.aT;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.f;
import com.sheldera.practicebot.x.h;
import com.sheldera.practicebot.x.y0;
import java.util.List;

public class aO<T>
implements f {
    static final boolean gE = true;
    static final boolean gF = true;
    public static final Object gG = new Object();
    private static int gH = 0;
    protected final y0 gI = new y0(0);
    private final int gJ;
    private aT<T> gK = null;

    private aO(int n2) {
        if (n2 < 1 || n2 > 64) {
            throw new UnsupportedOperationException("keyBitWidth=" + n2);
        }
        this.gJ = n2;
        this.gK = aT.bh(this.w());
    }

    public static <T> aO<T> be(int n2) {
        return new aO<T>(n2);
    }

    private static <T> T a(aT<T> aT2, long l2, long[] lArray, Object object, y0 y02) {
        T t2 = aO.a(aT2, l2, lArray, object, (S)null);
        if (t2 == null) {
            y02.aB();
        }
        return t2;
    }

    public static <T> T a(aT<T> aT2, long l2, long[] lArray, Object object, S s2) {
        Object object2;
        int n2;
        aT aT3 = aT2;
        while (true) {
            int n3;
            long l3;
            long l4;
            if ((n2 = aT3.d(l4 = aT.e(l2, aT3.bM()), 6)) < 0) {
                aT3.a(n2, l4, l2, lArray, object);
                aO.g(s2);
                return null;
            }
            object2 = aT3.bk(n2);
            boolean bl2 = object2 instanceof aT;
            aT aT4 = null;
            if (bl2) {
                aT4 = (aT)object2;
                if (aT3.bM() - aT4.bM() > 1) {
                    l3 = aT3.d(n2, l4);
                    n3 = aT.c(l2, l3, aT3.bM(), aT4.bM());
                } else {
                    l3 = 0L;
                    n3 = 0;
                }
            } else {
                l3 = aT3.e(n2, l4);
                n3 = aT.c(l2, l3, aT3.bM());
            }
            if (n3 != 0) {
                int n4 = n3 - 1;
                aT aT5 = aT.k(n4, lArray.length);
                aT3.a(n2, l4, l2, aT5);
                long l5 = aT.e(l2, n4);
                long l6 = aT.e(l3, n4);
                aT5.a(l5, l2, lArray, object);
                long[] lArray2 = new long[lArray.length];
                aT3.h(n2, lArray2);
                aT5.a(l6, l3, lArray2, object2);
                aO.g(s2);
                return null;
            }
            if (!bl2) break;
            aT3 = aT4;
        }
        if (s2 == null) {
            return (T)aT3.a(n2, lArray, object);
        }
        if (object2 instanceof S) {
            S s3 = (S)object2;
            long l7 = s2.ax(s3.bM());
            return (T)aO.a(lArray, object, object2, n2, l7, aT3, s2);
        }
        if (s2.bM() > 0) {
            long l8 = s2.bC();
            return (T)aO.a(lArray, object, object2, n2, l8, aT3, s2);
        }
        aT3.d(n2, object);
        return (T)object;
    }

    private static void g(S s2) {
        if (s2 != null) {
            s2.bI();
        }
    }

    private static Object a(long[] lArray, Object object, Object object2, int n2, long l2, aT<?> aT2, S s2) {
        long[] lArray2 = new long[lArray.length];
        aT2.h(n2, lArray2);
        int n3 = S.b(lArray, lArray2, l2);
        if (n3 == 0) {
            if (!(object2 instanceof S)) {
                aT2.d(n2, object);
            }
            return object2;
        }
        S s3 = s2.a(lArray, object, lArray2, object2, n3);
        aT2.a(n2, lArray, s3);
        return null;
    }

    public static <T> Object a(aT<T> aT2, long l2, int n2, y0 y02) {
        Object object = aO.a(aT2, l2, n2, null, null, null, (S)null);
        if (object != null) {
            y02.aC();
        }
        return object;
    }

    public static <T> Object a(aT<T> aT2, long l2, int n2, long[] lArray, long[] lArray2, int[] nArray, S s2) {
        int n3;
        Object object;
        Object object2;
        long l3;
        int n4;
        aT aT3 = null;
        int n5 = -1;
        long l4 = -1L;
        aT aT4 = aT2;
        while (true) {
            boolean bl2;
            long l5;
            if ((n4 = aT4.d(l3 = aT.e(l2, aT4.bM()), 6)) < 0) {
                return null;
            }
            object2 = aT4.bk(n4);
            boolean bl3 = object2 instanceof aT;
            aT aT5 = null;
            if (bl3) {
                aT5 = (aT)object2;
                if (aT4.bM() - aT5.bM() > 1) {
                    l5 = aT4.d(n4, l3);
                    bl2 = aT.d(l2, l5, aT4.bM(), aT5.bM());
                } else {
                    bl2 = false;
                }
            } else {
                l5 = aT4.e(n4, l3);
                bl2 = aT.d(l2, l5, aT4.bM());
            }
            if (bl2) {
                return null;
            }
            if (!bl3) break;
            aT3 = aT4;
            n5 = n4;
            l4 = l3;
            aT4 = aT5;
        }
        if (s2 != null) {
            object = aO.a(lArray, aT4, n4, object2, s2);
            if (object instanceof S) {
                return object;
            }
            if (object == null) {
                return null;
            }
            if (lArray2 != null) {
                n3 = S.b(lArray, lArray2, -1L);
                if (n3 <= s2.bM()) {
                    return aT4.b(n4, lArray2, object2);
                }
                nArray[0] = n3;
            }
            s2.bH();
        }
        object = aT4.a(l3, n4, n2, 6);
        if (aT3 != null && aT4.bG() == 1) {
            n3 = aT4.bl(6);
            long l6 = aT4.bj(n3);
            Object object3 = aT4.bk(n3);
            int n6 = aT4.bM() * 6;
            long l7 = n6 + 6 == 64 ? 0L : -1L << n6 + 6;
            long l8 = l2 & l7;
            l8 |= l6 << n6;
            l8 = object3 instanceof aT ? (l8 |= aT4.d(n3, l6)) : (l8 |= aT4.e(n3, l6));
            aT3.a(n5, l4, l8, 6);
            long[] lArray3 = new long[n2];
            aT4.h(n3, lArray3);
            aT3.a(n5, lArray3, object3);
            aT4.bA();
        }
        return object;
    }

    private static Object a(long[] lArray, aT<?> aT2, int n2, Object object, S s2) {
        if (object instanceof S) {
            S s3 = (S)object;
            long l2 = s2.ax(s3.bM());
            if (!aT2.b(n2, lArray, l2)) {
                return null;
            }
            return object;
        }
        long l3 = s2.bC();
        if (!aT2.b(n2, lArray, l3)) {
            return null;
        }
        return object;
    }

    public static <T> Object a(aT<T> aT2, long l2, long[] lArray, long[] lArray2, S s2) {
        Object object;
        int n2;
        aT aT3 = aT2;
        while (true) {
            boolean bl2;
            long l3;
            long l4;
            if ((n2 = aT3.d(l4 = aT.e(l2, aT3.bM()), 6)) < 0) {
                return null;
            }
            object = lArray != null ? aT3.f(n2, lArray) : aT3.bk(n2);
            boolean bl3 = object instanceof aT;
            aT aT4 = null;
            if (bl3) {
                aT4 = (aT)object;
                if (aT3.bM() - aT4.bM() > 1) {
                    l3 = aT3.d(n2, l4);
                    bl2 = aT.d(l2, l3, aT3.bM(), aT4.bM());
                } else {
                    bl2 = false;
                }
            } else {
                l3 = aT3.e(n2, l4);
                bl2 = aT.d(l2, l3, aT3.bM());
            }
            if (bl2) {
                return null;
            }
            if (!bl3) break;
            aT3 = aT4;
        }
        if (lArray2 != null && aO.a(lArray2, aT3, n2, object, s2) == null) {
            return null;
        }
        return object;
    }

    public static <T> T a(aT<T> aT2, long l2, Object object) {
        int n2;
        aT aT3 = aT2;
        while (true) {
            int n3;
            long l3;
            long l4;
            if ((n2 = aT3.d(l4 = aT.e(l2, aT3.bM()), 6)) < 0) {
                throw new IllegalArgumentException();
            }
            Object object2 = aT3.bk(n2);
            boolean bl2 = object2 instanceof aT;
            aT aT4 = null;
            if (bl2) {
                aT4 = (aT)object2;
                if (aT3.bM() - aT4.bM() > 1) {
                    l3 = aT3.d(n2, l4);
                    n3 = aT.c(l2, l3, aT3.bM(), aT4.bM());
                } else {
                    n3 = 0;
                }
            } else {
                l3 = aT3.e(n2, l4);
                n3 = aT.c(l2, l3, aT3.bM());
            }
            if (n3 != 0) {
                throw new IllegalArgumentException();
            }
            if (!bl2) break;
            aT3 = aT4;
        }
        return (T)aT3.d(n2, object);
    }

    static long a(long l2, long l3, long l4) {
        long l5 = l2 | l4 ^ 0xFFFFFFFFFFFFFFFFL;
        return ++l5 & l4 | l3;
    }

    @Override
    public int size() {
        return this.gI.aD();
    }

    void cw() {
        this.gI.aB();
    }

    void cx() {
        this.gI.aC();
    }

    @Override
    public int w() {
        return this.gJ;
    }

    public aT<T> cz() {
        return this.gK;
    }

    public T e(long l2, long[] lArray, T t2) {
        return aO.a(this.gK, l2, lArray, t2 == null ? gG : t2, this.gI);
    }

    public boolean d(long l2, long[] lArray) {
        return aO.a(this.gK, l2, lArray, gG, this.gI) != null;
    }

    public boolean e(long l2, long[] lArray) {
        return aO.a(this.gK, l2, lArray, null, null) != null;
    }

    public T f(long l2, long[] lArray) {
        Object object = aO.a(this.gK, l2, lArray, null, null);
        return (T)(object == gG ? null : object);
    }

    public T c(long l2) {
        Object object = aO.a(this.gK, l2, this.w(), this.gI);
        return (T)(object == gG ? null : object);
    }

    public boolean l(long l2) {
        Object object = aO.a(this.gK, l2, this.w(), this.gI);
        return object != null;
    }

    public String u() {
        K k2 = new K();
        this.a(k2, this.gK);
        return k2.toString();
    }

    private void a(K k2, aT<T> aT2) {
        int n2 = aT.bi(this.w()) - aT2.bM();
        String string = "";
        for (int i2 = 0; i2 < n2; ++i2) {
            string = string + "-";
        }
        k2.b(string + "pl=" + aT2.bM());
        k2.b(";ec=" + aT2.bG());
        k2.c("; ID=" + aT2);
        long[] lArray = new long[this.w()];
        for (int i3 = 0; i3 < 64; ++i3) {
            int n3 = aT2.d((long)i3, 6);
            if (n3 < 0) continue;
            Object object = aT2.f(n3, lArray);
            if (object instanceof aT) {
                k2.b(string + i3 + " ");
                this.a(k2, (aT)object);
                continue;
            }
            k2.c(string + i3 + " " + R.l(lArray) + " v=" + object);
        }
    }

    public aP<T> c(long l2, long l3) {
        aP<T> aP2 = new aP<T>(this.w());
        aP2.a(this.gK, l2, l3);
        return aP2;
    }

    public h<T> b(long l2, long l3) {
        aR<T> aR2 = new aR<T>(this.w());
        aR2.b(this.gK, l2, l3);
        return aR2;
    }

    public h<T> ac() {
        aR<T> aR2 = new aR<T>(this.w());
        aR2.b(this.gK, Long.MIN_VALUE, Long.MAX_VALUE);
        return aR2;
    }

    public boolean ad() {
        System.err.println("Not implemented: checkTree()");
        return true;
    }

    public static void a(aT<?> aT2, D d2, int n2, List<Object> list) {
        int n3 = 4;
        ++d2.dH;
        d2.dK += (long)aq.i(28);
        int n4 = 0;
        for (Object object : aT2.bO()) {
            if (object == null) continue;
            ++n4;
            if (object instanceof aT) {
                aO.a((aT)object, d2, n2, list);
                continue;
            }
            list.add(object);
        }
        if (n4 != aT2.bG()) {
            System.err.println("WARNING: entry count mismatch: found/ntec=" + n4 + "/" + aT2.bG());
        }
        d2.dK += (long)(16 + aq.i(aT2.eK.length * 8));
        d2.dK += (long)(16 + aq.i(aT2.bO().length * 4));
        d2.dK += (long)(16 + aq.i(aT2.cF().length * 8));
        if (n2 <= 31 && (long)aT2.bG() > 1L << n2) {
            System.err.println("WARNING: Over-populated node found: ntec=" + aT2.bG());
        }
        int n5 = aT2.e(aT2.bG(), n2);
        if ((n5 = R.s(n5)) < aT2.eK.length) {
            System.err.println("Array too large in NT(" + ++gH + "): " + aT2.eK.length + " - " + n5 + " = " + (aT2.eK.length - n5));
        }
    }

    @Override
    public /* synthetic */ Object aa() {
        return this.cz();
    }
}

