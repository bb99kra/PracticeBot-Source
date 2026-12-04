/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.npc.templates;

import com.sheldera.nexusnpc.api.npc.templates.YamlReplacementAction;
import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;

class YamlReplacementAction$YRAPersister
implements Persister<YamlReplacementAction> {
    private static final /* synthetic */ String aGO;
    private static final /* synthetic */ String aGP;

    public YamlReplacementAction e(DataKey dataKey) {
        return new YamlReplacementAction(dataKey.getBoolean(aGO), dataKey.z1(aGP).on());
    }

    @Override
    public void a(YamlReplacementAction yamlReplacementAction, DataKey dataKey) {
        dataKey.setBoolean(aGO, yamlReplacementAction.aGK);
        dataKey.g(aGP, yamlReplacementAction.aGL);
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.e(dataKey);
    }

    static {
        aGO = nL.h("l3n+JuF+TP4=", 1256662388);
        aGP = nL.h("aQ+Em4pTxgOPcS71", -1973765180);
    }
}

