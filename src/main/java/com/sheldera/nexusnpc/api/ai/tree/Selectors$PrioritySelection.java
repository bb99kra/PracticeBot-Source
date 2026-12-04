/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public final class Selectors$PrioritySelection
implements Function<List<Behavior>, Behavior> {
    private final Comparator<Behavior> asL;

    Selectors$PrioritySelection(Comparator<Behavior> comparator) {
        this.asL = comparator;
    }

    public Behavior e(List<Behavior> list) {
        list.sort(this.asL);
        return list.get(list.size() - 1);
    }

    @Override
    public /* synthetic */ Object apply(Object object) {
        return this.e((List)object);
    }
}

