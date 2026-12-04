/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.expr;

import java.util.function.Supplier;

class JSR223Engine$LazyValue {
    private Object aBi;
    private boolean aBj = false;
    private final Supplier<?> aBk;

    JSR223Engine$LazyValue(Supplier<?> supplier) {
        this.aBk = supplier;
    }

    public Object ag() {
        if (!this.aBj) {
            this.aBi = this.aBk.get();
            this.aBj = true;
        }
        return this.aBi;
    }

    public String toString() {
        Object object = this.ag();
        return object == null ? "" : object.toString();
    }
}

