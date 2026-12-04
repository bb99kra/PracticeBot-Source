package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCOpenDoorEvent extends NPCEvent implements Cancellable {
   private final Block azB;
   private boolean aqm;
   private static final HandlerList azC = new HandlerList();

   public NPCOpenDoorEvent(NPC var1, Block var2) {
      super(var1);
      this.azB = var2;
   }

   public Block lv() {
      return this.azB;
   }

   @Override
   public HandlerList getHandlers() {
      return azC;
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
      return azC;
   }
}
