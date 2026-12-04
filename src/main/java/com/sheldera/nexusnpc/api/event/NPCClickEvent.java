package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public abstract class NPCClickEvent extends NPCEvent implements Cancellable {
   private boolean aqm = false;
   private final Player ayF;
   private static final HandlerList ayG = new HandlerList();

   protected NPCClickEvent(NPC var1, Player var2) {
      super(var1);
      this.ayF = var2;
   }

   public Player kY() {
      return this.ayF;
   }

   @Override
   public HandlerList getHandlers() {
      return ayG;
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
      return ayG;
   }
}
