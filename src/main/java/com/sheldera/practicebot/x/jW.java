/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Ints
 */
package com.sheldera.practicebot.x;

import com.google.common.primitives.Ints;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Storage;
import com.sheldera.nexusnpc.api.util.YamlStorage;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;

public class jW {
    @Persist(value="global", nG=true)
    public Map<String, ja> globalShops = new HashMap<String, ja>();
    @Persist(value="npc", nG=true)
    public Map<String, ja> npcShops = new HashMap<String, ja>();
    private final Storage btS;
    private static final /* synthetic */ String btT;

    public jW(YamlStorage yamlStorage) {
        this.btS = yamlStorage;
    }

    public ja bD(String string2) {
        return this.globalShops.computeIfAbsent(string2, string -> new ja((String)string));
    }

    public void a(ja ja2) {
        if (Messaging.ow()) {
            Messaging.d(btT, ja2.jx());
        }
        if (this.npcShops.containsKey(ja2.jx())) {
            this.npcShops.remove(ja2.jx());
        } else {
            this.globalShops.remove(ja2.jx());
        }
    }

    public ja bE(String string) {
        return this.globalShops.get(string);
    }

    public ja getShop(String string) {
        ja ja2;
        Integer n2 = Ints.tryParse((String)string);
        if (n2 != null && NexusCoreAPI.il().N(n2) != null) {
            string = NexusCoreAPI.il().N(n2).iE().toString();
        }
        return (ja2 = this.npcShops.get(string)) == null ? this.bE(string) : ja2;
    }

    public void rJ() {
        PersistenceLoader.b(this, this.btS.Y(""));
    }

    public boolean rK() {
        return this.btS.oJ();
    }

    public void nm() {
        this.btS.oK();
    }

    public void nn() {
        this.btS.save();
    }

    public void rL() {
        PersistenceLoader.a(this, this.btS.Y(""));
    }

    static {
        btT = nL.h("Yb49UB3Z5WF5S6JR0w==", 1595163062);
    }
}

