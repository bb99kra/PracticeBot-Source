/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qO;
import java.util.ArrayList;
import java.util.List;

final class qN {
    static final int cLb = 500;
    static final double cLc = 3.0;

    private qN() {
    }

    static Integer dI(String string) {
        if (string == null || string.isBlank()) {
            return null;
        }
        try {
            return Integer.valueOf(string);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    static boolean cF(int n2) {
        return n2 >= 1 && n2 <= 500;
    }

    static List<qO> cG(int n2) {
        if (!qN.cF(n2)) {
            throw new IllegalArgumentException("amount must be between 1 and 500");
        }
        if (n2 == 1) {
            return List.of(new qO(0.0, 0.0));
        }
        int n3 = (int)Math.ceil(Math.sqrt(n2));
        int n4 = (int)Math.ceil((double)n2 / (double)n3);
        double d2 = (double)(n3 - 1) * 0.5;
        double d3 = (double)(n4 - 1) * 0.5;
        ArrayList<qO> arrayList = new ArrayList<qO>(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            int n5 = i2 / n3;
            int n6 = i2 % n3;
            arrayList.add(new qO(((double)n6 - d2) * 3.0, ((double)n5 - d3) * 3.0));
        }
        return List.copyOf(arrayList);
    }
}

