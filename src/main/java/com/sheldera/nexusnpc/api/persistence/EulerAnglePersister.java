/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.EulerAngle
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import org.bukkit.util.EulerAngle;

public class EulerAnglePersister
implements Persister<EulerAngle> {
    private static final /* synthetic */ String aGQ;
    private static final /* synthetic */ String aGR;
    private static final /* synthetic */ String aGS;

    public EulerAngle i(DataKey dataKey) {
        if (!dataKey.op()) {
            return null;
        }
        double d2 = dataKey.getDouble(aGQ);
        double d3 = dataKey.getDouble(aGR);
        double d4 = dataKey.getDouble(aGS);
        return new EulerAngle(d2, d3, d4);
    }

    @Override
    public void a(EulerAngle eulerAngle, DataKey dataKey) {
        dataKey.setDouble(aGQ, eulerAngle.getX());
        dataKey.setDouble(aGR, eulerAngle.getY());
        dataKey.setDouble(aGS, eulerAngle.getZ());
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.i(dataKey);
    }

    static {
        aGQ = nL.h("BQ==", 1326302910);
        aGR = nL.h("lg==", 143609055);
        aGS = nL.h("zg==", -1495589213);
    }
}

