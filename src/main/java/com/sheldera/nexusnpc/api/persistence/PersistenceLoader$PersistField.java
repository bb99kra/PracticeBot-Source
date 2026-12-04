/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Keyed
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader$PersistenceLoaderPersister;
import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.Map;
import org.bukkit.Keyed;

class PersistenceLoader$PersistField {
    private boolean aHp;
    Object aHq;
    final Persister<?> aHr;
    final Field aHs;
    final String aHt;
    final Persist aHu;
    private static final Object aHv;
    private static final /* synthetic */ String aHw;
    private static final /* synthetic */ String aHx;

    private PersistenceLoader$PersistField(Field field) {
        this.aHs = field;
        this.aHu = field.getAnnotation(Persist.class);
        this.aHt = this.aHu.value().equals(aHw) ? field.getName() : this.aHu.value();
        Class clazz = field.getType();
        if (field.getGenericType() instanceof ParameterizedType) {
            int n2 = Map.class.isAssignableFrom(field.getType()) ? 1 : 0;
            clazz = (Class)((ParameterizedType)field.getGenericType()).getActualTypeArguments()[n2];
        }
        if (this.aHu.nH() != Object.class) {
            clazz = this.aHu.nH();
        }
        this.aHr = this.aHu.nG() ? new PersistenceLoader$PersistenceLoaderPersister(clazz) : PersistenceLoader.a(field, clazz);
    }

    public <T> T get(Object object) {
        try {
            return (T)this.aHs.get(object);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return (T)aHv;
        }
    }

    public Class<?> nI() {
        return this.aHu.nE();
    }

    public DataKey m(DataKey dataKey) {
        return this.aHu.namespace().isEmpty() ? dataKey : dataKey.y0(aHx + this.aHu.namespace());
    }

    public Class<?> nJ() {
        return this.aHs.getType();
    }

    public Class<?> nK() {
        return this.aHu.nH() == Object.class ? this.nJ() : this.aHu.nH();
    }

    public boolean z(Object object) {
        return this.aHq != null && this.aHq.equals(object);
    }

    public boolean nL() {
        return this.aHu.required();
    }

    public void aa(Object object) {
        if (this.aHp) {
            return;
        }
        try {
            this.aHq = this.aHs.get(object);
            this.aHp = true;
            if (!(this.aHq == null || this.aHq.getClass().isPrimitive() || this.aHq instanceof Number || this.aHq instanceof Enum || this.aHq instanceof Boolean || this.aHq instanceof String || PersistenceLoader.awQ && this.aHq instanceof Keyed)) {
                this.aHq = null;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void set(Object object, Object object2) {
        try {
            this.aHs.set(object, object2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    static {
        aHw = nL.h("aClE11srucWCOz9QEw==", -1885726213);
        aHx = nL.h("FT1AVgcpwg==", -992526133);
        aHv = new Object();
    }
}

