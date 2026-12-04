/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 */
package com.sheldera.nexusnpc.api.persistence;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

public class PersisterRegistry<T>
implements Persister<T> {
    private final Map<String, WeakReference<Class<? extends T>>> aHz = new HashMap<String, WeakReference<Class<? extends T>>>();
    private static final /* synthetic */ String aHA;
    private static final /* synthetic */ String aHB;
    private static final /* synthetic */ String aHC;

    PersisterRegistry() {
    }

    @Override
    public T f(DataKey dataKey) {
        String string = dataKey.getString(aHA);
        WeakReference<Class<T>> weakReference = this.aHz.get(string);
        if (weakReference == null) {
            throw new IllegalStateException(aHB + string);
        }
        return PersistenceLoader.a((Class)weakReference.get(), dataKey);
    }

    public void a(String string, Class<? extends T> clazz) {
        this.aHz.put(string, new WeakReference<Class<? extends T>>(clazz));
    }

    public Iterable<Class<? extends T>> nM() {
        return Iterables.transform(this.aHz.values(), Reference::get);
    }

    @Override
    public void a(T t2, DataKey dataKey) {
        PersistenceLoader.a(t2, dataKey);
        Class<?> clazz = t2.getClass();
        for (Map.Entry<String, WeakReference<Class<T>>> entry : this.aHz.entrySet()) {
            if (clazz != entry.getValue().get()) continue;
            dataKey.setString(aHA, entry.getKey());
            return;
        }
        throw new IllegalStateException(aHC + t2);
    }

    static {
        aHA = nL.h("6U7BqQ==", -475967990);
        aHB = nL.h("/P9lJzZu1RKnV3RFa56PysAqDlthYrhqDYiEefDE", 797189233);
        aHC = nL.h("1bzb4zwVKFbQ3BDV0rtpDJ1wXJBSV6fIDZlqKRZyvcjKNg==", -439329150);
    }
}

