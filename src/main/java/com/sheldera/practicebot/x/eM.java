/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.eN;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;

final class eM {
    String OO = "";
    final LinkedHashMap<String, eN> OP = new LinkedHashMap();

    eM() {
    }

    String gj() {
        return this.OO;
    }

    List<eN> gk() {
        ArrayList<eN> arrayList = new ArrayList<eN>(this.OP.values());
        arrayList.sort(Comparator.comparingInt(eN::go).thenComparingInt(eN::gl));
        return Collections.unmodifiableList(arrayList);
    }
}

