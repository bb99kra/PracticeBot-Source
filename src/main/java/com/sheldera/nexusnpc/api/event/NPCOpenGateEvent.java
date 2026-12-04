package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCOpenGateEvent extends NPCEvent implements Cancellable {
   private final Block azD;
   private boolean aqm;
   private static final HandlerList azE = new HandlerList();

   public NPCOpenGateEvent(NPC var1, Block var2) {
      super(var1);
      this.azD = var2;
   }

   public Block lw() {
      return this.azD;
   }

   @Override
   public HandlerList getHandlers() {
      return azE;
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
      return azE;
   }
}
