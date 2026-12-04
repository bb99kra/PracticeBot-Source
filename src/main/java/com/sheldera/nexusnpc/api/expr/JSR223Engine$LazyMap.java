/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.expr;

import com.sheldera.nexusnpc.api.expr.JSR223Engine$LazyValue;
import java.util.HashMap;

class JSR223Engine$LazyMap
extends HashMap<String, Object> {
    private static final long serialVersionUID = -3871567433295428695L;

    JSR223Engine$LazyMap() {
    }

    @Override
    public Object get(Object object) {
        Object v2 = super.get(object);
        if (v2 instanceof JSR223Engine$LazyValue) {
            return ((JSR223Engine$LazyValue)v2).ag();
        }
        return v2;
    }
}

