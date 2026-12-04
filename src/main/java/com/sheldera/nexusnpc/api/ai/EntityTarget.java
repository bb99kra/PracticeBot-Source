package com.sheldera.nexusnpc.api.ai;

import org.bukkit.entity.Entity;

public interface EntityTarget {
   Entity getTarget();

   boolean isAggressive();
}
