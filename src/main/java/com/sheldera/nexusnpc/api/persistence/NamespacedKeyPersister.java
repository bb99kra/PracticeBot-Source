/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.NamespacedKey
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import org.bukkit.NamespacedKey;

public class NamespacedKeyPersister
implements Persister<NamespacedKey> {
    private static final /* synthetic */ String aHc;
    private static final /* synthetic */ String aHd;

    public NamespacedKey l(DataKey dataKey) {
        String string = dataKey.getString("");
        if (string == null || string.isEmpty() || string.equals(aHc)) {
            return null;
        }
        return SpigotUtil.U(dataKey.getString(""));
    }

    @Override
    public void a(NamespacedKey namespacedKey, DataKey dataKey) {
        dataKey.setString("", namespacedKey.getNamespace() + aHd + namespacedKey.getKey());
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.l(dataKey);
    }

    static {
        aHc = nL.h("jq4bpNSq1DYXdw==", -2146852022);
        aHd = nL.h("7w==", 187626891);
    }
}

