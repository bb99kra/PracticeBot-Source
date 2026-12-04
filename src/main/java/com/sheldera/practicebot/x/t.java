/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import java.util.Arrays;

public class t<T> {
    private long[] r;
    private T value;
    private Object ao;

    public t(long[] lArray, T t2) {
        this.r = lArray;
        this.value = t2;
    }

    public t(t<T> t2) {
        this.r = Arrays.copyOf(t2.ae(), t2.ae().length);
        this.value = t2.ag();
    }

    public long[] ae() {
        return this.r;
    }

    public T ag() {
        return this.value == aq.h0 ? null : (T)this.value;
    }

    protected T ay() {
        return this.value;
    }

    protected void b(long[] lArray, T t2) {
        this.r = lArray;
        this.value = t2;
    }

    public void h(long[] lArray) {
        this.r = lArray;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof t)) {
            return false;
        }
        t t2 = (t)object;
        if (!Arrays.equals(this.r, t2.r)) {
            return false;
        }
        return !(this.value != null ? !this.value.equals(t2.value) : t2.value != null);
    }

    public int hashCode() {
        int n2 = this.r != null ? Arrays.hashCode(this.r) : 0;
        n2 = 31 * n2 + (this.value != null ? this.value.hashCode() : 0);
        return n2;
    }

    public void c(T t2) {
        this.value = t2;
    }

    public void h(T t2) {
        this.value = t2;
        this.ao = null;
    }

    public void i(Object object) {
        this.value = null;
        this.ao = object;
    }

    public String toString() {
        return Arrays.toString(this.r);
    }

    public Object az() {
        return this.ao;
    }

    public boolean ba() {
        return this.ao != null;
    }

    static /* synthetic */ long[] a(t t2) {
        return t2.r;
    }
}

