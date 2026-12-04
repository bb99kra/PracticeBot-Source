package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.util.DataKey;

@FunctionalInterface
public interface BehaviorRegistry$BehaviorFactory {
   Behavior create(DataKey var1, BehaviorRegistry$BehaviorContext var2);
}
