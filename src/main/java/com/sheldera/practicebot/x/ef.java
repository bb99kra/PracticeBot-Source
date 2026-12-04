/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.ef$com.sheldera.practicebot.x.ei
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.ef;
import com.sheldera.practicebot.x.eh;
import com.sheldera.practicebot.x.es;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;

public class ef<T, R> {
    private final int oW;
    private final ArrayList<R> oX;
    private final int oY;
    private y gr;
    private z1<T, R> gs;
    private final long[] oZ;
    private long[] fj;
    private long[] fk;
    private final ei pa;

    ef(int n2, long[] lArray, long[] lArray2, long[] lArray3, ArrayList<R> arrayList, int n3, y y2, z1<T, R> z12) {
        this.oW = n2;
        this.oZ = lArray;
        this.fj = lArray2;
        this.fk = lArray3;
        this.oX = arrayList;
        this.oY = n3;
        this.gr = y2;
        this.gs = z12;
        this.pa = new com.sheldera.practicebot.x.ei(this);
    }

    static <T, R> ArrayList<R> a(ec<T> ec2, long[] lArray, long[] lArray2, int n2, int n3, y y2, z1<T, R> z12) {
        long[] lArray3 = new long[n2];
        ArrayList arrayList = new ArrayList();
        if (!es.a(ec2, lArray3, lArray, lArray2)) {
            return arrayList;
        }
        ef ef2 = new ef(n2, lArray3, lArray, lArray2, arrayList, n3, y2, z12);
        ef2.b(ec2);
        return arrayList;
    }

    ArrayList<?> a(ec<T> ec2, long[] lArray, long[] lArray2, y y2, z1<T, R> z12) {
        this.oX.clear();
        this.fj = lArray;
        this.fk = lArray2;
        this.gr = y2;
        this.gs = z12;
        this.b(ec2);
        return this.oX;
    }

    void b(ec<T> ec2) {
        eh eh2;
        int n2;
        long l2 = 1L << ec2.bM();
        long l3 = -1L << ec2.bM();
        long l4 = 0L;
        long l5 = 0L;
        if (l2 >= 0L) {
            for (n2 = 0; n2 < this.oZ.length; ++n2) {
                l4 <<= 1;
                l5 <<= 1;
                long l6 = (this.oZ[n2] | l2) & l3;
                if (this.fj[n2] >= l6) {
                    l4 |= 1L;
                }
                if (this.fk[n2] < l6) continue;
                l5 |= 1L;
            }
        } else {
            for (n2 = 0; n2 < this.oZ.length; ++n2) {
                l4 <<= 1;
                l5 <<= 1;
                if (this.fj[n2] < 0L) {
                    l5 |= 1L;
                }
                if (this.fk[n2] >= 0L) continue;
                l4 |= 1L;
            }
        }
        if ((eh2 = this.pa.c(ec2)) != null) {
            eh2.a(ec2, l4, l5);
        }
        this.pa.fz();
    }

    static /* synthetic */ long[] a(ef ef2) {
        return ef2.oZ;
    }

    static /* synthetic */ long[] b(ef ef2) {
        return ef2.fj;
    }

    static /* synthetic */ long[] c(ef ef2) {
        return ef2.fk;
    }

    static /* synthetic */ int d(ef ef2) {
        return ef2.oW;
    }

    static /* synthetic */ ArrayList e(ef ef2) {
        return ef2.oX;
    }

    static /* synthetic */ int f(ef ef2) {
        return ef2.oY;
    }

    static /* synthetic */ y g(ef ef2) {
        return ef2.gr;
    }

    static /* synthetic */ z1 h(ef ef2) {
        return ef2.gs;
    }
}

