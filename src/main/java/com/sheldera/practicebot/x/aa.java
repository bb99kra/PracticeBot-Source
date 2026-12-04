/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.y;

public class aa
implements y {
    private static final long az = 1L;
    private long[] ba;
    private long[] bb;

    public void b(long[] lArray, long[] lArray2) {
        this.ba = lArray;
        this.bb = lArray2;
    }

    @Override
    public boolean j(long[] lArray) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (lArray[i2] >= this.ba[i2] && lArray[i2] <= this.bb[i2]) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean a(int n2, long[] lArray) {
        long l2 = n2 == 64 ? 0L : -1L << n2;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l3 = lArray[i2] & l2;
            if (l3 <= this.bb[i2] && l3 >= (this.ba[i2] & l2)) continue;
            return false;
        }
        return true;
    }
}

