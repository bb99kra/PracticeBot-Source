/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.Property
 */
package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.sheldera.practicebot.x.kY;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.util.Collection;

public class ln {
    public final String bMz;
    public final String bMA;
    public final String bMB;
    private static MethodHandle bzz;
    private static MethodHandle bMC;
    private static MethodHandle bMD;
    private static MethodHandle bzA;
    private static final /* synthetic */ String bME;
    private static final /* synthetic */ String bMF;
    private static final /* synthetic */ String bMG;
    private static final /* synthetic */ String bMH;
    private static final /* synthetic */ String bMI;
    private static final /* synthetic */ String bMJ;
    private static final /* synthetic */ String bMK;
    private static final /* synthetic */ String bML;
    private static final /* synthetic */ String bMM;

    public ln(String string, String string2, String string3) {
        this.bMz = string;
        this.bMB = string2;
        this.bMA = string3;
    }

    public GameProfile ap(Object object) {
        kY kY2 = kY.aq(object);
        kY2.bzu.removeAll((Object)bME);
        kY2.bzu.put((Object)bME, (Object)this);
        return kY2.ap(object);
    }

    public static ln av(Object object) {
        if (object == null) {
            return null;
        }
        try {
            return new ln(bzz.invoke(object), bMD.invoke(object), bMC.invoke(object));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static ln aw(Object object) {
        if (object == null) {
            return null;
        }
        kY kY2 = kY.aq(object);
        Collection collection = kY2.bzu.get((Object)bME);
        if (collection.size() == 0) {
            return null;
        }
        return (ln)kY2.bzu.get((Object)bME).iterator().next();
    }

    static {
        bME = nL.h("73hX3opyEi8=", 745719429);
        bMF = nL.h("/TRqpslSmvqki1mV2A==", 625905570);
        bMG = nL.h("YuWzP4geawaZHQ==", -1512043116);
        bMH = nL.h("yD84VG7SvA==", 44775732);
        bMI = nL.h("vOVMbw==", -131003485);
        bMJ = nL.h("1pxCenWhCVwqjf6J", -1723866108);
        bMK = nL.h("ix8RwsHS9fy2", 111096712);
        bML = nL.h("cg87N8wSlmw=", -86980512);
        bMM = nL.h("JwG0nQQ=", -432365231);
        bzz = null;
        bMC = null;
        bMD = null;
        bzA = null;
        bzA = lc.a(GameProfile.class, bMF, false, new Class[0]);
        if (bzA == null) {
            bzA = lc.a(GameProfile.class, bMG, false, new Class[0]);
        }
        if ((bzz = lc.a(Property.class, bMH, false, new Class[0])) == null) {
            bzz = lc.a(Property.class, bMI, false, new Class[0]);
        }
        if ((bMC = lc.a(Property.class, bMJ, false, new Class[0])) == null) {
            bMC = lc.a(Property.class, bMK, false, new Class[0]);
        }
        if ((bMD = lc.a(Property.class, bML, false, new Class[0])) == null) {
            bMD = lc.a(Property.class, bMM, false, new Class[0]);
        }
    }
}

