package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityCombustEvent;

public class NPCCombustEvent extends NPCEvent implements Cancellable {
   private boolean aqm;
   private final EntityCombustEvent ayP;
   private static final HandlerList ayQ = new HandlerList();

   public NPCCombustEvent(EntityCombustEvent var1, NPC var2) {
      super(var2);
      this.ayP = var1;
   }

   public EntityCombustEvent ld() {
      return this.ayP;
   }

   @Override
   public HandlerList getHandlers() {
      return ayQ;
   }

   @Override
   public boolean isCancelled() {
      return this.aqm;
   }

   @Override
   public void setCancelled(boolean var1) {
      this.aqm = var1;
   }

   public static HandlerList getHandlerList() {
      return ayQ;
   }
}
