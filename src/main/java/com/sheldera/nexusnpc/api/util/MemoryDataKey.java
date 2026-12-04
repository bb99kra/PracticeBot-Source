/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Maps
 *  com.google.common.primitives.Doubles
 *  com.google.common.primitives.Ints
 *  com.google.common.primitives.Longs
 */
package com.sheldera.nexusnpc.api.util;

import com.google.common.base.Splitter;
import com.google.common.collect.Maps;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class MemoryDataKey
extends DataKey {
    private final String aJa;
    private final Map<String, Object> aJb;
    private static final char aJc = '\u0000';
    private static final Splitter aJd;
    private static final /* synthetic */ String aJe;
    private static final /* synthetic */ String aJf;
    private static final /* synthetic */ String aJg;
    private static final /* synthetic */ String aJh;
    private static final /* synthetic */ String aJi;

    public MemoryDataKey() {
        this(new HashMap<String, Object>(), "", "");
    }

    public MemoryDataKey(Map<String, Object> map) {
        this(map, "", "");
    }

    private MemoryDataKey(Map<String, Object> map, String string, String string2) {
        super(string);
        this.aJb = map;
        this.aJa = string2;
    }

    public MemoryDataKey os() {
        return new MemoryDataKey(this.b(this.ot()), "", "");
    }

    private Map<String, Object> b(Map<String, Object> map) {
        HashMap hashMap = Maps.newHashMapWithExpectedSize((int)map.size());
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object object = entry.getValue();
            if (object instanceof Map) {
                hashMap.put(entry.getKey(), this.b((Map)object));
                continue;
            }
            hashMap.put(entry.getKey(), object);
        }
        return hashMap;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        MemoryDataKey memoryDataKey = (MemoryDataKey)object;
        return Objects.equals(this.ou(), memoryDataKey.ou()) && this.aJb == memoryDataKey.aJb;
    }

    @Override
    public boolean getBoolean(String string) {
        Object object = this.y1(string);
        if (object instanceof Boolean) {
            return (Boolean)object;
        }
        if (object != null) {
            return Boolean.parseBoolean(object.toString());
        }
        return false;
    }

    private Map<String, Object> ot() {
        String[] stringArray;
        if (this.aIz.isEmpty()) {
            return this.aJb;
        }
        Map map = this.aJb;
        for (String string : stringArray = this.aIz.split(aJe)) {
            Object object = map.get(string);
            if (!(object instanceof Map)) {
                return Collections.emptyMap();
            }
            map = (Map)object;
        }
        return map;
    }

    private String ou() {
        return this.aIz.replace('\u0000', '.');
    }

    @Override
    public double getDouble(String string) {
        return this.getDouble(string, 0.0);
    }

    @Override
    public double getDouble(String string, double d2) {
        String string2;
        Object object = this.y1(string);
        if (object instanceof Number) {
            return ((Number)object).doubleValue();
        }
        if (object != null && !(string2 = object.toString()).isEmpty()) {
            Double d3 = Doubles.tryParse((String)string2);
            return d3 != null ? d3 : d2;
        }
        return d2;
    }

    @Override
    public DataKey y0(String string) {
        return this.a(this.aJb, "", string);
    }

    @Override
    public int getInt(String string) {
        return this.getInt(string, 0);
    }

    @Override
    public int getInt(String string, int n2) {
        String string2;
        Object object = this.y1(string);
        if (object instanceof Number) {
            return ((Number)object).intValue();
        }
        if (object != null && !(string2 = object.toString()).isEmpty()) {
            Integer n3 = Ints.tryParse((String)string2);
            return n3 != null ? n3 : n2;
        }
        return n2;
    }

    @Override
    public long getLong(String string) {
        return this.getLong(string, 0L);
    }

    @Override
    public long getLong(String string, long l2) {
        String string2;
        Object object = this.y1(string);
        if (object instanceof Number) {
            return ((Number)object).longValue();
        }
        if (object != null && !(string2 = object.toString()).isEmpty()) {
            Long l3 = Longs.tryParse((String)string2);
            return l3 != null ? l3 : l2;
        }
        return l2;
    }

    @Override
    public String ol() {
        return this.ou();
    }

    @Override
    public Object y1(String string) {
        if (string == null || string.isEmpty()) {
            return this.ov();
        }
        return this.D(string);
    }

    public MemoryDataKey C(String string) {
        if (string == null || string.isEmpty()) {
            return this;
        }
        return this.a(this.aJb, this.aIz, string);
    }

    @Override
    public String getString(String string) {
        Object object = this.y1(string);
        if (object != null && !(object instanceof Map)) {
            return object.toString();
        }
        return "";
    }

    @Override
    public Iterable<DataKey> om() {
        Map<String, Object> map = this.ot();
        if (map == null || map.isEmpty()) {
            return Collections.emptyList();
        }
        return map.keySet().stream().map(string -> {
            String string2 = this.aIz.isEmpty() ? string : this.aIz + '\u0000' + string;
            return new MemoryDataKey(this.aJb, string2, (String)string);
        }).collect(Collectors.toList());
    }

    private Object ov() {
        if (this.aIz.isEmpty()) {
            return this.aJb;
        }
        Map map = this.aJb;
        String[] stringArray = this.aIz.split(aJe);
        for (int i2 = 0; i2 < stringArray.length - 1; ++i2) {
            Object object = map.get(stringArray[i2]);
            if (!(object instanceof Map)) {
                return null;
            }
            map = (Map)object;
        }
        return map.get(stringArray[stringArray.length - 1]);
    }

    @Override
    public Map<String, Object> on() {
        Map<String, Object> map = this.ot();
        if (map == null) {
            return Collections.emptyMap();
        }
        return this.b(map);
    }

    @Override
    public int hashCode() {
        String string = this.ou();
        return 31 * (string == null ? 0 : string.hashCode()) + System.identityHashCode(this.aJb);
    }

    @Override
    public boolean oo() {
        Map<String, Object> map = this.ot();
        return map != null && !map.isEmpty();
    }

    @Override
    public boolean A(String string) {
        if (string == null || string.isEmpty()) {
            return !this.ot().isEmpty();
        }
        return this.D(string) != null;
    }

    @Override
    public String name() {
        return this.aJa;
    }

    private MemoryDataKey a(Map<String, Object> map, String string, String string2) {
        String[] stringArray = string2.split(aJf);
        StringBuilder stringBuilder = new StringBuilder(string);
        for (String string3 : stringArray) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append('\u0000');
            }
            stringBuilder.append(string3);
        }
        String string4 = stringArray[stringArray.length - 1];
        return new MemoryDataKey(map, stringBuilder.toString(), string4);
    }

    private Object D(String string) {
        Map map = this.ot();
        if (map == null) {
            return null;
        }
        String[] stringArray = string.split(aJf);
        for (int i2 = 0; i2 < stringArray.length - 1; ++i2) {
            Object object = map.get(stringArray[i2]);
            if (!(object instanceof Map)) {
                return null;
            }
            map = (Map)object;
        }
        return map.get(stringArray[stringArray.length - 1]);
    }

    @Override
    public void B(String string) {
        this.g(string, null);
    }

    @Override
    public void setBoolean(String string, boolean bl2) {
        this.g(string, bl2);
    }

    @Override
    public void setDouble(String string, double d2) {
        this.g(string, d2);
    }

    @Override
    public void setInt(String string, int n2) {
        this.g(string, n2);
    }

    @Override
    public void setLong(String string, long l2) {
        this.g(string, l2);
    }

    @Override
    public void b(String string, Map<String, Object> map) {
        this.g(string, map);
    }

    @Override
    public void g(String string, Object object) {
        String string2 = string == null || string.isEmpty() ? this.aIz : (this.aIz.isEmpty() ? string.replace('.', '\u0000') : this.aIz + '\u0000' + string.replace('.', '\u0000'));
        if (string2.isEmpty()) {
            if (object == null) {
                this.aJb.clear();
            } else if (object instanceof Map) {
                this.aJb.clear();
                this.aJb.putAll((Map)object);
            }
            throw new IllegalStateException(aJg);
        }
        String[] stringArray = string2.split(aJe);
        Map map = this.aJb;
        for (int i2 = 0; i2 < stringArray.length - 1; ++i2) {
            HashMap hashMap = map.get(stringArray[i2]);
            if (!(hashMap instanceof Map)) {
                if (object == null) {
                    return;
                }
                hashMap = new HashMap();
                map.put(stringArray[i2], hashMap);
            }
            map = hashMap;
        }
        String string3 = stringArray[stringArray.length - 1];
        if (object == null) {
            map.remove(string3);
        } else {
            map.put(string3, object);
        }
    }

    @Override
    public void setString(String string, String string2) {
        this.g(string, string2);
    }

    public String toString() {
        return aJh + this.ou() + aJi;
    }

    @Override
    public /* synthetic */ DataKey z1(String string) {
        return this.C(string);
    }

    @Override
    public /* synthetic */ DataKey oj() {
        return this.os();
    }

    static {
        aJe = nL.h("S4c=", 1923660937);
        aJf = nL.h("DnA=", -95136370);
        aJg = nL.h("tkqh8TIQ6HrHGaqjwEmD7V6vZR+MYw==", -1612512833);
        aJh = nL.h("sDhmLr0AE8SaMD6JfHg=", 1640521665);
        aJi = nL.h("lQ==", -1308807955);
        aJd = Splitter.on((char)'\u0000');
    }
}

