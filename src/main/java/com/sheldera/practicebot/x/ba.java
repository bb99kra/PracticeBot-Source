/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.A;
import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.Q;
import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.bb;
import com.sheldera.practicebot.x.bd;
import com.sheldera.practicebot.x.be;
import com.sheldera.practicebot.x.bf;
import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.f1;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.l;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.x;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.y0;
import com.sheldera.practicebot.x.y1;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;

public class ba<T> {
    public static final int v0 = 2;
    private final ac<Object> v1;
    private final f0 w0;
    private final Q<ArrayList<T>> w1 = Q.a(10, () -> new ArrayList(2));
    private int size = 0;

    protected ba(int n2, f0 f02) {
        this.v1 = ac.d(n2);
        this.w0 = f02;
    }

    protected ba(ac<Object> ac2) {
        this.v1 = ac2;
        this.w0 = new f1();
    }

    public static <T> ba<T> m(int n2) {
        return new ba<T>(n2, new f1());
    }

    public static <T> ba<T> c(int n2, f0 f02) {
        return new ba<T>(n2, f02);
    }

    public int size() {
        return this.size;
    }

    public boolean g(double[] dArray, T t2) {
        this.v1.b(this.g(dArray), (lArray, object2) -> {
            ArrayList<T> arrayList;
            if (object2 == null) {
                return t2;
            }
            if (object2 instanceof ArrayList) {
                arrayList = this.l(object2);
            } else {
                arrayList = this.j1();
                arrayList.add(this.m(object2));
            }
            arrayList.add(t2);
            return arrayList;
        });
        ++this.size;
        return true;
    }

    public boolean h(double[] dArray, T t2) {
        Object object = this.v1.d(this.g(dArray));
        if (object != null) {
            if (object instanceof ArrayList) {
                return this.l(object).contains(t2);
            }
            return Objects.equals(t2, object);
        }
        return false;
    }

    public Iterable<T> e(double[] dArray) {
        Object object = this.v1.d(this.g(dArray));
        if (object instanceof ArrayList) {
            return (Iterable)object;
        }
        if (object == null) {
            return Collections.emptyList();
        }
        ArrayList<T> arrayList = new ArrayList<T>(1);
        arrayList.add(this.m(object));
        return arrayList;
    }

    public Iterable<T> f(double[] dArray) {
        Object object = this.v1.e(this.g(dArray));
        if (object instanceof ArrayList) {
            ArrayList<T> arrayList = this.l(object);
            this.size -= arrayList.size();
            return arrayList;
        }
        if (object == null) {
            return Collections.emptyList();
        }
        --this.size;
        ArrayList<T> arrayList = new ArrayList<T>(1);
        arrayList.add(this.m(object));
        return arrayList;
    }

    public boolean e(double[] dArray, T t2) {
        y0 y02 = new y0(0);
        this.v1.a(this.g(dArray), (lArray, object2) -> {
            if (object2 == null) {
                return null;
            }
            if (object2 instanceof ArrayList) {
                ArrayList<T> arrayList = this.l(object2);
                if (arrayList.remove(t2)) {
                    y02.aB();
                }
                if (arrayList.size() == 1) {
                    T t2 = arrayList.get(0);
                    arrayList.clear();
                    this.w1.p(arrayList);
                    return t2;
                }
                return arrayList;
            }
            if (Objects.equals(t2, object2)) {
                y02.aB();
                return null;
            }
            return object2;
        });
        this.size -= y02.aD();
        return y02.aD() > 0;
    }

    public bb<T> j0() {
        return new bb(this.v1.bm(), this.v1.bn(), this.w0);
    }

    public be<T> f(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length];
        long[] lArray2 = new long[dArray2.length];
        this.w0.a(dArray, lArray);
        this.w0.a(dArray2, lArray2);
        return new be((ag<Object>)this.v1.c(lArray, (Object)lArray2), this.v1.bn(), this.w0);
    }

    public bf<T> e(double d2, double ... dArray) {
        return this.c(d2, l.ac, dArray);
    }

    public bf<T> c(double d2, k k2, double ... dArray) {
        if (k2 == null) {
            k2 = l.ac;
        }
        long[] lArray = new long[dArray.length];
        this.w0.a(dArray, lArray);
        ab<Object> ab2 = this.v1.a(d2, k2, lArray);
        return new bf(ab2, this.v1, this.w0);
    }

    public int bn() {
        return this.v1.bn();
    }

    public bd<T> c(int n2, double ... dArray) {
        long[] lArray = new long[dArray.length];
        this.w0.a(dArray, lArray);
        af<Object> af2 = this.v1.a(n2, (k)l.ac, null, lArray);
        return new bd(af2, this.v1.bn(), this.w0);
    }

    public bd<T> e(int n2, k k2, double ... dArray) {
        long[] lArray = new long[dArray.length];
        this.w0.a(dArray, lArray);
        af<Object> af2 = this.v1.a(n2, k2, null, lArray);
        return new bd(af2, this.v1.bn(), this.w0);
    }

    public boolean a(double[] dArray, T t2, double[] dArray2) {
        if (this.e(dArray, t2)) {
            this.g(dArray2, t2);
            return true;
        }
        return false;
    }

    public List<x<T>> c(double[] dArray, double[] dArray2) {
        return this.a(dArray, dArray2, Integer.MAX_VALUE, null, t2 -> new x(A.p(t2.ae()), t2.ag()));
    }

    public <R> List<R> a(double[] dArray, double[] dArray2, int n2, y y2, z1<T, R> z12) {
        long[] lArray = new long[dArray.length];
        long[] lArray2 = new long[dArray2.length];
        this.w0.a(dArray, lArray2);
        this.w0.a(dArray2, lArray);
        ArrayList arrayList = new ArrayList();
        this.v1.a(lArray2, lArray, n2, y2, (t<T> t2) -> t2).forEach(t2 -> {
            if (y2.j(t2.ae())) {
                if (t2.ag() instanceof ArrayList) {
                    ArrayList<T> arrayList2 = this.l(t2.ag());
                    arrayList2.forEach(object -> arrayList.add(z12.map(new t<Object>(t2.ae(), object))));
                } else {
                    arrayList.add(z12.map(new t<T>(t2.ae(), this.m(t2.ag()))));
                }
            }
        });
        return arrayList;
    }

    public void clear() {
        this.v1.clear();
    }

    public ac<Object> bw() {
        return this.v1;
    }

    public f0 bx() {
        return this.w0;
    }

    public String u() {
        return this.v1.u();
    }

    public String toString() {
        return this.v1.toString();
    }

    public D bk() {
        return this.v1.bk();
    }

    public T d(double[] dArray2, T t2) {
        y1 y12 = new y1();
        this.b(dArray2, t2, (dArray, object2) -> object2 == null ? t2 : y12.o(object2).get());
        return y12.get();
    }

    public boolean a(double[] dArray2, T t2, T t3) {
        return this.a(dArray2, t2, (double[] dArray, ? super T object2) -> t3) != null;
    }

    public T a(double[] dArray2, T t2, Function<double[], ? extends T> function) {
        y1 y12 = new y1();
        this.b(dArray2, t2, (dArray, object) -> object == null ? y12.o(function.apply((double[])dArray)).get() : object);
        return y12.get();
    }

    public T a(double[] dArray2, T t2, BiFunction<double[], ? super T, ? extends T> biFunction) {
        return (T)this.b(dArray2, t2, (dArray, object) -> object == null ? null : biFunction.apply((double[])dArray, (Object)object));
    }

    public T b(double[] dArray, T t2, BiFunction<double[], ? super T, ? extends T> biFunction) {
        y1 y12 = new y1();
        y0 y02 = new y0(0);
        this.v1.b(this.g(dArray), (lArray, object2) -> {
            if (object2 instanceof ArrayList) {
                Object object3;
                ArrayList<T> arrayList = this.l(object2);
                ListIterator<T> listIterator = arrayList.listIterator();
                while (listIterator.hasNext()) {
                    object3 = listIterator.next();
                    if (!Objects.equals(t2, object3)) continue;
                    Object r2 = biFunction.apply(dArray, (T)object3);
                    if (r2 != null) {
                        listIterator.set(r2);
                        y12.o(r2);
                        return arrayList;
                    }
                    listIterator.remove();
                    y02.aC();
                    if (arrayList.size() == 1) {
                        T t2 = arrayList.get(0);
                        arrayList.clear();
                        this.w1.p(arrayList);
                        return t2;
                    }
                    return arrayList;
                }
                object3 = biFunction.apply(dArray, null);
                if (object3 != null) {
                    arrayList.add(object3);
                    y12.o(object3);
                    y02.aB();
                }
                return arrayList.isEmpty() ? null : arrayList;
            }
            Object u2 = Objects.equals(t2, object2) ? (Object)this.m(object2) : null;
            y12.o(biFunction.apply(dArray, (T)u2));
            if (y12.get() != null) {
                y02.aB();
                ArrayList<T> arrayList = this.j1();
                arrayList.add(this.m(object2));
                arrayList.add(y12.get());
                return arrayList;
            }
            return y12.get();
        });
        this.size += y02.aD();
        return y12.get();
    }

    private long[] g(double[] dArray) {
        long[] lArray = new long[dArray.length];
        this.w0.a(dArray, lArray);
        return lArray;
    }

    private ArrayList<T> l(Object object) {
        return (ArrayList)object;
    }

    private T m(Object object) {
        return (T)object;
    }

    private ArrayList<T> j1() {
        return this.w1.get();
    }
}

