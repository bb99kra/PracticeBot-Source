package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class NPCDamageByEntityEvent extends NPCDamageEvent {
   private final Entity ayW;
   private static final HandlerList ayX = new HandlerList();

   public NPCDamageByEntityEvent(NPC var1, EntityDamageByEntityEvent var2) {
      super(var1, var2);
      this.ayW = var2.getDamager();
   }

   public Entity lg() {
      return this.ayW;
   }

   @Override
   public HandlerList getHandlers() {
      return ayX;
   }

   public static HandlerList getHandlerList() {
      return ayX;
   }
}
