/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.uy;
import com.sheldera.practicebot.x.uz;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;

public final class ux {
    static final String dps = nL.h("hrdxjmQIJP+ujSHC2q3L0LhDC1IhtY3PxAdUvg==", -936950149);
    private static final String dpt = nL.h("wXfqIFQkn55j+nPBG5Q=", -1201396297);
    private static final String dpu = nL.h("su4O5Uj2fP0V61S1Up0iPg==", -515603504);
    private static final String dpv = nL.h("wNGOox76bqaWFYe8F//ZDtNyz8o+RlWPMIxZXmpwsI9+eUGUZQ5ETj2kLlqeL3F0l6p5L0XBItiv4N/0LVQiruJAAtApKNo9q5CE7hSGbTg5qOyT36aGhAI7uBUhiGvwPkZ9HtsFnS9wz3Yfg2IyrpNc0NmSXw3ktSAkrTEjJtUwr25Tn27lrU9sgDuubzQLUxSfjcqde1UiPdKkofS4OOj2lDSz02DsGDdKZvzTSI3hv/vSOqp6FJBjpOT3RUwzb8+39CUZFG0aFOO7YnlcaSc5uUqgZYQzQcua8UGUvFIP7SRcDPYXE7TVlDY+T6z4qBlgfy2i9/YXHKX4qnGLVnxS3zgzifdj4a/D7xGAEw3F2My1LrKvkAP42+Ndv3/YcCyWD1aQBJ08BPkBHEIIklFkJ7ftVOIlOd9Bx3pKmm/DQUkRb9kURtDmikLz5n2xV2LjShXdhli4vDBZRbCwNIGp9xOpRem+eX2NGtoPDOY4Jpo/ekYV4p7Zrc7+/UTvS/ksPxZDWwdOSozexC/iVPTQIP8Eak3MgxZqdyVyEd3OcOMeKqKebu0r4VamOe/CB5F/01fwA8Z1HoFsb9E5ZfABWHVp7QMUWW7WGNFrZ1vTpWVHmBtoTRE/4IAWc89HmvWA6vvtRrqN/nKvJK6GOo+rlRtAhwrPN0UQic9rpvNdj5l17EHfTwJc94Jglz71WRmSsWwrpCpkhsYFMBo1CldPdEapkUYiqueP6x6HCzIO6oqr", -2088103856);
    private static final Base64.Decoder dpw;
    private static final /* synthetic */ String dpx;
    private static final /* synthetic */ String dpy;
    private static final /* synthetic */ String dpz;
    private static final /* synthetic */ String dpA;
    private static final /* synthetic */ String dpB;
    private static final /* synthetic */ String dpC;
    private static final /* synthetic */ String dpD;
    private static final /* synthetic */ String dpE;
    private static final /* synthetic */ String dpF;
    private static final /* synthetic */ String dpG;
    private static final /* synthetic */ String dpH;
    private static final /* synthetic */ String dpI;
    private static final /* synthetic */ String dpJ;
    private static final /* synthetic */ String dpK;
    private static final /* synthetic */ String dpL;
    private static final /* synthetic */ String dpM;
    private static final /* synthetic */ String dpN;
    private static final /* synthetic */ String dpO;
    private static final /* synthetic */ String dpP;
    private static final /* synthetic */ String dpQ;
    private static final /* synthetic */ String dpR;
    private static final /* synthetic */ String dpS;
    private static final /* synthetic */ String dpT;
    private static final /* synthetic */ String dpU;

    private ux() {
    }

    public static uz j(File file) {
        return ux.b(file, dpx);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static uz b(File file, String string) {
        if (file == null) return uz.eM(dpy);
        if (!file.isFile()) {
            return uz.eM(dpy);
        }
        try (JarFile jarFile = new JarFile(file);){
            String string2;
            JarEntry jarEntry = jarFile.getJarEntry(dpz);
            if (jarEntry == null) {
                uz uz2 = uz.eM(dpA);
                return uz2;
            }
            try (Object object = jarFile.getInputStream(jarEntry);){
                string2 = new String(((InputStream)object).readAllBytes(), StandardCharsets.UTF_8);
            }
            object = ux.eL(string2);
            if (object == null) {
                uz uz3 = uz.eM(dpB);
                return uz3;
            }
            if (!ux.b(((uy)object).Op(), ((uy)object).signature(), string)) {
                uz uz4 = uz.eM(dpC);
                return uz4;
            }
            String string3 = Base64.getUrlEncoder().withoutPadding().encodeToString(ux.a(jarFile));
            if (!MessageDigest.isEqual(string3.getBytes(StandardCharsets.US_ASCII), ((uy)object).On().getBytes(StandardCharsets.US_ASCII))) {
                uz uz5 = uz.eM(dpD);
                return uz5;
            }
            String string4 = new String(dpw.decode(((uy)object).Oo()), StandardCharsets.UTF_8);
            if (!string4.matches(dpE)) {
                uz uz6 = uz.eM(dpF);
                return uz6;
            }
            uz uz7 = uz.ak(string3, string4);
            return uz7;
        }
        catch (Exception exception) {
            return uz.eM(dpG);
        }
    }

    static byte[] a(JarFile jarFile) {
        MessageDigest messageDigest = MessageDigest.getInstance(dpH);
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Enumeration<JarEntry> enumeration = jarFile.entries();
        while (enumeration.hasMoreElements()) {
            JarEntry jarEntry = enumeration.nextElement();
            if (jarEntry.isDirectory() || dpz.equals(jarEntry.getName())) continue;
            arrayList.add(jarEntry);
        }
        arrayList.sort(Comparator.comparing(ZipEntry::getName));
        for (JarEntry jarEntry : arrayList) {
            byte[] byArray = jarEntry.getName().getBytes(StandardCharsets.UTF_8);
            MessageDigest messageDigest2 = MessageDigest.getInstance(dpH);
            long l2 = 0L;
            try (InputStream inputStream = jarFile.getInputStream(jarEntry);){
                int n2;
                byte[] byArray2 = new byte[16384];
                while ((n2 = inputStream.read(byArray2)) != -1) {
                    messageDigest2.update(byArray2, 0, n2);
                    l2 += (long)n2;
                }
            }
            ux.a(messageDigest, byArray.length);
            messageDigest.update(byArray);
            ux.a(messageDigest, l2);
            messageDigest.update(messageDigest2.digest());
        }
        return messageDigest.digest();
    }

    private static uy eL(String string) {
        String[] stringArray = string.replace(dpI, "").split(dpJ);
        if (!(stringArray.length == 5 && dpK.equals(stringArray[0]) && stringArray[1].equals(dpL) && stringArray[2].startsWith(dpM) && stringArray[3].startsWith(dpN) && stringArray[4].startsWith(dpO))) {
            return null;
        }
        String string2 = stringArray[2].substring(dpM.length());
        String string3 = stringArray[3].substring(dpN.length());
        String string4 = stringArray[4].substring(dpO.length());
        if (!(string2.matches(dpP) && string3.matches(dpQ) && string4.matches(dpR))) {
            return null;
        }
        String string5 = "PB-INTEGRITY-1\n" + stringArray[1] + "\n" + stringArray[2] + "\n" + stringArray[3] + "\n";
        return new uy(string2, string3, string4, string5);
    }

    private static boolean b(String string, String string2, String string3) {
        try {
            byte[] byArray = Base64.getDecoder().decode(string3.replaceAll(dpS, ""));
            PublicKey publicKey = KeyFactory.getInstance(dpT).generatePublic(new X509EncodedKeySpec(byArray));
            Signature signature = Signature.getInstance(dpU);
            signature.initVerify(publicKey);
            signature.update(string.getBytes(StandardCharsets.UTF_8));
            return signature.verify(dpw.decode(string2));
        }
        catch (Exception exception) {
            return false;
        }
    }

    private static void a(MessageDigest messageDigest, int n2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4);
        try (DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);){
            dataOutputStream.writeInt(n2);
        }
        messageDigest.update(byteArrayOutputStream.toByteArray());
    }

    private static void a(MessageDigest messageDigest, long l2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
        try (DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);){
            dataOutputStream.writeLong(l2);
        }
        messageDigest.update(byteArrayOutputStream.toByteArray());
    }

    static {
        dpx = nL.h("wc1G+BgxaCIy4v44ujdjf5SjS+Ad6ryBLBkfevR9ski1Zn20vtr0dXFHwWJls3qpZZy15cF73vd2QlRbAtS4IKJgqSaVogJeIIU8tklz0R3KR01Zov7wGoegckm/B9Q8i1Mepu/gDnJcfddT7VnLKeEHr1PEmdYrXiQamqiN/pjkDUp8+Scm2+/kozY9bFPM7cD/JtNDK/8wXwJysoKGQA8k4ZtqGOzM8P350NLobvgxynv5GtdUYRjy7taS/uVbHvMUxOBBivHN2Z/t/j9H4Lv6YUKiEpbmYzGVX35ekGXZk+O2S/lFdtLG5GzV9icA3NYJEorIn9Y75phZBhOQIp4UdyVNPhEvI2h8WcxStKV2BvLBexGWsBnxqrFXEdbe3ge8HaZscRAQQcvh+4XFyWICMhkyTe3Q7mSzvHBS24LQz2g5Xh0Lxo0VjP+44fHYDh6FzdzQDiM7bUOY1s+hxsI8oy3ULIuWqDbJ/AI0kK4w/wi0bEz4TtmK6NfMd2PcKahIw1LdUYEs8+ovdRrkE0X5dRSM17HhlONe0JbCEY/8QINlDa8L7xQqyaSMPwSh7GXd6aFyl/mxvFK6+mJXX8ZoyWi3K/eYlRjt3WYaiq6n0fcehhuDNuSjuQZD0Qs+l5TPq13kIzv8jcGCrSDimPFNEp9Ed39iaeLrt5KQe4eRgrrdpVv02u1HdtLIwGvcieLx47MSGwxhd362ha74TPvH7r9T1tP8iVJB8PwOp+NNLnR6", 1166881137);
        dpy = nL.h("pPB0FSn/zkBxAO/7h+evttw39jNZHSec", -774289548);
        dpz = nL.h("zc12mHU4Zt91xgC34pwd1UD9l3UydufbZAyVZg==", 28011516);
        dpA = nL.h("uDisuFJyfkc7NDhJdAECf2PKyTGykxtr00I=", 95632651);
        dpB = nL.h("X/wQz9RSLK7v+YbvYNrTs7pmuixyeBFDFUo=", 644913236);
        dpC = nL.h("r9xOC2Qzjez3EtBCeZIyIS12yiQfbM71t6yt", 1702850723);
        dpD = nL.h("jzHBYUyoCz0TuKdE5aJHxd3odIk1QHqX", 916722502);
        dpE = nL.h("bvSUJuFo0JoroPPvJzSBvDaML2MT7/1jDzDG", -1604265508);
        dpF = nL.h("OEvaVF1pD3wKdHzlF/TcMIo2C9IjpieI2A==", -1016850782);
        dpG = nL.h("tbmV88GooSgcKxpp2mOnrZVCGKWlotggY6jhWws=", -1825544478);
        dpH = nL.h("neKNWJ5ZFQ==", 405116560);
        dpI = nL.h("iQ==", -1635506502);
        dpJ = nL.h("MQ==", -609959398);
        dpK = nL.h("wqxMDRPrAJWG3lp/u5s=", 444149736);
        dpL = nL.h("xbYnOeLMTL10K9ecEq5NE8zkWRg=", -169107802);
        dpM = nL.h("/CanXeggEg==", 825702406);
        dpN = nL.h("FSu4EDsUBXm/Ug==", 593307467);
        dpO = nL.h("QyXzCXOe4ZsOHw==", -1103173799);
        dpP = nL.h("Sp0gANlOcDdPNuvEI2Ee5N4Lqg==", 1456673288);
        dpQ = nL.h("pYNDTWgq6NQtOGTQ6EjHMDQUpvFEzQ==", -1802275897);
        dpR = nL.h("AbNW+fO9hc5lvun6faUbQBvwZVESS26Yrw==", -1578007182);
        dpS = nL.h("YPA=", 1304193556);
        dpT = nL.h("rJ9c", 252804686);
        dpU = nL.h("vt3TA7/bgL+KM4/13w==", 184105318);
        dpw = Base64.getUrlDecoder();
    }
}

