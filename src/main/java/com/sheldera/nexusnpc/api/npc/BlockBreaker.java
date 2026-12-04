package com.sheldera.nexusnpc.api.npc;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;

public abstract class BlockBreaker implements Behavior {
   public static final BlockBreaker$BlockBreakerConfiguration EMPTY_CONFIG = new BlockBreaker$BlockBreakerConfiguration();
}
