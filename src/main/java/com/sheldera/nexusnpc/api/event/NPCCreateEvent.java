package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCCreateEvent extends NPCEvent {
   private static final HandlerList ayT = new HandlerList();

   public NPCCreateEvent(NPC var1) {
      super(var1);
   }

   @Override
   public HandlerList getHandlers() {
      return ayT;
   }

   public static HandlerList getHandlerList() {
      return ayT;
   }
}
