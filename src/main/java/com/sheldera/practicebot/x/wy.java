/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wB;
import com.sheldera.practicebot.x.wC;
import com.sheldera.practicebot.x.wD;
import com.sheldera.practicebot.x.wE;
import com.sheldera.practicebot.x.wG;
import com.sheldera.practicebot.x.wP;
import com.sheldera.practicebot.x.wx;

public class wy<V>
implements wG<V>,
wP<V> {
    private final int dKK;
    private final int dKL;
    private wC<V> dKM;
    private long[] dKN;
    private V dKO;
    private int size;
    private static final int dKP = -1;
    private static final int dKQ = 6;
    private static final int dKR = 63;

    private wy(int n2, int n3) {
        this.dKK = n2;
        this.dKL = n3;
    }

    public static <V> wG<V> dM(int n2) {
        if (n2 < 1) {
            throw new IllegalArgumentException("Illegal bit width: " + n2);
        }
        return new wy<V>(n2, -1);
    }

    public static <V> wP<V> ap(int n2, int n3) {
        if (n2 < 1 || n2 > 64) {
            throw new IllegalArgumentException("Illegal bit width: " + n2);
        }
        if (n3 < 1) {
            throw new IllegalArgumentException("Illegal dimension count: " + n3);
        }
        return new wy<V>(n2, n3);
    }

    @Override
    public V a(long[] lArray, V v2) {
        this.Sa();
        return this.k(lArray, v2);
    }

    private V k(long[] lArray, V v2) {
        if (this.dKM == null) {
            if (this.dKN == null) {
                this.dKN = new long[lArray.length];
                System.arraycopy(lArray, 0, this.dKN, 0, lArray.length);
                this.dKO = v2;
            } else {
                wC<V> wC2 = this.d(lArray, v2, this.dKN, this.dKO, 0);
                if (wC2 == null) {
                    V v3 = this.dKO;
                    this.dKO = v2;
                    return v3;
                }
                this.dKM = wC2;
                this.dKN = null;
                this.dKO = null;
            }
            ++this.size;
            return null;
        }
        wC<V> wC3 = this.dKM;
        long[] lArray2 = new long[lArray.length];
        while (true) {
            int n2;
            wy.a(wC3, lArray2);
            if (wC3.dLx != null && (n2 = wy.aj(lArray, lArray2)) < wC3.dLz && n2 != -1) {
                long[] lArray3 = wy.k(lArray2, n2 + 1, wC3.dLz - 1);
                wC wC4 = new wC(n2 + 1, wC3.dLv, wC3.dLr, wC3.dLw, wC3.dLs, lArray3, wC3.dLz);
                wC4.dLu = wC3.dLu;
                wC4.dLt = wC3.dLt;
                if (wx.g(lArray, n2, lArray2)) {
                    wC3.dLu = null;
                    wC3.dLw = this.p(lArray, n2);
                    wC3.dLs = v2;
                    wC3.dLt = wC4;
                    wC3.dLv = null;
                    wC3.dLr = null;
                } else {
                    wC3.dLu = wC4;
                    wC3.dLw = null;
                    wC3.dLs = null;
                    wC3.dLt = null;
                    wC3.dLv = this.p(lArray, n2);
                    wC3.dLr = v2;
                }
                wC3.dLx = wy.k(lArray2, wC3.dLy, n2 - 1);
                wC3.dLz = n2;
                ++this.size;
                return null;
            }
            if (wx.g(lArray, wC3.dLz, lArray2)) {
                if (wC3.dLu != null) {
                    wC3 = wC3.dLu;
                    continue;
                }
                wy.ai(wC3.dLw, lArray2);
                wC<V> wC5 = this.d(lArray, v2, lArray2, wC3.dLs, wC3.dLz + 1);
                if (wC5 == null) {
                    Object v4 = wC3.dLs;
                    wC3.dLs = v2;
                    return v4;
                }
                wC3.dLu = wC5;
                wC3.dLw = null;
                wC3.dLs = null;
                ++this.size;
                return null;
            }
            if (wC3.dLt == null) break;
            wC3 = wC3.dLt;
        }
        wy.ai(wC3.dLv, lArray2);
        wC<V> wC6 = this.d(lArray, v2, lArray2, wC3.dLr, wC3.dLz + 1);
        if (wC6 == null) {
            Object v5 = wC3.dLr;
            wC3.dLr = v2;
            return v5;
        }
        wC3.dLt = wC6;
        wC3.dLv = null;
        wC3.dLr = null;
        ++this.size;
        return null;
    }

    private void Sa() {
        if (this.dKL != -1) {
            throw new IllegalStateException("Please use ___KD() methods for k-dimensional data.");
        }
    }

    @Override
    public void Sb() {
        System.out.println("Tree: \n" + this.toString());
    }

    public String toString() {
        if (this.dKM == null) {
            if (this.dKN != null) {
                return "-" + wx.e(this.dKN, 64) + " v=" + this.dKO;
            }
            return "- -";
        }
        wC<V> wC2 = this.dKM;
        StringBuilder stringBuilder = new StringBuilder();
        this.a(wC2, stringBuilder, "", 0);
        return stringBuilder.toString();
    }

    private void a(wC<V> wC2, StringBuilder stringBuilder, String string, int n2) {
        char c2 = '\n';
        if (wC2.dLx != null) {
            stringBuilder.append(string + "n: " + n2 + "/" + wC2.dLz + " " + wx.e(wC2.dLx, 64) + c2);
        } else {
            stringBuilder.append(string + "n: " + n2 + "/" + wC2.dLz + " i=0" + c2);
        }
        if (wC2.dLt != null) {
            this.a(wC2.dLt, stringBuilder, string + "-", wC2.dLz + 1);
        } else {
            stringBuilder.append(string + " " + wx.e(wC2.dLv, 64) + " v=" + wC2.dLr + c2);
        }
        if (wC2.dLu != null) {
            this.a(wC2.dLu, stringBuilder, string + "-", wC2.dLz + 1);
        } else {
            stringBuilder.append(string + " " + wx.e(wC2.dLw, 64) + " v=" + wC2.dLs + c2);
        }
    }

    public boolean ad() {
        if (this.dKM == null) {
            if (this.dKN != null) {
                return true;
            }
            return true;
        }
        if (this.dKN != null) {
            System.err.println("root node AND value != null");
            return false;
        }
        return this.a(this.dKM, 0);
    }

    private boolean a(wC<V> wC2, int n2) {
        if (wC2.dLz == n2 && wC2.dLx != null) {
            System.err.println("infix with len=0 detected!");
            return false;
        }
        if (wC2.dLy != n2) {
            System.err.println("infix inconsistency detected!");
            return false;
        }
        if (wC2.dLt != null) {
            if (wC2.dLv != null) {
                System.err.println("lo: sub-node AND key != null");
                return false;
            }
            this.a(wC2.dLt, wC2.dLz + 1);
        } else if (wC2.dLv == null) {
            System.err.println("lo: sub-node AND key == null");
            return false;
        }
        if (wC2.dLu != null) {
            if (wC2.dLw != null) {
                System.err.println("hi: sub-node AND key != null");
                return false;
            }
            this.a(wC2.dLu, wC2.dLz + 1);
        } else if (wC2.dLw == null) {
            System.err.println("hi: sub-node AND key == null");
            return false;
        }
        return true;
    }

    private long[] p(long[] lArray, int n2) {
        int n3 = n2 + 1 >>> 6;
        long[] lArray2 = new long[lArray.length - n3];
        System.arraycopy(lArray, n3, lArray2, 0, lArray2.length);
        return lArray2;
    }

    private static void ai(long[] lArray, long[] lArray2) {
        int n2 = lArray2.length - lArray.length;
        System.arraycopy(lArray, 0, lArray2, n2, lArray.length);
    }

    private wC<V> d(long[] lArray, V v2, long[] lArray2, V v3, int n2) {
        int n3 = wy.aj(lArray, lArray2);
        if (n3 == -1) {
            return null;
        }
        long[] lArray3 = wy.k(lArray, n2, n3 - 1);
        long[] lArray4 = this.p(lArray, n3);
        long[] lArray5 = this.p(lArray2, n3);
        if (wx.d(lArray2, n3)) {
            return new wC<V>(n2, lArray4, v2, lArray5, v3, lArray3, n3);
        }
        return new wC<V>(n2, lArray5, v3, lArray4, v2, lArray3, n3);
    }

    protected static <T> void a(wC<T> wC2, long[] lArray) {
        if (wC2.dLx == null) {
            return;
        }
        int n2 = wC2.dLy >>> 6;
        System.arraycopy(wC2.dLx, 0, lArray, n2, wC2.dLx.length);
    }

    private static long[] k(long[] lArray, int n2, int n3) {
        if (n3 < n2) {
            return null;
        }
        int n4 = n2 >>> 6;
        int n5 = n3 >>> 6;
        long[] lArray2 = new long[n5 - n4 + 1];
        System.arraycopy(lArray, n4, lArray2, 0, lArray2.length);
        if ((n3 & 0x3F) < 63) {
            int n6 = lArray2.length - 1;
            lArray2[n6] = lArray2[n6] & (-1L >>> 1 + (n3 & 0x3F) ^ 0xFFFFFFFFFFFFFFFFL);
        }
        return lArray2;
    }

    private boolean a(wC<V> wC2, long[] lArray, long[] lArray2) {
        int n2;
        if (wC2.dLx == null) {
            return true;
        }
        int n3 = wC2.dLy >>> 6;
        int n4 = wC2.dLz - 1 >>> 6;
        for (n2 = n3; n2 < n4; ++n2) {
            if (lArray[n2] == lArray2[n2]) continue;
            return false;
        }
        n2 = 63 - (wC2.dLz - 1 & 0x3F);
        return (lArray[n4] ^ lArray2[n4]) >>> n2 == 0L;
    }

    private static int aj(long[] lArray, long[] lArray2) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (lArray[i2] == lArray2[i2]) continue;
            return i2 * 64 + Long.numberOfLeadingZeros(lArray[i2] ^ lArray2[i2]);
        }
        return -1;
    }

    private static boolean ak(long[] lArray, long[] lArray2) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (lArray[i2] == lArray2[i2]) continue;
            return false;
        }
        return true;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public boolean c(long[] lArray) {
        this.Sa();
        return this.ah(lArray);
    }

    private boolean ah(long[] lArray) {
        long[] lArray2;
        block5: {
            if (this.dKM == null) {
                return this.dKN != null && wy.ak(lArray, this.dKN);
            }
            wC<V> wC2 = this.dKM;
            lArray2 = new long[lArray.length];
            while (true) {
                wy.a(wC2, lArray2);
                if (!this.a(wC2, lArray, lArray2)) {
                    return false;
                }
                if (wx.g(lArray, wC2.dLz, lArray2)) {
                    if (wC2.dLu != null) {
                        wC2 = wC2.dLu;
                        continue;
                    }
                    wy.ai(wC2.dLw, lArray2);
                    break block5;
                }
                if (wC2.dLt == null) break;
                wC2 = wC2.dLt;
            }
            wy.ai(wC2.dLv, lArray2);
        }
        return wy.ak(lArray, lArray2);
    }

    @Override
    public V d(long[] lArray) {
        this.Sa();
        return this.ai(lArray);
    }

    private V ai(long[] lArray) {
        block8: {
            if (this.dKM == null) {
                if (this.dKN != null && wy.ak(lArray, this.dKN)) {
                    return this.dKO;
                }
                return null;
            }
            wC<V> wC2 = this.dKM;
            long[] lArray2 = new long[lArray.length];
            while (true) {
                wy.a(wC2, lArray2);
                if (!this.a(wC2, lArray, lArray2)) {
                    return null;
                }
                if (wx.g(lArray, wC2.dLz, lArray2)) {
                    if (wC2.dLu != null) {
                        wC2 = wC2.dLu;
                        continue;
                    }
                    wy.ai(wC2.dLw, lArray2);
                    if (wy.ak(lArray, lArray2)) {
                        return wC2.dLs;
                    }
                    break block8;
                }
                if (wC2.dLt == null) break;
                wC2 = wC2.dLt;
            }
            wy.ai(wC2.dLv, lArray2);
            if (wy.ak(lArray, lArray2)) {
                return wC2.dLr;
            }
        }
        return null;
    }

    private static long[] aj(long[] lArray) {
        long[] lArray2 = new long[lArray.length];
        System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        return lArray2;
    }

    @Override
    public V e(long[] lArray) {
        this.Sa();
        return this.ak(lArray);
    }

    private V ak(long[] lArray) {
        if (this.dKM == null) {
            if (this.dKN != null && wy.ak(lArray, this.dKN)) {
                --this.size;
                this.dKN = null;
                V v2 = this.dKO;
                this.dKO = null;
                return v2;
            }
            return null;
        }
        wC<V> wC2 = this.dKM;
        long[] lArray2 = new long[lArray.length];
        wC<V> wC3 = null;
        boolean bl2 = false;
        while (true) {
            wy.a(wC2, lArray2);
            if (!this.a(wC2, lArray, lArray2)) {
                return null;
            }
            if (wx.g(lArray, wC2.dLz, lArray2)) {
                if (wC2.dLu != null) {
                    bl2 = true;
                    wC3 = wC2;
                    wC2 = wC2.dLu;
                    continue;
                }
                wy.ai(wC2.dLw, lArray2);
                if (!wy.ak(lArray, lArray2)) {
                    return null;
                }
                long[] lArray3 = null;
                if (wC2.dLv != null) {
                    wy.ai(wC2.dLv, lArray2);
                    lArray3 = lArray2;
                }
                wx.a(lArray2, wC2.dLz, false);
                this.a(wC3, lArray3, wC2.dLr, wC2.dLt, bl2, lArray2, wC2);
                return wC2.dLs;
            }
            if (wC2.dLt == null) break;
            bl2 = false;
            wC3 = wC2;
            wC2 = wC2.dLt;
        }
        wy.ai(wC2.dLv, lArray2);
        if (!wy.ak(lArray, lArray2)) {
            return null;
        }
        long[] lArray4 = null;
        if (wC2.dLw != null) {
            wy.ai(wC2.dLw, lArray2);
            lArray4 = lArray2;
        }
        wx.a(lArray2, wC2.dLz, true);
        this.a(wC3, lArray4, wC2.dLs, wC2.dLu, bl2, lArray2, wC2);
        return wC2.dLr;
    }

    private void a(wC<V> wC2, long[] lArray, V v2, wC<V> wC3, boolean bl2, long[] lArray2, wC<V> wC4) {
        if (wC3 != null) {
            wy.a(wC3, lArray2);
        }
        if (wC2 == null) {
            this.dKN = lArray;
            this.dKO = v2;
            this.dKM = wC3;
        } else if (bl2) {
            if (wC3 == null) {
                wC2.dLw = this.p(lArray2, wC2.dLz);
                wC2.dLs = v2;
            } else {
                wC2.dLw = null;
                wC2.dLs = null;
            }
            wC2.dLu = wC3;
        } else {
            if (wC3 == null) {
                wC2.dLv = this.p(lArray2, wC2.dLz);
                wC2.dLr = v2;
            } else {
                wC2.dLv = null;
                wC2.dLr = null;
            }
            wC2.dLt = wC3;
        }
        if (wC3 != null) {
            wC3.dLy = wC4.dLy;
            wC3.dLx = wy.k(lArray2, wC3.dLy, wC3.dLz - 1);
        }
        --this.size;
    }

    @Override
    public wB<V> Sc() {
        this.Sa();
        return new wB(this, this.dKK);
    }

    @Override
    public wD<V> al(long[] lArray, long[] lArray2) {
        this.Sa();
        return new wD(this, lArray, lArray2);
    }

    @Override
    public V l(long[] lArray, V v2) {
        this.ao(lArray);
        long[] lArray2 = wx.d(this.dKK, lArray);
        return this.k(lArray2, v2);
    }

    @Override
    public boolean al(long[] lArray) {
        this.ao(lArray);
        long[] lArray2 = wx.d(this.dKK, lArray);
        return this.ah(lArray2);
    }

    @Override
    public V am(long[] lArray) {
        this.ao(lArray);
        long[] lArray2 = wx.d(this.dKK, lArray);
        return this.ai(lArray2);
    }

    @Override
    public V an(long[] lArray) {
        this.ao(lArray);
        long[] lArray2 = wx.d(this.dKK, lArray);
        return this.ak(lArray2);
    }

    private void ao(long[] lArray) {
        if (lArray.length != this.dKL) {
            throw new IllegalArgumentException("Dimension mismatch: " + lArray.length + " vs " + this.dKL);
        }
    }

    @Override
    public wE<V> am(long[] lArray, long[] lArray2) {
        this.ao(lArray);
        this.ao(lArray2);
        return new wE(this, lArray, lArray2, this.dKL, this.dKK);
    }

    static /* synthetic */ long[] a(wy wy2) {
        return wy2.dKN;
    }

    static /* synthetic */ Object b(wy wy2) {
        return wy2.dKO;
    }

    static /* synthetic */ wC c(wy wy2) {
        return wy2.dKM;
    }

    static /* synthetic */ void an(long[] lArray, long[] lArray2) {
        wy.ai(lArray, lArray2);
    }

    static /* synthetic */ long[] ap(long[] lArray) {
        return wy.aj(lArray);
    }

    static /* synthetic */ int d(wy wy2) {
        return wy2.dKK;
    }
}

