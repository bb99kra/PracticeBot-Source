/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  org.bukkit.conversations.Prompt
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.kA;
import com.sheldera.practicebot.x.kB;
import com.sheldera.practicebot.x.kC;
import com.sheldera.practicebot.x.kD;
import com.sheldera.practicebot.x.kE;
import com.sheldera.practicebot.x.kF;
import com.sheldera.practicebot.x.kG;
import com.sheldera.practicebot.x.kH;
import com.sheldera.practicebot.x.kI;
import com.sheldera.practicebot.x.kJ;
import com.sheldera.practicebot.x.kK;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.kO;
import com.sheldera.practicebot.x.kz;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.conversations.Prompt;

public class kP
implements Persister<kN> {
    private static final Map<String, Class<? extends Prompt>> byJ;
    private static final Map<String, Class<? extends kN>> byK;
    private static final /* synthetic */ String byL;
    private static final /* synthetic */ String byM;
    private static final /* synthetic */ String byN;
    private static final /* synthetic */ String byO;
    private static final /* synthetic */ String byP;
    private static final /* synthetic */ String byQ;
    private static final /* synthetic */ String byR;
    private static final /* synthetic */ String byS;

    public kN w(DataKey dataKey) {
        String string = dataKey.getString(byL);
        Class<? extends kN> clazz = byK.get(string);
        return clazz == null ? null : PersistenceLoader.a(clazz, dataKey);
    }

    @Override
    public void a(kN kN2, DataKey dataKey) {
        PersistenceLoader.a(kN2, dataKey);
        for (Map.Entry<String, Class<? extends kN>> entry : byK.entrySet()) {
            if (entry.getValue() != kN2.getClass()) continue;
            dataKey.setString(byL, entry.getKey());
            break;
        }
    }

    public static void a(String string, Class<? extends kN> clazz, Class<? extends kO> clazz2) {
        byK.put(string, clazz);
        byJ.put(string, clazz2);
    }

    public static String sx() {
        return Joiner.on((String)byM).join(byJ.keySet());
    }

    public static Prompt bH(String string) {
        Class<? extends Prompt> clazz = byJ.get(string);
        if (clazz == null) {
            return null;
        }
        try {
            return clazz.newInstance();
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.w(dataKey);
    }

    static {
        byL = nL.h("ceWkAg==", -1155220812);
        byM = nL.h("ET8=", -206872627);
        byN = nL.h("/DdDsWbZ8XLP", -1779520526);
        byO = nL.h("4Fa/qFNgJg==", 1776043457);
        byP = nL.h("Y2DG8A==", 2063683335);
        byQ = nL.h("FyvHmJw=", -427617142);
        byR = nL.h("fQWn8rIOuPc=", -1394984729);
        byS = nL.h("jeaChnY=", -608430733);
        byJ = new HashMap<String, Class<? extends Prompt>>();
        byK = new HashMap<String, Class<? extends kN>>();
        kP.a(byN, kz.class, kA.class);
        kP.a(byO, kD.class, kE.class);
        kP.a(byP, kB.class, kC.class);
        kP.a(byQ, kF.class, kG.class);
        kP.a(byR, kJ.class, kK.class);
        kP.a(byS, kH.class, kI.class);
    }
}

