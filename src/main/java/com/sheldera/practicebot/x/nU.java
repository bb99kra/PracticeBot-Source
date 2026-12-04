/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nV;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Base64;

final class nU {
    private static final long coZ = 300L;
    private static final /* synthetic */ String cpa;
    private static final /* synthetic */ String cpb;
    private static final /* synthetic */ String cpc;
    private static final /* synthetic */ String cpd;
    private static final /* synthetic */ String cpe;
    private static final /* synthetic */ String cpf;
    private static final /* synthetic */ String cpg;
    private static final /* synthetic */ String cph;
    private static final /* synthetic */ String cpi;
    private static final /* synthetic */ String cpj;
    private static final /* synthetic */ String cpk;
    private static final /* synthetic */ String cpl;
    private static final /* synthetic */ String cpm;
    private static final /* synthetic */ String cpn;
    private static final /* synthetic */ String cpo;
    private static final /* synthetic */ String cpp;
    private static final /* synthetic */ String cpq;
    private static final /* synthetic */ String cpr;
    private static final /* synthetic */ String cps;
    private static final /* synthetic */ String cpt;
    private static final /* synthetic */ String cpu;
    private static final /* synthetic */ String cpv;
    private static final /* synthetic */ String cpw;
    private static final /* synthetic */ String cpx;
    private static final /* synthetic */ String cpy;
    private static final /* synthetic */ String cpz;
    private static final /* synthetic */ String cpA;
    private static final /* synthetic */ String cpB;
    private static final /* synthetic */ String cpC;
    private static final /* synthetic */ String cpD;

    private nU() {
    }

    static nV a(String string, String string2, String string3, String string4, long l2, String string5, String string6, String string7, String string8, long l3) {
        try {
            boolean bl2;
            int n2;
            int n3;
            int n4;
            int n5;
            int n6;
            if (!nU.cG(string)) {
                String string9 = nU.x(string, cpa);
                return nV.cH(string9 != null ? string9 : cpb);
            }
            String string10 = nU.x(string, cpc);
            String string11 = nU.x(string, cpd);
            String string12 = nU.x(string, cpe);
            if (string11 == null || string12 == null) {
                return nV.cH(cpf);
            }
            if (!string7.equals(string10)) {
                return nV.cH(cpg);
            }
            if (!nU.b(string12, string11, string8)) {
                return nV.cH(cph);
            }
            String[] stringArray = string12.split(cpi, -1);
            boolean bl3 = cpj.equals(string2);
            int n7 = n6 = bl3 ? 9 : 7;
            if (stringArray.length != n6 || !cpk.equals(stringArray[0]) || !string2.equals(stringArray[1])) {
                return nV.cH(cpl);
            }
            if (!stringArray[2].equals(string3)) {
                return nV.cH(cpm);
            }
            if (bl3) {
                if (stringArray[3].isBlank()) {
                    return nV.cH(cpn);
                }
                if (!stringArray[4].isBlank() && nU.d(stringArray[4], l3)) {
                    return nV.cH(cpo);
                }
                n5 = 5;
                n4 = 6;
                n3 = 7;
                n2 = 8;
            } else {
                n2 = 3;
                n5 = 4;
                n4 = 5;
                n3 = 6;
            }
            if (!stringArray[n2].equals(string6)) {
                return nV.cH(cpp);
            }
            boolean bl4 = bl2 = !bl3 && cpq.equals(stringArray[n3]);
            if (!bl2 && !stringArray[n3].equals(string5)) {
                return nV.cH(cpr);
            }
            long l4 = nU.e(stringArray[n5], -1L);
            if (l4 <= 0L) {
                return nV.cH(cps);
            }
            String string13 = nU.x(string, cpt);
            if (string13 != null && nU.e(string13, l4) != l4) {
                return nV.cH(cpu);
            }
            if (l4 > l3 + 300L) {
                return nV.cH(cpv);
            }
            if (l2 > 0L && l3 - l4 > l2) {
                return nV.cH(cpw);
            }
            if (string4 != null && !string4.isBlank() && !stringArray[n4].equals(string4)) {
                return nV.cH(cpx);
            }
            return nV.c(l4 * 1000L, nU.w(string12, string11));
        }
        catch (Exception exception) {
            return nV.cH("parse_error:" + exception.getMessage());
        }
    }

    static boolean b(String string, String string2, String string3) {
        try {
            byte[] byArray = Base64.getDecoder().decode(string3.replaceAll(cpy, ""));
            PublicKey publicKey = KeyFactory.getInstance(cpz).generatePublic(new X509EncodedKeySpec(byArray));
            Signature signature = Signature.getInstance(cpA);
            signature.initVerify(publicKey);
            signature.update(string.getBytes(StandardCharsets.UTF_8));
            return signature.verify(Base64.getDecoder().decode(string2));
        }
        catch (Exception exception) {
            return false;
        }
    }

    private static String w(String string, String string2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(cpB);
            messageDigest.update(string.getBytes(StandardCharsets.UTF_8));
            messageDigest.update((byte)0);
            messageDigest.update(string2.getBytes(StandardCharsets.US_ASCII));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(messageDigest.digest());
        }
        catch (Exception exception) {
            return "";
        }
    }

    private static boolean cG(String string) {
        return string != null && (string.contains(cpC) || string.contains(cpD));
    }

    private static String x(String string, String string2) {
        if (string == null) {
            return null;
        }
        String string3 = "\"" + string2 + "\":\"";
        String string4 = "\"" + string2 + "\": \"";
        int n2 = string.indexOf(string3);
        int n3 = string3.length();
        if (n2 < 0) {
            n2 = string.indexOf(string4);
            n3 = string4.length();
        }
        if (n2 < 0) {
            return null;
        }
        int n4 = n2 + n3;
        int n5 = string.indexOf(34, n4);
        return n5 < 0 ? null : string.substring(n4, n5);
    }

    private static boolean d(String string, long l2) {
        try {
            return Instant.ofEpochSecond(l2).isAfter(Instant.parse(string));
        }
        catch (DateTimeParseException dateTimeParseException) {
            try {
                return Instant.ofEpochSecond(l2).isAfter(Instant.parse(string + "T00:00:00Z"));
            }
            catch (Exception exception) {
                return false;
            }
        }
    }

    private static long e(String string, long l2) {
        try {
            return Long.parseLong(string);
        }
        catch (Exception exception) {
            return l2;
        }
    }

    static {
        cpa = nL.h("O48wdO8=", 2031112928);
        cpb = nL.h("piizZP50PvYNAvTI4hXHWFQ=", 659169250);
        cpc = nL.h("aP9bWbI=", 150912377);
        cpd = nL.h("R61O/hTocnw3hpE=", -567914919);
        cpe = nL.h("AG+z1twg81pJ", 91354354);
        cpf = nL.h("MW72takZB3FPfn0IIUiom4k9Bu7ngCxSJ41SxUY0qg==", 1378444524);
        cpg = nL.h("CHKPz3uxWQWmWUzRZKZpaTg=", -617838863);
        cph = nL.h("RSg2XATVvPzkH7fXm92eP4c=", 449111088);
        cpi = nL.h("dLY=", 416494919);
        cpj = nL.h("71Gfv8W7", -1464455214);
        cpk = nL.h("7Q2y", -1552652094);
        cpl = nL.h("F6f69jlcD7OLhw2C9yVVERI4hgCP", 482724526);
        cpm = nL.h("vrdIBzs5u4qTeN15dt1+HuqR3jBw", -1448975122);
        cpn = nL.h("tStR7B/TZKdBACNmUTuZ6uY=", 1951292253);
        cpo = nL.h("vAAivB9WK3/lXw3KFB4D", 845388265);
        cpp = nL.h("Cvi6BBXeEWGlGZyth/yWdL5irF1/", -1731171920);
        cpq = nL.h("TQ==", -1352402479);
        cpr = nL.h("miDwjP+1nhAL8JqGTzYzbg==", 964792620);
        cps = nL.h("QPL64FFNtrC4zP5dNKrinFlG3RQQq5/W", -1408669311);
        cpt = nL.h("9w0C1FfNwX98", -190815473);
        cpu = nL.h("88AxsKxlmMMosOiQAjCoGyMJHV31RBelzNw=", -1974835350);
        cpv = nL.h("wlXNRJgLsHfJlT4WQBXSdgR+oxky", -1059508783);
        cpw = nL.h("GlaJJXPLhfCKfEM03GoJt25LAnnr", -1206165763);
        cpx = nL.h("IhG8G/ItfQ6DUT86omA=", 994134967);
        cpy = nL.h("OhQ=", -603154636);
        cpz = nL.h("JRBo", -560012702);
        cpA = nL.h("h56PLFI7kkphnL8iCQ==", -1375908826);
        cpB = nL.h("sOug2vy9oQ==", 1550133834);
        cpC = nL.h("RfNoraQU/PTcilA3", 555477008);
        cpD = nL.h("KOrktQfg8681gP2cvA==", -491127494);
    }
}

