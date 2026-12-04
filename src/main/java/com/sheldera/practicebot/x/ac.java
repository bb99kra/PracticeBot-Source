/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.ah;
import com.sheldera.practicebot.x.bR;
import com.sheldera.practicebot.x.dT;
import com.sheldera.practicebot.x.dh;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z1;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public interface ac<T> {
    public int size();

    public D bk();

    public T a(long[] var1, T var2);

    public boolean c(long ... var1);

    public T d(long ... var1);

    public T e(long ... var1);

    public String bl();

    public String u();

    public ad<T> bm();

    public ag<T> c(long[] var1, long[] var2);

    default public ag<T> a(long[] lArray, long[] lArray2, y y2) {
        throw new UnsupportedOperationException("This is only supported in V13, V16 and V16HD.");
    }

    public int bn();

    public int bo();

    public af<T> b(int var1, long ... var2);

    public af<T> a(int var1, k var2, y var3, long ... var4);

    public ab<T> b(double var1, long ... var3);

    public ab<T> a(double var1, k var3, long ... var4);

    public T d(long[] var1, long[] var2);

    public List<t<T>> e(long[] var1, long[] var2);

    public <R> List<R> a(long[] var1, long[] var2, int var3, y var4, z1<T, R> var5);

    public static <T> ac<T> d(int n2) {
        if (n2 > 60) {
            return new dT(n2);
        }
        if (n2 >= 8) {
            return new dh(n2);
        }
        return new bR(n2);
    }

    public static <T> ac<T> a(ah ah2) {
        if (ah2.bn() > 60) {
            return new dT(ah2);
        }
        if (ah2.bn() >= 8) {
            return new dh(ah2);
        }
        return new bR(ah2);
    }

    public void clear();

    default public T c(long[] lArray, T t2) {
        T t3 = this.d(lArray);
        return t3 == null ? t2 : t3;
    }

    default public T d(long[] lArray, T t2) {
        throw new UnsupportedOperationException();
    }

    default public boolean e(long[] lArray, T t2) {
        throw new UnsupportedOperationException();
    }

    default public boolean a(long[] lArray, T t2, T t3) {
        throw new UnsupportedOperationException();
    }

    default public T f(long[] lArray, T t2) {
        throw new UnsupportedOperationException();
    }

    default public T a(long[] lArray, Function<long[], ? extends T> function) {
        throw new UnsupportedOperationException();
    }

    default public T a(long[] lArray, BiFunction<long[], ? super T, ? extends T> biFunction) {
        throw new UnsupportedOperationException();
    }

    default public T b(long[] lArray, BiFunction<long[], ? super T, ? extends T> biFunction) {
        throw new UnsupportedOperationException();
    }
}

