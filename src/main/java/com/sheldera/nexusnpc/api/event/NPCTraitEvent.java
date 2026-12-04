package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;

public abstract class NPCTraitEvent extends NPCEvent {
   private final Trait aAi;

   protected NPCTraitEvent(NPC var1, Trait var2) {
      super(var1);
      this.aAi = var2;
   }

   public Trait lH() {
      return this.aAi;
   }
}
