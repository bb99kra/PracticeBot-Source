/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wC;
import com.sheldera.practicebot.x.wx;
import com.sheldera.practicebot.x.wy;
import java.util.Arrays;

public class wz {
    private final wy<?> dKS;
    private final long[] dKT;
    private long[] dKU;
    private long[] dKV;
    private final wC<?>[] dKW;
    private static final byte dKX = 0;
    private static final byte dKY = 1;
    private static final byte dKZ = 2;
    private final byte[] dLa;
    private int dLb = -1;
    private final long[] dLc;
    private final long[] dLd;
    private final long dLe;
    private boolean dLf;
    private boolean dLg;

    public wz(wy<?> wy2, int n2) {
        this.dKS = wy2;
        this.dKW = (wC[])new Object[wy.d(wy2)];
        this.dLa = new byte[wy.d(wy2)];
        int n3 = wy.d(wy2) + 63 >>> 6;
        this.dKT = new long[n3];
        this.dLc = new long[n3];
        this.dLd = new long[n3];
        this.dLe = -1L << n2 ^ 0xFFFFFFFFFFFFFFFFL;
    }

    public boolean a(long[] lArray, long[] lArray2, boolean bl2) {
        this.dLf = bl2;
        this.dKU = lArray;
        this.dKV = lArray2;
        Arrays.fill(this.dLa, (byte)0);
        this.dLg = false;
        if (wy.a(this.dKS) != null) {
            return !this.q(wy.a(this.dKS), 0);
        }
        if (wy.c(this.dKS) == null) {
            return true;
        }
        wC wC2 = wy.c(this.dKS);
        wy.a(wC2, this.dKT);
        if (!this.l(this.dKT, 0, wC2.dLz - 1)) {
            return true;
        }
        return this.Sd();
    }

    private boolean Sd() {
        int n2 = -1;
        this.dKW[++n2] = wy.c(this.dKS);
        while (n2 >= 0) {
            wC<?> wC2 = this.dKW[n2];
            if (this.dLa[n2] == 0) {
                this.dLa[n2] = 1;
                if (this.r(this.dKT, wC2.dLz)) {
                    if (wC2.dLv != null) {
                        wy.an(wC2.dLv, this.dKT);
                        if (this.q(this.dKT, wC2.dLz + 1)) {
                            return false;
                        }
                    } else {
                        wy.a(wC2.dLt, this.dKT);
                        if (this.l(this.dKT, wC2.dLt.dLy, wC2.dLt.dLz - 1)) {
                            if (this.dLg) {
                                return false;
                            }
                            this.dKW[++n2] = wC2.dLt;
                            this.dLa[n2] = 0;
                            continue;
                        }
                    }
                }
            }
            if (this.dLa[n2] == 1) {
                this.dLa[n2] = 2;
                if (this.s(this.dKT, wC2.dLz)) {
                    if (wC2.dLw != null) {
                        wy.an(wC2.dLw, this.dKT);
                        if (this.q(this.dKT, wC2.dLz + 1)) {
                            return false;
                        }
                    } else {
                        wy.a(wC2.dLu, this.dKT);
                        if (this.l(this.dKT, wC2.dLu.dLy, wC2.dLu.dLz - 1)) {
                            if (this.dLg) {
                                return false;
                            }
                            this.dKW[++n2] = wC2.dLu;
                            this.dLa[n2] = 0;
                            continue;
                        }
                    }
                }
            }
            --n2;
        }
        return true;
    }

    private boolean q(long[] lArray, int n2) {
        long l2;
        int n3 = n2 >>> 6;
        long l3 = n3 == 0 ? 0L : this.dLc[n3 - 1];
        long l4 = l2 = n3 == 0 ? 0L : this.dLd[n3 - 1];
        if (l3 == this.dLe && l2 == this.dLe) {
            this.dLg = true;
            return true;
        }
        if (n2 >= lArray.length * 64) {
            if (this.dLf && l2 == 0L && lArray[lArray.length - 1] == this.dKV[this.dKV.length - 1]) {
                throw new IllegalStateException();
            }
            return true;
        }
        for (int i2 = n3; i2 < lArray.length; ++i2) {
            long l5 = lArray[i2] ^ this.dKU[i2];
            long l6 = lArray[i2] ^ this.dKV[i2];
            if (((l3 |= l5 & (this.dKU[i2] ^ 0xFFFFFFFFFFFFFFFFL)) | l5) != l3 || ((l2 |= l6 & this.dKV[i2]) | l6) != l2) {
                return false;
            }
            if (l3 != this.dLe || l2 != this.dLe) continue;
            this.dLg = true;
            return true;
        }
        if (this.dLf && l2 == 0L && lArray[lArray.length - 1] == this.dKV[this.dKV.length - 1]) {
            return false;
        }
        this.dLg = true;
        return true;
    }

    private boolean l(long[] lArray, int n2, int n3) {
        int n4;
        long l2;
        if (n3 < n2) {
            return true;
        }
        if (n2 == n3) {
            return this.a(wx.d(lArray, n2), n3);
        }
        int n5 = n2 >>> 6;
        long l3 = n5 == 0 ? 0L : this.dLc[n5 - 1];
        long l4 = l2 = n5 == 0 ? 0L : this.dLd[n5 - 1];
        if (l3 == this.dLe && l2 == this.dLe) {
            this.dLg = true;
            return true;
        }
        for (n4 = n5; n4 < n3 + 1 >>> 6; ++n4) {
            long l5 = lArray[n4] ^ this.dKU[n4];
            long l6 = lArray[n4] ^ this.dKV[n4];
            if (((l3 |= l5 & (this.dKU[n4] ^ 0xFFFFFFFFFFFFFFFFL)) | l5) != l3 || ((l2 |= l6 & this.dKV[n4]) | l6) != l2) {
                return false;
            }
            this.dLc[n4] = l3;
            this.dLd[n4] = l2;
            if (l3 != this.dLe || l2 != this.dLe) continue;
            this.dLg = true;
            return true;
        }
        int n6 = n3 + 1 & 0x3F;
        if (n6 != 0) {
            boolean bl2;
            long l7 = lArray[n4] ^ this.dKU[n4];
            long l8 = lArray[n4] ^ this.dKV[n4];
            long l9 = -1L >>> n6 ^ 0xFFFFFFFFFFFFFFFFL;
            boolean bl3 = bl2 = ((((l3 |= l7 & (this.dKU[n4] ^ 0xFFFFFFFFFFFFFFFFL)) | l7) ^ l3 | ((l2 |= l8 & this.dKV[n4]) | l8) ^ l2) & l9) == 0L;
            if (bl2) {
                this.dLc[n4] = l3;
                this.dLd[n4] = l2;
            }
            return bl2;
        }
        if (l3 == this.dLe && l2 == this.dLe) {
            throw new IllegalStateException();
        }
        return true;
    }

    private boolean a(boolean bl2, int n2) {
        int n3 = n2 >>> 6;
        long l2 = n3 == 0 ? 0L : this.dLc[n3 - 1];
        long l3 = n3 == 0 ? 0L : this.dLd[n3 - 1];
        int n4 = n2 & 0x3F;
        long l4 = Long.MIN_VALUE >>> n4;
        long l5 = bl2 ? l4 : 0L;
        long l6 = (l5 ^ this.dKU[n3]) & l4;
        long l7 = (l5 ^ this.dKV[n3]) & l4;
        if (((l2 |= l6 & (this.dKU[n3] ^ 0xFFFFFFFFFFFFFFFFL)) | l6) != l2 || ((l3 |= l7 & this.dKV[n3]) | l7) != l3) {
            return false;
        }
        long l8 = -1L >>> n4 ^ 0xFFFFFFFFFFFFFFFFL;
        this.dLc[n3] = l2 | this.dLc[n3] & l8;
        this.dLd[n3] = l3 | this.dLd[n3] & l8;
        return true;
    }

    private boolean r(long[] lArray, int n2) {
        int n3;
        long l2;
        long l3;
        int n4 = n2 >>> 6;
        long l4 = n4 == 0 ? 0L : this.dLc[n4 - 1];
        if ((l4 | (l3 = this.dKU[n4] & (l2 = Long.MIN_VALUE >>> (n3 = n2 & 0x3F)))) != l4) {
            return false;
        }
        int n5 = n4;
        lArray[n5] = lArray[n5] & (l2 ^ 0xFFFFFFFFFFFFFFFFL);
        long l5 = this.dKV[n4] & l2;
        long l6 = n4 == 0 ? 0L : this.dLd[n4 - 1];
        long l7 = -1L >>> n3 ^ 0xFFFFFFFFFFFFFFFFL;
        this.dLc[n4] = l4 | this.dLc[n4] & l7;
        this.dLd[n4] = (l6 |= l5 & this.dKV[n4]) | this.dLd[n4] & l7;
        return true;
    }

    private boolean s(long[] lArray, int n2) {
        int n3;
        int n4;
        long l2;
        long l3;
        int n5;
        long l4 = n5 == 0 ? 0L : this.dLd[n5 - 1];
        if ((l4 | (l3 = ((l2 = Long.MIN_VALUE >>> (n4 = n2 & 0x3F)) ^ this.dKV[n3 = (n5 = n2 >>> 6)]) & l2)) != l4) {
            return false;
        }
        int n6 = n3;
        lArray[n6] = lArray[n6] | l2;
        long l5 = (l2 ^ this.dKU[n3]) & l2;
        long l6 = n5 == 0 ? 0L : this.dLc[n5 - 1];
        long l7 = -1L >>> n4 ^ 0xFFFFFFFFFFFFFFFFL;
        this.dLc[n3] = (l6 |= l5 & (this.dKU[n3] ^ 0xFFFFFFFFFFFFFFFFL)) | this.dLc[n3] & l7;
        this.dLd[n3] = l4 | this.dLd[n3] & l7;
        return true;
    }
}

