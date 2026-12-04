/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.Selector;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public class Selector$Builder {
    private final Collection<Behavior> asI;
    private Function<List<Behavior>, Behavior> asA = Selector.asC;

    Selector$Builder(Collection<Behavior> collection) {
        this.asI = collection;
    }

    public Selector jM() {
        return new Selector(this.asA, this.asI);
    }

    public Selector$Builder h(Function<List<Behavior>, Behavior> function) {
        this.asA = function;
        return this;
    }
}

