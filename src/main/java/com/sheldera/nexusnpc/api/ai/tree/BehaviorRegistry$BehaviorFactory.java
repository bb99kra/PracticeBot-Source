/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.util.DataKey;

@FunctionalInterface
public interface BehaviorRegistry$BehaviorFactory {
    public Behavior create(DataKey var1, BehaviorRegistry$BehaviorContext var2);
}

