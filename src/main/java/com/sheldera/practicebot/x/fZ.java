/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ga;
import com.sheldera.practicebot.x.nL;
import java.util.Arrays;
import java.util.stream.Collectors;

public class fZ {
    private StringBuilder builder = new StringBuilder();
    private boolean hasAtLeastOneField = false;
    private static final /* synthetic */ String aQe;
    private static final /* synthetic */ String aQf;
    private static final /* synthetic */ String aQg;
    private static final /* synthetic */ String aQh;
    private static final /* synthetic */ String aQi;
    private static final /* synthetic */ String aQj;
    private static final /* synthetic */ String aQk;
    private static final /* synthetic */ String aQl;
    private static final /* synthetic */ String aQm;
    private static final /* synthetic */ String aQn;
    private static final /* synthetic */ String aQo;
    private static final /* synthetic */ String aQp;
    private static final /* synthetic */ String aQq;
    private static final /* synthetic */ String aQr;
    private static final /* synthetic */ String aQs;
    private static final /* synthetic */ String aQt;
    private static final /* synthetic */ String aQu;

    public fZ() {
        this.builder.append(aQe);
    }

    public fZ g(String string, int n2) {
        this.appendFieldUnescaped(string, String.valueOf(n2));
        return this;
    }

    public fZ a(String string, int[] nArray) {
        if (nArray == null) {
            throw new IllegalArgumentException(aQf);
        }
        String string2 = Arrays.stream(nArray).mapToObj(String::valueOf).collect(Collectors.joining(aQg));
        this.appendFieldUnescaped(string, aQh + string2 + aQi);
        return this;
    }

    public fZ a(String string, ga ga2) {
        if (ga2 == null) {
            throw new IllegalArgumentException(aQj);
        }
        this.appendFieldUnescaped(string, ga2.toString());
        return this;
    }

    public fZ a(String string, ga[] gaArray) {
        if (gaArray == null) {
            throw new IllegalArgumentException(aQf);
        }
        String string2 = Arrays.stream(gaArray).map(ga::toString).collect(Collectors.joining(aQg));
        this.appendFieldUnescaped(string, aQh + string2 + aQi);
        return this;
    }

    public fZ s(String string, String string2) {
        if (string2 == null) {
            throw new IllegalArgumentException(aQk);
        }
        this.appendFieldUnescaped(string, aQl + fZ.escape(string2) + aQl);
        return this;
    }

    public fZ a(String string2, String[] stringArray) {
        if (stringArray == null) {
            throw new IllegalArgumentException(aQf);
        }
        String string3 = Arrays.stream(stringArray).map(string -> aQl + fZ.escape(string) + aQl).collect(Collectors.joining(aQg));
        this.appendFieldUnescaped(string2, aQh + string3 + aQi);
        return this;
    }

    private void appendFieldUnescaped(String string, String string2) {
        if (this.builder == null) {
            throw new IllegalStateException(aQm);
        }
        if (string == null) {
            throw new IllegalArgumentException(aQn);
        }
        if (this.hasAtLeastOneField) {
            this.builder.append(aQg);
        }
        this.builder.append(aQl).append(fZ.escape(string)).append(aQo).append(string2);
        this.hasAtLeastOneField = true;
    }

    public fZ aD(String string) {
        this.appendFieldUnescaped(string, aQp);
        return this;
    }

    public ga oV() {
        if (this.builder == null) {
            throw new IllegalStateException(aQm);
        }
        ga ga2 = new ga(this.builder.append(aQq).toString());
        this.builder = null;
        return ga2;
    }

    private static String escape(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 == '\"') {
                stringBuilder.append(aQr);
                continue;
            }
            if (c2 == '\\') {
                stringBuilder.append(aQs);
                continue;
            }
            if (c2 <= '\u000f') {
                stringBuilder.append(aQt).append(Integer.toHexString(c2));
                continue;
            }
            if (c2 <= '\u001f') {
                stringBuilder.append(aQu).append(Integer.toHexString(c2));
                continue;
            }
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    static {
        aQe = nL.h("+g==", -1673398484);
        aQf = nL.h("QsK0vHh+I6EcjAYsUrPtz79XEQB51CR1WEXD9g==", 1162845017);
        aQg = nL.h("kg==", -545525626);
        aQh = nL.h("nQ==", 698988535);
        aQi = nL.h("SQ==", 358733591);
        aQj = nL.h("Gn6IPWNxhn3B8TEot5Xt3ghHdMN6KpdNgz+lpw==", -1054804953);
        aQk = nL.h("IYdzai6w0DncbjV034zlJLMNVicSbol+kYdi", -1204617374);
        aQl = nL.h("Dw==", -296158971);
        aQm = nL.h("l0upmTrj7fHaC3yJdy8RIFDm2MvlriZM6jbj", 1084874952);
        aQn = nL.h("LqruxiNR04VYtDt7R44Crd31TZnxcoFC/Q==", 1049433698);
        aQo = nL.h("mIs=", -925032523);
        aQp = nL.h("5vasTA==", 1690090732);
        aQq = nL.h("aQ==", 1520804563);
        aQr = nL.h("zho=", -59901546);
        aQs = nL.h("Cp8=", -1904153086);
        aQt = nL.h("p8GKOvQ=", 1126270952);
        aQu = nL.h("I5Wzaw==", 299535953);
    }
}

