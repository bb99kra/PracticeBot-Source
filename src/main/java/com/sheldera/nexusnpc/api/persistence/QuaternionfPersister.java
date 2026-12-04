/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;

public class QuaternionfPersister
implements Persister<Quaternionfc> {
    private static final /* synthetic */ String aHJ;
    private static final /* synthetic */ String aHK;
    private static final /* synthetic */ String aHL;
    private static final /* synthetic */ String aHM;

    public Quaternionfc o(DataKey dataKey) {
        if (!dataKey.op()) {
            return null;
        }
        return new Quaternionf(dataKey.getDouble(aHJ), dataKey.getDouble(aHK), dataKey.getDouble(aHL), dataKey.getDouble(aHM, 1.0));
    }

    @Override
    public void a(Quaternionfc quaternionfc, DataKey dataKey) {
        dataKey.setDouble(aHJ, quaternionfc.x());
        dataKey.setDouble(aHK, quaternionfc.y());
        dataKey.setDouble(aHL, quaternionfc.z());
        dataKey.setDouble(aHM, quaternionfc.w());
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.o(dataKey);
    }

    static {
        aHJ = nL.h("nA==", -427067509);
        aHK = nL.h("mA==", 735725614);
        aHL = nL.h("eA==", -619039848);
        aHM = nL.h("aQ==", 755179877);
    }
}

