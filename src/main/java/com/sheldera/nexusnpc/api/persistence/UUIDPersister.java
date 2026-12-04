/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.UUID;

public class UUIDPersister
implements Persister<UUID> {
    public UUID p(DataKey dataKey) {
        try {
            return UUID.fromString(dataKey.getString(""));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    @Override
    public void a(UUID uUID, DataKey dataKey) {
        dataKey.setString("", uUID.toString());
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.p(dataKey);
    }
}

