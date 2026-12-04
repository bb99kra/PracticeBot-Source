package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class NPCDamageEntityEvent extends NPCDamageEvent {
   private final Entity ayY;
   private static final HandlerList ayZ = new HandlerList();

   public NPCDamageEntityEvent(NPC var1, EntityDamageByEntityEvent var2) {
      super(var1, var2);
      this.ayY = var2.getEntity();
   }

   public Entity lh() {
      return this.ayY;
   }

   @Override
   public HandlerList getHandlers() {
      return ayZ;
   }

   public static HandlerList getHandlerList() {
      return ayZ;
   }
}
