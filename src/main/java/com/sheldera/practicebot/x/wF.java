/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.wA;
import com.sheldera.practicebot.x.wC;
import com.sheldera.practicebot.x.wx;
import com.sheldera.practicebot.x.wy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class wF<V>
implements Iterator<V> {
    private final wy<V> dLV;
    private final long[] dLW;
    private long[] dKU;
    private long[] dKV;
    private long[] dLk = null;
    private V dLl = null;
    private final wC<V>[] dLX;
    private static final byte dLY = 0;
    private static final byte dLZ = 1;
    private static final byte dMa = 2;
    private final byte[] dMb;
    private int dLb = -1;
    private final long[] dMc;
    private final long[] dMd;
    private final long dMe;

    public wF(wy<V> wy2, long[] lArray, long[] lArray2, int n2) {
        this.dLV = wy2;
        this.dLX = E.a(wC.class, wy.d(wy2));
        this.dMb = new byte[wy.d(wy2)];
        int n3 = wy.d(wy2) + 63 >>> 6;
        this.dLW = new long[n3];
        this.dMc = new long[n3];
        this.dMd = new long[n3];
        this.dMe = -1L << n2 ^ 0xFFFFFFFFFFFFFFFFL;
        this.l(lArray, lArray2);
    }

    public void l(long[] lArray, long[] lArray2) {
        this.dLb = -1;
        this.dLk = null;
        this.dKU = lArray;
        this.dKV = lArray2;
        Arrays.fill(this.dMb, (byte)0);
        if (wy.a(this.dLV) != null) {
            this.a(wy.a(this.dLV), 0, wy.b(this.dLV));
            return;
        }
        if (wy.c(this.dLV) == null) {
            return;
        }
        wC wC2 = wy.c(this.dLV);
        wy.a(wC2, this.dLW);
        if (!this.l(this.dLW, 0, wC2.dLz - 1)) {
            return;
        }
        this.dLX[++this.dLb] = wy.c(this.dLV);
        this.l1();
    }

    private void l1() {
        while (this.dLb >= 0) {
            wC<V> wC2 = this.dLX[this.dLb];
            if (this.dMb[this.dLb] == 0) {
                this.dMb[this.dLb] = 1;
                if (this.r(this.dLW, wC2.dLz)) {
                    if (wC2.dLv != null) {
                        wy.an(wC2.dLv, this.dLW);
                        if (this.a(this.dLW, wC2.dLz + 1, wC2.dLr)) {
                            return;
                        }
                    } else {
                        wy.a(wC2.dLt, this.dLW);
                        if (this.l(this.dLW, wC2.dLt.dLy, wC2.dLt.dLz - 1)) {
                            this.dLX[++this.dLb] = wC2.dLt;
                            this.dMb[this.dLb] = 0;
                            continue;
                        }
                    }
                }
            }
            if (this.dMb[this.dLb] == 1) {
                this.dMb[this.dLb] = 2;
                if (this.s(this.dLW, wC2.dLz)) {
                    if (wC2.dLw != null) {
                        wy.an(wC2.dLw, this.dLW);
                        if (this.a(this.dLW, wC2.dLz + 1, wC2.dLs)) {
                            --this.dLb;
                            return;
                        }
                    } else {
                        wy.a(wC2.dLu, this.dLW);
                        if (this.l(this.dLW, wC2.dLu.dLy, wC2.dLu.dLz - 1)) {
                            this.dLX[++this.dLb] = wC2.dLu;
                            this.dMb[this.dLb] = 0;
                            continue;
                        }
                    }
                }
            }
            --this.dLb;
        }
        this.dLl = null;
        this.dLk = null;
    }

    private boolean a(long[] lArray, int n2, V v2) {
        if (n2 >= lArray.length * 64) {
            return true;
        }
        int n3 = n2 >>> 6;
        long l2 = n3 == 0 ? 0L : this.dMc[n3 - 1];
        long l3 = n3 == 0 ? 0L : this.dMd[n3 - 1];
        for (int i2 = n3; i2 < lArray.length; ++i2) {
            long l4 = lArray[i2] ^ this.dKU[i2];
            long l5 = lArray[i2] ^ this.dKV[i2];
            if (((l2 |= l4 & (this.dKU[i2] ^ 0xFFFFFFFFFFFFFFFFL)) | l4) != l2 || ((l3 |= l5 & this.dKV[i2]) | l5) != l3) {
                return false;
            }
            if ((l2 & this.dMe) == this.dMe && (l3 & this.dMe) == this.dMe) break;
        }
        this.dLl = v2;
        this.dLk = wy.ap(lArray);
        return true;
    }

    private boolean l(long[] lArray, int n2, int n3) {
        int n4;
        if (n3 < n2) {
            return true;
        }
        if (n2 == n3) {
            return this.a(wx.d(lArray, n2), n3);
        }
        int n5 = n2 >>> 6;
        long l2 = n5 == 0 ? 0L : this.dMc[n5 - 1];
        long l3 = n5 == 0 ? 0L : this.dMd[n5 - 1];
        for (n4 = n5; n4 < n3 + 1 >>> 6; ++n4) {
            long l4 = lArray[n4] ^ this.dKU[n4];
            long l5 = lArray[n4] ^ this.dKV[n4];
            if (((l2 |= l4 & (this.dKU[n4] ^ 0xFFFFFFFFFFFFFFFFL)) | l4) != l2 || ((l3 |= l5 & this.dKV[n4]) | l5) != l3) {
                return false;
            }
            this.dMc[n4] = l2;
            this.dMd[n4] = l3;
            if ((l2 & this.dMe) != this.dMe || (l3 & this.dMe) != this.dMe) continue;
            while (n4 < n3 + 1 >>> 6) {
                this.dMc[n4] = l2;
                this.dMd[n4] = l3;
                ++n4;
            }
            return true;
        }
        int n6 = n3 + 1 & 0x3F;
        if (n6 != 0) {
            boolean bl2;
            long l6 = lArray[n4] ^ this.dKU[n4];
            long l7 = lArray[n4] ^ this.dKV[n4];
            long l8 = -1L >>> n6 ^ 0xFFFFFFFFFFFFFFFFL;
            boolean bl3 = bl2 = ((((l2 |= l6 & (this.dKU[n4] ^ 0xFFFFFFFFFFFFFFFFL)) | l6) ^ l2 | ((l3 |= l7 & this.dKV[n4]) | l7) ^ l3) & l8) == 0L;
            if (bl2) {
                this.dMc[n4] = l2 & l8;
                this.dMd[n4] = l3 & l8;
            }
            return bl2;
        }
        return true;
    }

    private boolean a(boolean bl2, int n2) {
        int n3 = n2 >>> 6;
        long l2 = n3 == 0 ? 0L : this.dMc[n3 - 1];
        long l3 = n3 == 0 ? 0L : this.dMd[n3 - 1];
        int n4 = n2 & 0x3F;
        long l4 = Long.MIN_VALUE >>> n4;
        long l5 = bl2 ? l4 : 0L;
        long l6 = (l5 ^ this.dKU[n3]) & l4;
        long l7 = (l5 ^ this.dKV[n3]) & l4;
        if (((l2 |= l6 & (this.dKU[n3] ^ 0xFFFFFFFFFFFFFFFFL)) | l6) != l2 || ((l3 |= l7 & this.dKV[n3]) | l7) != l3) {
            return false;
        }
        long l8 = -1L >>> n4 ^ 0xFFFFFFFFFFFFFFFFL;
        this.dMc[n3] = l2 | this.dMc[n3] & l8;
        this.dMd[n3] = l3 | this.dMd[n3] & l8;
        return true;
    }

    private boolean r(long[] lArray, int n2) {
        int n3;
        long l2;
        long l3;
        int n4 = n2 >>> 6;
        long l4 = n4 == 0 ? 0L : this.dMc[n4 - 1];
        if ((l4 | (l3 = this.dKU[n4] & (l2 = Long.MIN_VALUE >>> (n3 = n2 & 0x3F)))) != l4) {
            return false;
        }
        int n5 = n4;
        lArray[n5] = lArray[n5] & (l2 ^ 0xFFFFFFFFFFFFFFFFL);
        long l5 = this.dKV[n4] & l2;
        long l6 = n4 == 0 ? 0L : this.dMd[n4 - 1];
        long l7 = -1L >>> n3 ^ 0xFFFFFFFFFFFFFFFFL;
        this.dMc[n4] = l4 | this.dMc[n4] & l7;
        this.dMd[n4] = (l6 |= l5 & this.dKV[n4]) | this.dMd[n4] & l7;
        return true;
    }

    private boolean s(long[] lArray, int n2) {
        int n3;
        int n4;
        long l2;
        long l3;
        int n5;
        long l4 = n5 == 0 ? 0L : this.dMd[n5 - 1];
        if ((l4 | (l3 = ((l2 = Long.MIN_VALUE >>> (n4 = n2 & 0x3F)) ^ this.dKV[n3 = (n5 = n2 >>> 6)]) & l2)) != l4) {
            return false;
        }
        int n6 = n3;
        lArray[n6] = lArray[n6] | l2;
        long l5 = (l2 ^ this.dKU[n3]) & l2;
        long l6 = n5 == 0 ? 0L : this.dMc[n5 - 1];
        long l7 = -1L >>> n4 ^ 0xFFFFFFFFFFFFFFFFL;
        this.dMc[n3] = (l6 |= l5 & (this.dKU[n3] ^ 0xFFFFFFFFFFFFFFFFL)) | this.dMc[n3] & l7;
        this.dMd[n3] = l4 | this.dMd[n3] & l7;
        return true;
    }

    @Override
    public boolean hasNext() {
        return this.dLk != null;
    }

    @Override
    public V next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        V v2 = this.dLl;
        this.l1();
        return v2;
    }

    public long[] ai() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        long[] lArray = this.dLk;
        this.l1();
        return lArray;
    }

    public wA<V> Se() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        wA<V> wA2 = new wA<V>(this.dLk, this.dLl);
        this.l1();
        return wA2;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

