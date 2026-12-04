/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.primitives.Ints
 */
package com.sheldera.nexusnpc.api.util;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;

public abstract class DataKey {
    protected final String aIz;

    protected DataKey(String string) {
        this.aIz = string;
    }

    public abstract DataKey oj();

    protected String x1(String string) {
        if (string.isEmpty()) {
            return this.aIz;
        }
        if (string.charAt(0) == '.') {
            return this.aIz.isEmpty() ? string.substring(1) : this.aIz + string;
        }
        return this.aIz.isEmpty() ? string : this.aIz + '.' + string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        DataKey dataKey = (DataKey)object;
        return Objects.equals(this.aIz, dataKey.aIz);
    }

    public abstract boolean getBoolean(String var1);

    public boolean getBoolean(String string, boolean bl2) {
        if (this.A(string)) {
            return this.getBoolean(string);
        }
        this.setBoolean(string, bl2);
        return bl2;
    }

    public abstract double getDouble(String var1);

    public double getDouble(String string, double d2) {
        if (this.A(string)) {
            return this.getDouble(string);
        }
        this.setDouble(string, d2);
        return d2;
    }

    public abstract DataKey y0(String var1);

    public abstract int getInt(String var1);

    public int getInt(String string, int n2) {
        if (this.A(string)) {
            return this.getInt(string);
        }
        this.setInt(string, n2);
        return n2;
    }

    public Iterable<DataKey> ok() {
        ArrayList arrayList = Lists.newArrayList((Iterable)Iterables.filter(this.om(), dataKey -> Ints.tryParse((String)dataKey.name()) != null));
        arrayList.sort(Comparator.comparingInt(dataKey -> Integer.parseInt(dataKey.name())));
        return arrayList;
    }

    public abstract long getLong(String var1);

    public long getLong(String string, long l2) {
        if (this.A(string)) {
            return this.getLong(string);
        }
        this.setLong(string, l2);
        return l2;
    }

    public String ol() {
        return this.aIz;
    }

    public abstract Object y1(String var1);

    public <T> T z0(String string) {
        return (T)this.y1(string);
    }

    public DataKey S(int n2) {
        return this.z1(Integer.toString(n2));
    }

    public abstract DataKey z1(String var1);

    public abstract String getString(String var1);

    public String getString(String string, String string2) {
        if (this.A(string)) {
            return this.getString(string);
        }
        this.setString(string, string2);
        return string2;
    }

    public abstract Iterable<DataKey> om();

    public abstract Map<String, Object> on();

    public int hashCode() {
        return 31 + (this.aIz == null ? 0 : this.aIz.hashCode());
    }

    public boolean oo() {
        return this.om().iterator().hasNext();
    }

    public boolean op() {
        return this.A("");
    }

    public abstract boolean A(String var1);

    public abstract String name();

    public abstract void B(String var1);

    public abstract void setBoolean(String var1, boolean var2);

    public abstract void setDouble(String var1, double var2);

    public abstract void setInt(String var1, int var2);

    public abstract void setLong(String var1, long var2);

    public abstract void b(String var1, Map<String, Object> var2);

    public abstract void g(String var1, Object var2);

    public abstract void setString(String var1, String var2);
}

