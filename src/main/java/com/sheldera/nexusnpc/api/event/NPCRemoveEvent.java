package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCRemoveEvent extends NPCEvent {
   private static final HandlerList azL = new HandlerList();

   public NPCRemoveEvent(NPC var1) {
      super(var1);
   }

   @Override
   public HandlerList getHandlers() {
      return azL;
   }

   public static HandlerList getHandlerList() {
      return azL;
   }
}
