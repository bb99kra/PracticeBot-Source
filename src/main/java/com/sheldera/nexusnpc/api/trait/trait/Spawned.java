package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;

@TraitName("spawned")
public class Spawned extends Trait {
   @Persist("")
   private boolean shouldSpawn = true;

   public Spawned() {
      super($e$0);
   }

   public void setSpawned(boolean var1) {
      this.shouldSpawn = var1;
   }

   public boolean shouldSpawn() {
      return this.shouldSpawn;
   }

   @Override
   public String toString() {
      return $e$1 + this.shouldSpawn + $e$2;
   }
}
