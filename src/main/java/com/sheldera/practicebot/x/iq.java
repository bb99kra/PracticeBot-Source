/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.ItemStorage;
import com.sheldera.practicebot.x.im;
import com.sheldera.practicebot.x.io;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;

public class iq
implements Persister<io> {
    private static final /* synthetic */ String bnA;
    private static final /* synthetic */ String bnB;
    private static final /* synthetic */ String bnC;
    private static final /* synthetic */ String bnD;
    private static final /* synthetic */ String bnE;
    private static final /* synthetic */ String bnF;
    private static final /* synthetic */ String bnG;
    private static final /* synthetic */ String bnH;
    private static final /* synthetic */ String bnI;
    private static final /* synthetic */ String bnJ;
    private static final /* synthetic */ String bnK;
    private static final /* synthetic */ String bnL;
    private static final /* synthetic */ String bnM;
    private static final /* synthetic */ String bnN;
    private static final /* synthetic */ String bnO;
    private static final /* synthetic */ String bnP;

    public io v(DataKey dataKey) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (DataKey object : dataKey.z1(bnA).ok()) {
            arrayList.add(object.getString(""));
        }
        ArrayList arrayList2 = new ArrayList();
        for (DataKey dataKey2 : dataKey.z1(bnB).ok()) {
            arrayList2.add(ItemStorage.u(dataKey2));
        }
        return new io(Integer.parseInt(dataKey.name()), dataKey.getString(bnC), im.valueOf(dataKey.getString(bnD)), dataKey.getBoolean(bnE, false), dataKey.getBoolean(bnF, false), dataKey.getInt(bnG, 0), arrayList, dataKey.getInt(bnH, 0), dataKey.getInt(bnI, 0), dataKey.getInt(bnJ, 0), dataKey.getInt(bnK, 0), dataKey.getDouble(bnL, -1.0), dataKey.getInt(bnM, -1), arrayList2, dataKey.getBoolean(bnN, false));
    }

    @Override
    public void a(io io2, DataKey dataKey) {
        int n2;
        dataKey.setString(bnC, io2.bnr);
        dataKey.setString(bnD, io2.bnv.name());
        if (io2.bnz) {
            dataKey.setBoolean(bnE, io2.bnz);
        }
        if (io2.bnx) {
            dataKey.setBoolean(bnN, io2.bnx);
        }
        if (io2.op) {
            dataKey.setBoolean(bnF, io2.op);
        }
        if (io2.bns > 0) {
            dataKey.setInt(bnG, io2.bns);
        }
        if (io2.bnt > 0) {
            dataKey.setInt(bnK, io2.bnt);
        }
        if (io2.aPp > 0) {
            dataKey.setInt(bnH, io2.aPp);
        }
        if (io2.bnu > 0) {
            dataKey.setInt(bnI, io2.bnu);
        }
        if (io2.delay > 0) {
            dataKey.setInt(bnJ, io2.delay);
        }
        if (io2.cost != -1.0) {
            dataKey.setDouble(bnL, io2.cost);
        }
        if (io2.experienceCost != -1) {
            dataKey.setInt(bnM, io2.experienceCost);
        }
        dataKey.B(bnA);
        for (n2 = 0; n2 < io2.bny.size(); ++n2) {
            dataKey.setString(bnO + n2, io2.bny.get(n2));
        }
        dataKey.B(bnB);
        for (n2 = 0; n2 < io2.bnw.size(); ++n2) {
            ItemStorage.a(dataKey.z1(bnP + n2), io2.bnw.get(n2));
        }
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.v(dataKey);
    }

    static {
        bnA = nL.h("52bPM0VT6mpyOxU=", -1281100142);
        bnB = nL.h("Z7+lA1pkGz0=", -1458796998);
        bnC = nL.h("lgpxp1GsKg==", 520065794);
        bnD = nL.h("KLUS7g==", -222915074);
        bnE = nL.h("xTxkWGjZ", -1983146463);
        bnF = nL.h("znw=", -2081983716);
        bnG = nL.h("1p0P8EMsTHs=", 492502151);
        bnH = nL.h("lw==", -465534807);
        bnI = nL.h("OnY=", 2112580524);
        bnJ = nL.h("P40IOrE=", 925490615);
        bnK = nL.h("+N5HN2uNT6nQuITKE9k=", -1528853712);
        bnL = nL.h("wTGeCw==", -1984244306);
        bnM = nL.h("eSB5hmT0q8ZfPrKl7Rg=", -402187992);
        bnN = nL.h("px7L", 1542390089);
        bnO = nL.h("FKBH3SWJw+k0Wgg7", -1103642555);
        bnP = nL.h("z24bPT65pL8O", 365416732);
    }
}

