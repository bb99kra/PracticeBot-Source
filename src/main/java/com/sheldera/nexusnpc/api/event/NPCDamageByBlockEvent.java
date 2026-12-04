package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.block.Block;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDamageByBlockEvent;

public class NPCDamageByBlockEvent extends NPCDamageEvent {
   private final Block ayU;
   private static final HandlerList ayV = new HandlerList();

   public NPCDamageByBlockEvent(NPC var1, EntityDamageByBlockEvent var2) {
      super(var1, var2);
      this.ayU = var2.getDamager();
   }

   public Block lf() {
      return this.ayU;
   }

   @Override
   public HandlerList getHandlers() {
      return ayV;
   }

   public static HandlerList getHandlerList() {
      return ayV;
   }
}
