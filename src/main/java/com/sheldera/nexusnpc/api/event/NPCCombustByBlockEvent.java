package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.block.Block;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityCombustByBlockEvent;

public class NPCCombustByBlockEvent extends NPCCombustEvent {
   private final EntityCombustByBlockEvent ayL;
   private static final HandlerList ayM = new HandlerList();

   public NPCCombustByBlockEvent(EntityCombustByBlockEvent var1, NPC var2) {
      super(var1, var2);
      this.ayL = var1;
   }

   public Block lb() {
      return this.ayL.getCombuster();
   }

   @Override
   public HandlerList getHandlers() {
      return ayM;
   }

   public static HandlerList getHandlerList() {
      return ayM;
   }
}
