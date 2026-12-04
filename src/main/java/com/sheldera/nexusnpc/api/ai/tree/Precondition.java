/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.Precondition$RunPrecondition;
import com.sheldera.nexusnpc.api.ai.tree.Precondition$WrappingPrecondition;
import java.util.function.Supplier;

public abstract class Precondition
implements Behavior {
    protected final Supplier<Boolean> asv;

    protected Precondition(Supplier<Boolean> supplier) {
        this.asv = supplier;
    }

    public static Precondition h(Supplier<Boolean> supplier) {
        return new Precondition$RunPrecondition(supplier);
    }

    public static Precondition b(Behavior behavior, Supplier<Boolean> supplier) {
        return new Precondition$WrappingPrecondition(behavior, supplier);
    }
}

