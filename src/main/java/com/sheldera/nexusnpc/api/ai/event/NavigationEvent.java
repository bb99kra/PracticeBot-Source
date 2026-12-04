package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Event;

public abstract class NavigationEvent extends Event {
   private final Navigator apv;

   protected NavigationEvent(Navigator var1) {
      this.apv = var1;
   }

   public Navigator jn() {
      return this.apv;
   }

   public NPC getNPC() {
      return this.apv.getNPC();
   }
}
