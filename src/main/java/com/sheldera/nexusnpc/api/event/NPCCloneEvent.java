package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCCloneEvent extends NPCEvent {
   private final NPC ayH;
   private static final HandlerList ayI = new HandlerList();

   public NPCCloneEvent(NPC var1, NPC var2) {
      super(var1);
      this.ayH = var2;
   }

   public NPC kZ() {
      return this.ayH;
   }

   @Override
   public HandlerList getHandlers() {
      return ayI;
   }

   public static HandlerList getHandlerList() {
      return ayI;
   }
}
