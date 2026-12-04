/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Primitives
 */
package com.sheldera.nexusnpc.api.npc;

import com.google.common.primitives.Primitives;
import com.sheldera.nexusnpc.api.npc.MetadataStore;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.SimpleMetadataStore$MetadataObject;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class SimpleMetadataStore
implements MetadataStore {
    private final Map<String, SimpleMetadataStore$MetadataObject> aFg = new HashMap<String, SimpleMetadataStore$MetadataObject>();
    private final SimpleMetadataStore$MetadataObject[] aFh = new SimpleMetadataStore$MetadataObject[NPC$Metadata.values().length];
    private long aeZ;
    private static final /* synthetic */ String aFi;
    private static final /* synthetic */ String aFj;
    private static final /* synthetic */ String aFk;
    private static final /* synthetic */ String aFl;
    private static final /* synthetic */ String aFm;

    private void y(Object object) {
        boolean bl2;
        Objects.requireNonNull(object, aFi);
        boolean bl3 = bl2 = object instanceof String || object instanceof Boolean || object instanceof Number;
        if (!bl2) {
            throw new IllegalArgumentException(aFj);
        }
    }

    @Override
    public MetadataStore no() {
        SimpleMetadataStore simpleMetadataStore = new SimpleMetadataStore();
        simpleMetadataStore.aFg.putAll(this.aFg);
        System.arraycopy(this.aFh, 0, simpleMetadataStore.aFh, 0, this.aFh.length);
        simpleMetadataStore.aeZ = this.aeZ;
        return simpleMetadataStore;
    }

    @Override
    public <T> T a(NPC$Metadata nPC$Metadata) {
        Objects.requireNonNull(nPC$Metadata, aFk);
        SimpleMetadataStore$MetadataObject simpleMetadataStore$MetadataObject = this.aFh[nPC$Metadata.ordinal()];
        return (T)(simpleMetadataStore$MetadataObject == null ? null : simpleMetadataStore$MetadataObject.aFo);
    }

    @Override
    public <T> T a(NPC$Metadata nPC$Metadata, T t2) {
        T t3 = this.a(nPC$Metadata);
        return t3 == null ? t2 : t3;
    }

    @Override
    public <T> T l1(String string) {
        Objects.requireNonNull(string, aFk);
        SimpleMetadataStore$MetadataObject simpleMetadataStore$MetadataObject = this.aFg.get(string);
        return (T)(simpleMetadataStore$MetadataObject == null ? null : simpleMetadataStore$MetadataObject.aFo);
    }

    @Override
    public <T> T b(String string, T t2) {
        T t3 = this.l1(string);
        return t3 == null ? t2 : t3;
    }

    @Override
    public boolean b(NPC$Metadata nPC$Metadata) {
        Objects.requireNonNull(nPC$Metadata, aFk);
        return this.aFh[nPC$Metadata.ordinal()] != null;
    }

    @Override
    public boolean has(String string) {
        Objects.requireNonNull(string, aFk);
        return this.aFg.containsKey(string);
    }

    @Override
    public void a(DataKey dataKey) {
        this.aFg.entrySet().removeIf(entry -> ((SimpleMetadataStore$MetadataObject)entry.getValue()).aFn);
        for (int i2 = 0; i2 < this.aFh.length; ++i2) {
            SimpleMetadataStore$MetadataObject object = this.aFh[i2];
            if (object == null || !object.aFn) continue;
            this.aFh[i2] = null;
        }
        for (DataKey dataKey2 : dataKey.om()) {
            NPC$Metadata nPC$Metadata = NPC$Metadata.byKey(dataKey2.name());
            if (nPC$Metadata != null) {
                this.aFh[nPC$Metadata.ordinal()] = new SimpleMetadataStore$MetadataObject(dataKey2.y1(""), true);
                continue;
            }
            this.aFg.put(dataKey2.name(), new SimpleMetadataStore$MetadataObject(dataKey2.y1(""), true));
        }
        ++this.aeZ;
    }

    @Override
    public void c(NPC$Metadata nPC$Metadata) {
        Objects.requireNonNull(nPC$Metadata, aFk);
        if (this.aFh[nPC$Metadata.ordinal()] != null) {
            this.aFh[nPC$Metadata.ordinal()] = null;
            ++this.aeZ;
        }
    }

    @Override
    public void n0(String string) {
        Objects.requireNonNull(string, aFk);
        if (this.aFg.remove(string) != null) {
            ++this.aeZ;
        }
    }

    @Override
    public void b(DataKey dataKey) {
        Objects.requireNonNull(dataKey, aFk);
        for (Map.Entry<String, SimpleMetadataStore$MetadataObject> entry : this.aFg.entrySet()) {
            if (!entry.getValue().aFn) continue;
            dataKey.g(entry.getKey(), entry.getValue().aFo);
        }
        NPC$Metadata[] nPC$MetadataArray = NPC$Metadata.values();
        for (int i2 = 0; i2 < this.aFh.length; ++i2) {
            SimpleMetadataStore$MetadataObject simpleMetadataStore$MetadataObject = this.aFh[i2];
            if (simpleMetadataStore$MetadataObject == null || !simpleMetadataStore$MetadataObject.aFn) continue;
            dataKey.g(nPC$MetadataArray[i2].getKey(), simpleMetadataStore$MetadataObject.aFo);
        }
    }

    @Override
    public void b(NPC$Metadata nPC$Metadata, Object object) {
        Objects.requireNonNull(nPC$Metadata, aFk);
        if (object == null) {
            this.c(nPC$Metadata);
        } else {
            if (!nPC$Metadata.accepts(object.getClass())) {
                throw new IllegalArgumentException(aFl + nPC$Metadata.getType());
            }
            this.a(nPC$Metadata, object, false);
        }
    }

    @Override
    public void a(String string, Object object) {
        Objects.requireNonNull(string, aFk);
        if (object == null) {
            this.n0(string);
        } else {
            this.a(string, object, false);
        }
    }

    @Override
    public void c(NPC$Metadata nPC$Metadata, Object object) {
        Objects.requireNonNull(nPC$Metadata, aFk);
        if (object == null) {
            this.c(nPC$Metadata);
        } else {
            if (!nPC$Metadata.accepts(object.getClass())) {
                throw new IllegalArgumentException(aFl + nPC$Metadata.getType());
            }
            if (nPC$Metadata.getType().getRawType() != String.class && !nPC$Metadata.getType().isPrimitive() && !Primitives.isWrapperType((Class)nPC$Metadata.getType().getRawType())) {
                throw new IllegalArgumentException((Object)((Object)nPC$Metadata) + aFm + object);
            }
            this.a(nPC$Metadata, object, true);
        }
    }

    @Override
    public void f(String string, Object object) {
        Objects.requireNonNull(string, aFk);
        if (object == null) {
            this.n0(string);
        } else {
            this.y(object);
            this.a(string, object, true);
        }
    }

    @Override
    public int size() {
        int n2 = this.aFg.size();
        for (SimpleMetadataStore$MetadataObject simpleMetadataStore$MetadataObject : this.aFh) {
            if (simpleMetadataStore$MetadataObject == null) continue;
            ++n2;
        }
        return n2;
    }

    @Override
    public long hl() {
        return this.aeZ;
    }

    private void a(NPC$Metadata nPC$Metadata, Object object, boolean bl2) {
        SimpleMetadataStore$MetadataObject simpleMetadataStore$MetadataObject = this.aFh[nPC$Metadata.ordinal()];
        if (simpleMetadataStore$MetadataObject != null && simpleMetadataStore$MetadataObject.aFn == bl2 && Objects.equals(simpleMetadataStore$MetadataObject.aFo, object)) {
            return;
        }
        this.aFh[nPC$Metadata.ordinal()] = new SimpleMetadataStore$MetadataObject(object, bl2);
        ++this.aeZ;
    }

    private void a(String string, Object object, boolean bl2) {
        SimpleMetadataStore$MetadataObject simpleMetadataStore$MetadataObject = this.aFg.get(string);
        if (simpleMetadataStore$MetadataObject != null && simpleMetadataStore$MetadataObject.aFn == bl2 && Objects.equals(simpleMetadataStore$MetadataObject.aFo, object)) {
            return;
        }
        this.aFg.put(string, new SimpleMetadataStore$MetadataObject(object, bl2));
        ++this.aeZ;
    }

    public /* synthetic */ Object clone() {
        return this.no();
    }

    static {
        aFi = nL.h("tI30DX0g1v/NOGaiKMbugJ4gDA==", -1218521467);
        aFj = nL.h("JSnQNSJMqTi2+A95uqyDjzcO4no5", -814752064);
        aFk = nL.h("AmzX53GrqzoHdaKjS9ZWmc/e", 462437686);
        aFl = nL.h("0bGKcJU/47RhZo7iXuz8BvoVsKUFd6/y", -1637762846);
        aFm = nL.h("7FC253e2Ed2OxaBypD1nYO/xQDDHZhmO5tYrzJ0=", 1440908943);
    }
}

