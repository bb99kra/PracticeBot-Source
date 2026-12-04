/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import org.bukkit.util.Vector;

public class VectorPersister
implements Persister<Vector> {
    private static final /* synthetic */ String aHQ;
    private static final /* synthetic */ String aHR;
    private static final /* synthetic */ String aHS;

    public Vector r(DataKey dataKey) {
        if (!dataKey.op()) {
            return null;
        }
        return new Vector(dataKey.getDouble(aHQ), dataKey.getDouble(aHR), dataKey.getDouble(aHS));
    }

    @Override
    public void a(Vector vector, DataKey dataKey) {
        dataKey.setDouble(aHQ, vector.getX());
        dataKey.setDouble(aHR, vector.getY());
        dataKey.setDouble(aHS, vector.getZ());
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.r(dataKey);
    }

    static {
        aHQ = nL.h("4A==", 1268691959);
        aHR = nL.h("bw==", 1127621986);
        aHS = nL.h("GA==", 1045733652);
    }
}

