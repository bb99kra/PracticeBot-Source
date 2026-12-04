/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nP;
import com.sheldera.practicebot.x.nX;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

final class nW {
    static final String cpI = nL.h("xdotetHRTQ==", -1300093065);
    static final String cpJ = nL.h("cndyMAS2c84=", 665790904);
    private static final int cpK = 512;
    private static final int cpL = 4096;
    private static final /* synthetic */ String cpM;
    private static final /* synthetic */ String cpN;
    private static final /* synthetic */ String cpO;
    private static final /* synthetic */ String cpP;
    private static final /* synthetic */ String cpQ;
    private static final /* synthetic */ String cpR;
    private static final /* synthetic */ String cpS;
    private static final /* synthetic */ String cpT;
    private static final /* synthetic */ String cpU;
    private static final /* synthetic */ String cpV;
    private static final /* synthetic */ String cpW;
    private static final /* synthetic */ String cpX;
    private static final /* synthetic */ String cpY;
    private static final /* synthetic */ String cpZ;
    private static final /* synthetic */ String cqa;
    private static final /* synthetic */ String cqb;
    private static final /* synthetic */ String cqc;
    private static final /* synthetic */ String cqd;
    private static final /* synthetic */ String cqe;
    private static final /* synthetic */ String cqf;
    private static final /* synthetic */ String cqg;
    private static final /* synthetic */ String cqh;

    private nW() {
    }

    static String c(String string, String string2, String string3) {
        String string4;
        String string5 = nP.normalize(string);
        String string6 = string2 == null ? "" : string2.trim().toLowerCase();
        String string7 = string4 = string3 == null ? "" : string3.trim();
        if (!string5.matches(cpM)) {
            throw new IllegalArgumentException(cpN);
        }
        if (!string6.matches(cpO)) {
            throw new IllegalArgumentException(cpP);
        }
        if (!string4.matches(cpQ)) {
            throw new IllegalArgumentException(cpR);
        }
        String string8 = "PB2REQ|" + string5 + "|" + string6 + "|" + string4;
        return "PBREQ1." + Base64.getUrlEncoder().withoutPadding().encodeToString(string8.getBytes(StandardCharsets.UTF_8));
    }

    static nX cI(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.trim();
        if (!string2.startsWith(cpS) || string2.length() > 512) {
            throw new IllegalArgumentException(cpT);
        }
        try {
            String string4 = new String(Base64.getUrlDecoder().decode(string2.substring(cpS.length())), StandardCharsets.UTF_8);
            String[] stringArray = string4.split(cpU, -1);
            if (stringArray.length != 4 || !cpV.equals(stringArray[0])) {
                throw new IllegalArgumentException(cpW);
            }
            nW.c(stringArray[1], stringArray[2], stringArray[3]);
            return new nX(stringArray[1], stringArray[2], stringArray[3]);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw illegalArgumentException;
        }
        catch (Exception exception) {
            throw new IllegalArgumentException(cpT, exception);
        }
    }

    static String cJ(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.trim();
        if (string2.length() > 4096) {
            throw new IllegalArgumentException(cpX);
        }
        String[] stringArray = string2.split(cpY, -1);
        if (stringArray.length != 4 || !cpZ.equals(stringArray[0])) {
            throw new IllegalArgumentException(cqa);
        }
        String string4 = stringArray[1];
        if (!string4.matches(cqb)) {
            throw new IllegalArgumentException(cqc);
        }
        try {
            byte[] byArray = Base64.getUrlDecoder().decode(stringArray[2]);
            byte[] byArray2 = Base64.getUrlDecoder().decode(stringArray[3]);
            if (byArray.length == 0 || byArray.length > 1024 || byArray2.length < 128 || byArray2.length > 1024) {
                throw new IllegalArgumentException(cqd);
            }
            String string5 = new String(byArray, StandardCharsets.UTF_8);
            String string6 = Base64.getEncoder().encodeToString(byArray2);
            return "{\"valid\":true,\"keyId\":\"" + nW.cD(string4) + "\",\"payloadV2\":\"" + nW.cD(string5) + "\",\"signatureV2\":\"" + string6 + "\"}";
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw illegalArgumentException;
        }
        catch (Exception exception) {
            throw new IllegalArgumentException(cqa, exception);
        }
    }

    private static String cD(String string) {
        return string.replace(cqe, cqf).replace(cqg, cqh);
    }

    static {
        cpM = nL.h("7ls1ZWUrI4wVexwsZn+CxG5uv0/ASP9Vl0WZm9RjLynZwjY3573Cd+Rkjl/AqL7uPoNyZo/Bbwpc/dlyw/eBIPuKTXH3xpem58b/Ap2XL+2XQ1xEADLqFXM=", 849489259);
        cpN = nL.h("RHC4pne7IuxHeu0W+z74cy+A3Y4=", -1774607785);
        cpO = nL.h("NlW3oNWaBZGItRyrBXA=", -544269073);
        cpP = nL.h("OZj+QeQPb2UpGdyO04Wo5dUzW0c=", -2117276744);
        cpQ = nL.h("sn0I0jfIJdiAUr5vuecpklz0elOCM/A=", -1122804251);
        cpR = nL.h("0ye/Xbob/RJmM315BxDZ", -1380993701);
        cpS = nL.h("M+aDnc5JIw==", -1812120098);
        cpT = nL.h("x2we6SL4q8zuMa94nNZ/y+vewFQ=", 438005096);
        cpU = nL.h("nXA=", -458947727);
        cpV = nL.h("BqmXyZ5M", -1413134813);
        cpW = nL.h("QJMsc0n6ZeUJEphh5F9cnhodP6rJjFs=", -2104186792);
        cpX = nL.h("UwvgNip7EnkRyhVmI+390MO3SkzN", 820084443);
        cpY = nL.h("ESk=", -1360704998);
        cpZ = nL.h("t/uhePvrHBo=", -1193312670);
        cqa = nL.h("+13U2qsztJ0CdzEvZzxsvUcxkQ==", 42365464);
        cqb = nL.h("51LagMzvNaF/9z3I1PU4mcYET1GR", -561395326);
        cqc = nL.h("NlATQlOJk8BoA73E84b/6Sfs8zM=", -870954457);
        cqd = nL.h("6T4SXyID1YIMtsFLmg40sw8WsFuVUPqd", 1330253598);
        cqe = nL.h("RA==", -876185039);
        cqf = nL.h("/og=", 2087311434);
        cqg = nL.h("Pg==", -452165850);
        cqh = nL.h("zcM=", -1545773927);
    }
}

