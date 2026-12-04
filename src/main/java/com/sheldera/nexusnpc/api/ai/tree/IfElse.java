/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import java.util.function.Supplier;

public class IfElse
implements Behavior {
    private final Supplier<Boolean> asm;
    private Behavior asn;
    private final Behavior aso;
    private final Behavior asp;

    public IfElse(Supplier<Boolean> supplier, Behavior behavior, Behavior behavior2) {
        this.asm = supplier;
        this.aso = behavior;
        this.asp = behavior2;
    }

    @Override
    public void reset() {
        if (this.asn != null) {
            this.asn.reset();
            this.asn = null;
        }
    }

    @Override
    public BehaviorStatus run() {
        return this.asn.run();
    }

    @Override
    public boolean shouldExecute() {
        boolean bl2 = this.asm.get();
        this.asn = bl2 ? this.aso : this.asp;
        if (this.asn == null || !this.asn.shouldExecute()) {
            this.asn = null;
            return false;
        }
        return true;
    }

    public static IfElse a(Supplier<Boolean> supplier, Behavior behavior, Behavior behavior2) {
        return new IfElse(supplier, behavior, behavior2);
    }
}

