/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bukkit.entity.EntityType;

final class fB {
    private static final /* synthetic */ String akG;
    private static final /* synthetic */ String akH;
    private static final /* synthetic */ String akI;
    private static final /* synthetic */ String akJ;
    private static final /* synthetic */ String akK;
    private static final /* synthetic */ String akL;
    private static final /* synthetic */ String akM;
    private static final /* synthetic */ String akN;
    private static final /* synthetic */ String akO;
    private static final /* synthetic */ String akP;
    private static final /* synthetic */ String akQ;
    private static final /* synthetic */ String akR;
    private static final /* synthetic */ String akS;
    private static final /* synthetic */ String akT;
    private static final /* synthetic */ String akU;
    private static final /* synthetic */ String akV;
    private static final /* synthetic */ String akW;
    private static final /* synthetic */ String akX;
    private static final /* synthetic */ String akY;
    private static final /* synthetic */ String akZ;
    private static final /* synthetic */ String ala;
    private static final /* synthetic */ String alb;

    private fB() {
    }

    static List<String> b(EntityType entityType) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(akG);
        arrayList.add(akH);
        if (entityType == EntityType.PLAYER) {
            arrayList.addAll(Arrays.asList(akI, akJ, akK, akL, akM, akN, akO));
        } else if (entityType == EntityType.CAT) {
            arrayList.addAll(Arrays.asList(akJ, akK));
        } else if (entityType == EntityType.WOLF || entityType == EntityType.PARROT) {
            arrayList.add(akJ);
        } else if (entityType == EntityType.FOX) {
            arrayList.addAll(Arrays.asList(akJ, akK, akI));
        } else if (entityType == EntityType.PANDA) {
            arrayList.addAll(Arrays.asList(akJ, akP, akQ, akR));
        } else if (entityType == EntityType.CAMEL) {
            arrayList.add(akJ);
        } else if (entityType == EntityType.WARDEN) {
            arrayList.addAll(Arrays.asList(akS, akT, akU, akV, akO));
        } else if (entityType == EntityType.FROG) {
            arrayList.addAll(Arrays.asList(akW, akX, akY, akO));
        } else if (entityType == EntityType.GOAT) {
            arrayList.addAll(Arrays.asList(akY, akO));
        } else if (entityType == EntityType.BREEZE) {
            arrayList.addAll(Arrays.asList(akZ, ala, alb, akO));
        } else if (entityType != null && entityType.isAlive()) {
            arrayList.add(akO);
        }
        return arrayList;
    }

    static {
        akG = nL.h("x4B9NxkfOA==", -1095066755);
        akH = nL.h("53fGO0EZz6Q=", 439378296);
        akI = nL.h("byaWTC1bIFTj", -1940334895);
        akJ = nL.h("7gu0ec3cNQ==", 716738066);
        akK = nL.h("5FXV5SuuV5E=", -858907846);
        akL = nL.h("UGy6d2G9600=", -473047677);
        akM = nL.h("Jv8PggcfW2DtUOg=", -1410843905);
        akN = nL.h("gsew/2ZbWESZAng=", -1944028440);
        akO = nL.h("Q+LenIk=", -1898470898);
        akP = nL.h("t1R9KWrC2Q==", -1580946376);
        akQ = nL.h("BZ4MWS+rwQ==", 257118564);
        akR = nL.h("Km7ijfUO9iA=", 288054275);
        akS = nL.h("qOU8lmGiHA==", -1592820509);
        akT = nL.h("hZ5qqGNSFT0=", 1139006723);
        akU = nL.h("3rXBWNXSyg==", -1382552389);
        akV = nL.h("bfTeA22TjDQ=", 1958105746);
        akW = nL.h("nOZ1peg6XcA=", 1831057115);
        akX = nL.h("taNhyQsICbo9iKmm", -1175404504);
        akY = nL.h("GKA/GGYYrFVARgmU", 250208063);
        akZ = nL.h("AgZ95+SMMVM=", -428727766);
        ala = nL.h("Ft52T3jG7mQ=", 1805132895);
        alb = nL.h("y2SVAqmNhg==", 1874874182);
    }
}

