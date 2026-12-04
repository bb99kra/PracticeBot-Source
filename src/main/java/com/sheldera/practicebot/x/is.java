/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.core.lookup.StrSubstitutor
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.practicebot.x.nL;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import org.apache.logging.log4j.core.lookup.StrSubstitutor;

public class is
implements Function<String, String> {
    private final Map<String, String> bnT = Maps.newHashMapWithExpectedSize((int)5);
    private static final /* synthetic */ String bnU;
    private static final /* synthetic */ String bnV;
    private static final /* synthetic */ String bnW;
    private static final /* synthetic */ String bnX;
    private static final /* synthetic */ String bnY;
    private static final /* synthetic */ String bnZ;
    private static final /* synthetic */ String boa;
    private static final /* synthetic */ String bob;
    private static final /* synthetic */ String boc;

    public is(long l2, TimeUnit timeUnit) {
        long l3 = TimeUnit.SECONDS.convert(l2, timeUnit);
        long l4 = TimeUnit.MINUTES.convert(l2, timeUnit);
        long l5 = TimeUnit.HOURS.convert(l2, timeUnit);
        long l6 = TimeUnit.DAYS.convert(l2, timeUnit);
        this.bnT.put(bnU, "" + l3);
        this.bnT.put(bnV, "" + (l3 - TimeUnit.SECONDS.convert(l4, TimeUnit.MINUTES)));
        this.bnT.put(bnW, "" + l4);
        this.bnT.put(bnX, "" + (l4 - TimeUnit.MINUTES.convert(l5, TimeUnit.HOURS)));
        this.bnT.put(bnY, "" + l5);
        this.bnT.put(bnZ, "" + (l5 - TimeUnit.HOURS.convert(l6, TimeUnit.DAYS)));
        this.bnT.put(boa, "" + l6);
    }

    public String aN(String string) {
        return StrSubstitutor.replace((Object)string, this.bnT, (String)bob, (String)boc);
    }

    @Override
    public /* synthetic */ Object apply(Object object) {
        return this.aN((String)object);
    }

    static {
        bnU = nL.h("mV07PECfxQ==", -1993438490);
        bnV = nL.h("1j27a9ZfiNqPav91", -1754730120);
        bnW = nL.h("m4m5Q8yH1A==", 1573812311);
        bnX = nL.h("MnAkJDCN4Ym8ZGpp", -1423116189);
        bnY = nL.h("3mI3YlY=", -781237877);
        bnZ = nL.h("yhN4Htty5SflzA==", 1228624016);
        boa = nL.h("7CdRFw==", -44872564);
        bob = nL.h("Og==", -2031296954);
        boc = nL.h("fA==", 63857301);
    }
}

