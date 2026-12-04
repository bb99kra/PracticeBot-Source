package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCCommandDispatchEvent extends NPCEvent implements Cancellable {
   private boolean aqm;
   private final Player ayR;
   private static final HandlerList ayS = new HandlerList();

   public NPCCommandDispatchEvent(NPC var1, Player var2) {
      super(var1);
      this.ayR = var2;
   }

   @Override
   public HandlerList getHandlers() {
      return ayS;
   }

   public Player le() {
      return this.ayR;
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
      return ayS;
   }
}
