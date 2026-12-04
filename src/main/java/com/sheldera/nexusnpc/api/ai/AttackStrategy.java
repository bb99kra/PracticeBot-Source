package com.sheldera.nexusnpc.api.ai;

import org.bukkit.entity.LivingEntity;

public interface AttackStrategy {
   boolean handle(LivingEntity var1, LivingEntity var2);
}
