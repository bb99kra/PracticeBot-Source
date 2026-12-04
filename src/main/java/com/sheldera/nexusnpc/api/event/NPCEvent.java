package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;

public abstract class NPCEvent extends NexusEvent {
   final NPC azg;

   public NPCEvent(NPC var1) {
      this.azg = var1;
   }

   protected NPCEvent(NPC var1, boolean var2) {
      super(var2);
      this.azg = var1;
   }

   public NPC getNPC() {
      return this.azg;
   }
}
