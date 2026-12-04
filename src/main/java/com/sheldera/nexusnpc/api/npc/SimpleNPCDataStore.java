/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.base.Splitter
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.api.npc;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Storage;
import com.sheldera.practicebot.x.nL;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.bukkit.entity.EntityType;

public class SimpleNPCDataStore
implements NPCDataStore {
    private final Storage aFp;
    private static final String aFq = nL.h("oCI9FUXOMBWb5/b2GKy8wcVcd2duSx8s0g3OnWgoJP0Y3slqksxAqm0=", -39743348);
    private static final String aFr = nL.h("lrKjEAXqFnM08IG4ahy7Np7S9+mbbHQnm2NjSLwXy4+jSB2jaWE6", -233995240);
    private static final /* synthetic */ String aFs;
    private static final /* synthetic */ String aFt;
    private static final /* synthetic */ String aFu;
    private static final /* synthetic */ String aFv;
    private static final /* synthetic */ String aFw;
    private static final /* synthetic */ String aFx;
    private static final /* synthetic */ String aFy;
    private static final /* synthetic */ String aFz;
    private static final /* synthetic */ String aFA;
    private static final /* synthetic */ String aFB;
    private static final /* synthetic */ String aFC;
    private static final /* synthetic */ String aFD;

    public SimpleNPCDataStore(Storage storage) {
        this.aFp = storage;
    }

    @Override
    public void ah(NPC nPC) {
        this.aFp.Y(aFs).B(Integer.toString(nPC.mY()));
    }

    @Override
    public void c(Iterable<String> iterable) {
        for (DataKey dataKey : this.aFp.Y(aFs).om()) {
            Set set = Splitter.on((char)',').splitToStream((CharSequence)dataKey.getString(aFt)).collect(Collectors.toSet());
            DataKey dataKey2 = dataKey.z1(aFu);
            for (String string : iterable) {
                string = string.toLowerCase(Locale.ROOT);
                dataKey2.B(string);
                set.remove(string);
            }
            dataKey.setString(aFt, Joiner.on((char)',').join(set));
        }
    }

    @Override
    public int a(NPCRegistry nPCRegistry) {
        DataKey dataKey = this.aFp.Y("");
        int n2 = dataKey.getInt(aFv, -1);
        if (n2 == -1 || nPCRegistry.N(n2 + 1) != null) {
            int n3 = Integer.MIN_VALUE;
            for (NPC nPC : nPCRegistry) {
                if (nPC.mY() <= n3) continue;
                n3 = nPC.mY();
            }
            n2 = n3 == Integer.MIN_VALUE ? 0 : n3 + 1;
        } else {
            ++n2;
        }
        dataKey.setInt(aFv, n2);
        return n2;
    }

    @Override
    public void b(NPCRegistry nPCRegistry) {
        for (DataKey dataKey : this.aFp.Y(aFs).ok()) {
            int n2 = Integer.parseInt(dataKey.name());
            if (!dataKey.A(aFw)) {
                Messaging.a(aFx, n2);
                continue;
            }
            String string = dataKey.z1(aFu).getString(aFy, aFz);
            EntityType entityType = SimpleNPCDataStore.t0(string);
            if (entityType == null) {
                Messaging.a(aFA, string);
                continue;
            }
            NPC nPC = nPCRegistry.a(entityType, !dataKey.getString(aFB).isEmpty() ? UUID.fromString(dataKey.getString(aFB)) : UUID.randomUUID(), n2, dataKey.getString(aFw));
            nPC.load(dataKey);
        }
    }

    @Override
    public void nl() {
        this.aFp.oJ();
    }

    @Override
    public void nm() {
        this.aFp.oK();
    }

    @Override
    public void nn() {
        this.aFp.save();
    }

    @Override
    public void ai(NPC nPC) {
        nPC.save(this.aFp.Y(aFC + nPC.mY()));
    }

    @Override
    public void c(NPCRegistry nPCRegistry) {
        for (NPC nPC : nPCRegistry) {
            this.ai(nPC);
        }
    }

    public static NPCDataStore a(Storage storage) {
        return new SimpleNPCDataStore(storage);
    }

    private static EntityType t0(String string) {
        EntityType entityType;
        try {
            entityType = EntityType.valueOf((String)string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            entityType = EntityType.fromName((String)string);
        }
        if (entityType != null) {
            return entityType;
        }
        return (EntityType)SimpleNPCDataStore.a((Enum[])EntityType.values(), (String)string);
    }

    private static <T extends Enum<?>> T a(T[] TArray, String string) {
        T t2 = null;
        for (T t3 : TArray) {
            String string2 = ((Enum)t3).name();
            if (!string2.matches(string) && !string2.equalsIgnoreCase(string) && !string2.replace(aFD, "").equalsIgnoreCase(string) && !string2.replace('_', '-').equalsIgnoreCase(string) && !string2.replace('_', ' ').equalsIgnoreCase(string) && !string2.startsWith(string)) continue;
            t2 = t3;
            break;
        }
        return t2;
    }

    static {
        aFs = nL.h("j3Mz", 6074371);
        aFt = nL.h("Gc0mQWJBIR0VZg==", -1638099123);
        aFu = nL.h("X9kWP7wa", 2077528695);
        aFv = nL.h("bUsWuMLZXUb6gjQEcK+n0+jMqQ==", -138510987);
        aFw = nL.h("fnyYUw==", 1917851566);
        aFx = nL.h("fXV/MdeLQc2kawa6Nn2iS1veybpdCEnRRNnZNDoNj2g98OKd6Mvkhng=", 1167031960);
        aFy = nL.h("jSlsmg==", 1800832634);
        aFz = nL.h("eCaSMQca", 2118457380);
        aFA = nL.h("nZ0WkwiteiqrDcrwsXyICjmsyvTvlM2DuAG/52D32Ufk+yr3y7Sr", 1062915076);
        aFB = nL.h("MjmDVg==", -1023870685);
        aFC = nL.h("mdYZdA==", 1173136704);
        aFD = nL.h("eA==", -224474427);
    }
}

