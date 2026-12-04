/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;

public interface Persister<T> {
    public T f(DataKey var1);

    public void a(T var1, DataKey var2);
}

