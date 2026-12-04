/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;

public interface Persistable {
    public void load(DataKey var1);

    public void save(DataKey var1);
}

