/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;

class PersistenceLoader$PersistenceLoaderPersister
implements Persister<Object> {
    private final Class<?> aHy;

    PersistenceLoader$PersistenceLoaderPersister(Class<?> clazz) {
        this.aHy = clazz;
    }

    @Override
    public Object f(DataKey dataKey) {
        return PersistenceLoader.a(this.aHy, dataKey);
    }

    @Override
    public void a(Object object, DataKey dataKey) {
        PersistenceLoader.a(object, dataKey);
    }
}

