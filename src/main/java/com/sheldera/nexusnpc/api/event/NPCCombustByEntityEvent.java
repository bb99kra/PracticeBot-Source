package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityCombustByEntityEvent;

public class NPCCombustByEntityEvent extends NPCCombustEvent {
   private final EntityCombustByEntityEvent ayN;
   private static final HandlerList ayO = new HandlerList();

   public NPCCombustByEntityEvent(EntityCombustByEntityEvent var1, NPC var2) {
      super(var1, var2);
      this.ayN = var1;
   }

   public Entity lc() {
      return this.ayN.getCombuster();
   }

   @Override
   public HandlerList getHandlers() {
      return ayO;
   }

   public static HandlerList getHandlerList() {
      return ayO;
   }
}
