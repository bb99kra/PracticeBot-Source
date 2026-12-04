/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.expr;

import com.sheldera.nexusnpc.api.npc.MetadataStore;
import com.sheldera.nexusnpc.api.npc.SimpleMetadataStore;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;

public class Memory {
    private final MetadataStore aBn;
    private static final /* synthetic */ String aBo;
    private static final /* synthetic */ String aBp;

    public Memory() {
        this.aBn = new SimpleMetadataStore();
    }

    public Memory(MetadataStore metadataStore) {
        this.aBn = metadataStore;
    }

    public void clear() {
        for (String string : this.lU()) {
            this.aBn.n0(string);
        }
    }

    public Object l1(String string) {
        return this.aBn.l1(string);
    }

    public Object b(String string, Object object) {
        return this.aBn.b(string, object);
    }

    public boolean getBoolean(String string) {
        Object t2 = this.aBn.l1(string);
        if (t2 instanceof Boolean) {
            return (Boolean)t2;
        }
        return false;
    }

    public boolean getBoolean(String string, boolean bl2) {
        Object t2 = this.aBn.l1(string);
        if (t2 instanceof Boolean) {
            return (Boolean)t2;
        }
        return bl2;
    }

    public Iterable<String> lU() {
        ArrayList<String> arrayList = new ArrayList<String>();
        return arrayList;
    }

    public List<Object> o1(String string) {
        Object t2 = this.aBn.l1(string);
        if (t2 instanceof List) {
            return (List)t2;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        this.aBn.a(string, arrayList);
        return arrayList;
    }

    public double p0(String string) {
        Object t2 = this.aBn.l1(string);
        if (t2 instanceof Number) {
            return ((Number)t2).doubleValue();
        }
        return 0.0;
    }

    public double c(String string, double d2) {
        Object t2 = this.aBn.l1(string);
        if (t2 instanceof Number) {
            return ((Number)t2).doubleValue();
        }
        return d2;
    }

    public MetadataStore lV() {
        return this.aBn;
    }

    public String getString(String string) {
        Object t2 = this.aBn.l1(string);
        return t2 != null ? t2.toString() : null;
    }

    public String getString(String string, String string2) {
        Object t2 = this.aBn.l1(string);
        return t2 != null ? t2.toString() : string2;
    }

    public boolean has(String string) {
        return this.aBn.has(string);
    }

    private boolean w(Object object) {
        return object instanceof String || object instanceof Number || object instanceof Boolean || object instanceof Character;
    }

    private boolean x(Object object) {
        if (this.w(object)) {
            return true;
        }
        if (object instanceof List) {
            List list = (List)object;
            for (Object e2 : list) {
                if (e2 == null || this.w(e2)) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public void c(String string, Object object) {
        if (object != null && !this.w(object)) {
            throw new IllegalArgumentException(aBo);
        }
        this.o1(string).add(object);
    }

    public void p1(String string) {
        this.o1(string).clear();
    }

    public boolean d(String string, Object object) {
        return this.o1(string).contains(object);
    }

    public Object d(String string, int n2) {
        List<Object> list = this.o1(string);
        if (n2 >= 0 && n2 < list.size()) {
            return list.get(n2);
        }
        return null;
    }

    public boolean e(String string, Object object) {
        List<Object> list = this.o1(string);
        return list.remove(object);
    }

    public Object e(String string, int n2) {
        List<Object> list = this.o1(string);
        if (n2 >= 0 && n2 < list.size()) {
            return list.remove(n2);
        }
        return null;
    }

    public void a(String string, int n2, Object object) {
        if (object != null && !this.w(object)) {
            throw new IllegalArgumentException(aBo);
        }
        List<Object> list = this.o1(string);
        while (list.size() <= n2) {
            list.add(null);
        }
        list.set(n2, object);
    }

    public int q0(String string) {
        return this.o1(string).size();
    }

    public void a(DataKey dataKey) {
        this.aBn.a(dataKey);
    }

    public void n0(String string) {
        this.aBn.n0(string);
    }

    public void b(DataKey dataKey) {
        this.aBn.b(dataKey);
    }

    public void a(String string, Object object) {
        if (object == null) {
            this.aBn.n0(string);
            return;
        }
        if (!this.x(object)) {
            throw new IllegalArgumentException(aBp + object.getClass().getName());
        }
        if (object instanceof List) {
            this.aBn.a(string, object);
        } else {
            this.aBn.f(string, object);
        }
    }

    public int size() {
        return this.aBn.size();
    }

    static {
        aBo = nL.h("VvPAFp/ybZiBohns1/f9wT4rn2kkCWZOvneCjVdAFX0BCw==", -1074047612);
        aBp = nL.h("xflUxYVUELtvuQbnwsD+IMSHbc9Z+RRxpOdIHWAncWQ1krQKSIIUFuM/RsznX9ZLv/XXcqIGkg5EKTVoFS4VzlPjurc=", 19207355);
    }
}

