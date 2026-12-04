/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Collections;
import java.util.List;

final class eQ {
    final List<String> Pa;
    private final List<String> Pb;

    eQ(List<String> list, List<String> list2) {
        this.Pa = Collections.unmodifiableList(list);
        this.Pb = Collections.unmodifiableList(list2);
    }

    List<String> gq() {
        return this.Pa;
    }

    List<String> gr() {
        return this.Pb;
    }
}

