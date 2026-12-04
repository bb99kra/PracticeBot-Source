package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import org.bukkit.event.HandlerList;

public class NPCRemoveTraitEvent extends NPCTraitEvent {
   private static final HandlerList azM = new HandlerList();

   public NPCRemoveTraitEvent(NPC var1, Trait var2) {
      super(var1, var2);
   }

   @Override
   public HandlerList getHandlers() {
      return azM;
   }

   public static HandlerList getHandlerList() {
      return azM;
   }
}
