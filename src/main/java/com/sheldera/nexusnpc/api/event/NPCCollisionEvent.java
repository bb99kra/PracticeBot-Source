package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.HandlerList;

public class NPCCollisionEvent extends NPCEvent {
   private final Entity ayJ;
   private static final HandlerList ayK = new HandlerList();

   public NPCCollisionEvent(NPC var1, Entity var2) {
      super(var1);
      this.ayJ = var2;
   }

   public Entity la() {
      return this.ayJ;
   }

   @Override
   public HandlerList getHandlers() {
      return ayK;
   }

   public static HandlerList getHandlerList() {
      return ayK;
   }
}
