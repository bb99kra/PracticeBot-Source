/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class uU
extends Record {
    private final String dAN;
    private final List<String> dAO;
    private final List<String> dAP;

    public uU(String string, List<String> list, List<String> list2) {
        list = List.copyOf(list);
        list2 = List.copyOf(list2);
        this.dAN = string;
        this.dAO = list;
        this.dAP = list2;
    }

    public boolean Ao() {
        return this.dAO.isEmpty();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{uU.class, "key;errors;warnings", "dAN", "dAO", "dAP"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{uU.class, "key;errors;warnings", "dAN", "dAO", "dAP"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{uU.class, "key;errors;warnings", "dAN", "dAO", "dAP"}, this, object);
    }

    public String key() {
        return this.dAN;
    }

    public List<String> gq() {
        return this.dAO;
    }

    public List<String> gr() {
        return this.dAP;
    }
}

