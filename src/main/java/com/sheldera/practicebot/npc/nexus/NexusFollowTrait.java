package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.practicebot.x.ub;
import org.bukkit.entity.Entity;

final class NexusFollowTrait implements ub {
   private final FollowTrait delegate;
   private final Navigator navigator;

   NexusFollowTrait(FollowTrait var1, Navigator var2) {
      this.delegate = var1;
      this.navigator = var2;
   }

   @Override
   public void follow(Entity var1) {
      if (var1 == null) {
         this.navigator.iI().c(null);
      }

      this.delegate.follow(var1);
   }

   @Override
   public Entity getFollowing() {
      return this.delegate.getFollowing();
   }
}
