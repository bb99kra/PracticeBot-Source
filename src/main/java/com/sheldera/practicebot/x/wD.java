/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wA;
import com.sheldera.practicebot.x.wC;
import com.sheldera.practicebot.x.wx;
import com.sheldera.practicebot.x.wy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class wD<V>
implements Iterator<V> {
    private final wy<V> dLA;
    private final long[] dLB;
    private long[] dKU;
    private long[] dKV;
    private long[] dLk = null;
    private V dLl = null;
    private final wC<V>[] dLC;
    private static final byte dLD = 0;
    private static final byte dLE = 1;
    private static final byte dLF = 2;
    private final byte[] dLG;
    private int dLb = -1;
    private final boolean[] dLH;
    private final boolean[] dLI;

    wD(wy<V> wy2, long[] lArray, long[] lArray2) {
        this.dLA = wy2;
        this.dLC = (wC[])new Object[wy.d(wy2)];
        this.dLG = new byte[wy.d(wy2)];
        int n2 = wy.d(wy2) + 63 >>> 6;
        this.dLB = new long[n2];
        this.dLH = new boolean[n2];
        this.dLI = new boolean[n2];
        this.l(lArray, lArray2);
    }

    public void l(long[] lArray, long[] lArray2) {
        this.dLb = -1;
        this.dLk = null;
        this.dKU = lArray;
        this.dKV = lArray2;
        Arrays.fill(this.dLG, (byte)0);
        if (wy.a(this.dLA) != null) {
            this.a(wy.a(this.dLA), 0, wy.b(this.dLA));
            return;
        }
        if (wy.c(this.dLA) == null) {
            return;
        }
        wC wC2 = wy.c(this.dLA);
        wy.a(wC2, this.dLB);
        if (!this.l(this.dLB, 0, wC2.dLz - 1)) {
            return;
        }
        this.dLC[++this.dLb] = wy.c(this.dLA);
        this.l1();
    }

    private void l1() {
        while (this.dLb >= 0) {
            wC<V> wC2 = this.dLC[this.dLb];
            if (this.dLG[this.dLb] == 0) {
                this.dLG[this.dLb] = 1;
                wx.a(this.dLB, wC2.dLz, false);
                if (this.l(this.dLB, wC2.dLy, wC2.dLz)) {
                    if (wC2.dLv != null) {
                        wy.an(wC2.dLv, this.dLB);
                        if (this.a(this.dLB, wC2.dLz + 1, wC2.dLr)) {
                            return;
                        }
                    } else {
                        wy.a(wC2.dLt, this.dLB);
                        this.dLC[++this.dLb] = wC2.dLt;
                        this.dLG[this.dLb] = 0;
                        continue;
                    }
                }
            }
            if (this.dLG[this.dLb] == 1) {
                this.dLG[this.dLb] = 2;
                wx.a(this.dLB, wC2.dLz, true);
                if (this.l(this.dLB, wC2.dLy, wC2.dLz)) {
                    if (wC2.dLw != null) {
                        wy.an(wC2.dLw, this.dLB);
                        if (this.a(this.dLB, wC2.dLz + 1, wC2.dLs)) {
                            --this.dLb;
                            return;
                        }
                    } else {
                        wy.a(wC2.dLu, this.dLB);
                        this.dLC[++this.dLb] = wC2.dLu;
                        this.dLG[this.dLb] = 0;
                        continue;
                    }
                }
            }
            --this.dLb;
        }
        this.dLl = null;
        this.dLk = null;
    }

    private boolean a(long[] lArray, int n2, V v2) {
        int n3 = n2 >>> 6;
        boolean bl2 = n3 == 0 ? false : this.dLH[n3 - 1];
        boolean bl3 = n3 == 0 ? false : this.dLI[n3 - 1];
        for (int i2 = n3; i2 < lArray.length; ++i2) {
            if (!bl2 && this.dKU[i2] > lArray[i2] || !bl3 && lArray[i2] > this.dKV[i2]) {
                return false;
            }
            if (this.dKU[i2] < lArray[i2] && (bl2 = true) && bl3) break;
            if (lArray[i2] >= this.dKV[i2]) continue;
            bl3 = true;
            if (bl2 && bl3) break;
        }
        this.dLl = v2;
        this.dLk = wy.ap(lArray);
        return true;
    }

    private boolean l(long[] lArray, int n2, int n3) {
        int n4;
        int n5 = n2 >>> 6;
        boolean bl2 = n5 == 0 ? false : this.dLH[n5 - 1];
        boolean bl3 = n5 == 0 ? false : this.dLI[n5 - 1];
        for (n4 = n5; n4 < n3 + 1 >>> 6; ++n4) {
            if (!bl2 && this.dKU[n4] > lArray[n4] || !bl3 && lArray[n4] > this.dKV[n4]) {
                return false;
            }
            if (this.dKU[n4] < lArray[n4] && (bl2 = true) && bl3) break;
            if (lArray[n4] < this.dKV[n4]) {
                bl3 = true;
                if (bl2 && bl3) break;
            }
            this.dLH[n4] = bl2;
            this.dLI[n4] = bl3;
        }
        if (bl2 && bl3) {
            while (n4 < n3 + 1 >>> 6) {
                this.dLH[n4] = bl2;
                this.dLI[n4] = bl3;
                ++n4;
            }
            return true;
        }
        int n6 = n3 + 1 & 0x3F;
        if (n6 != 0) {
            long l2 = -1L >>> n6 ^ 0xFFFFFFFFFFFFFFFFL;
            if (!bl2 && (this.dKU[n4] & l2) > (lArray[n4] & l2)) {
                return false;
            }
            if (!bl3 && (lArray[n4] & l2) > (this.dKV[n4] & l2)) {
                return false;
            }
        }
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

