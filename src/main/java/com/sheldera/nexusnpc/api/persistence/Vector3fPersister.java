/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class Vector3fPersister
implements Persister<Vector3fc> {
    private static final /* synthetic */ String aHN;
    private static final /* synthetic */ String aHO;
    private static final /* synthetic */ String aHP;

    public Vector3fc q(DataKey dataKey) {
        if (!dataKey.op()) {
            return null;
        }
        return new Vector3f().set(dataKey.getDouble(aHN), dataKey.getDouble(aHO), dataKey.getDouble(aHP));
    }

    @Override
    public void a(Vector3fc vector3fc, DataKey dataKey) {
        dataKey.setDouble(aHN, vector3fc.x());
        dataKey.setDouble(aHO, vector3fc.y());
        dataKey.setDouble(aHP, vector3fc.z());
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.q(dataKey);
    }

    static {
        aHN = nL.h("Xw==", 1996388557);
        aHO = nL.h("FQ==", -2013325677);
        aHP = nL.h("cw==", 1942322722);
    }
}

