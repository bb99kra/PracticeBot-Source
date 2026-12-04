package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCTeleportEvent extends NPCEvent implements Cancellable {
   private boolean aqm;
   private final Location aAa;
   private static final HandlerList aAb = new HandlerList();

   public NPCTeleportEvent(NPC var1, Location var2) {
      super(var1);
      this.aAa = var2;
   }

   public Location lt() {
      return this.azg.nr();
   }

   @Override
   public HandlerList getHandlers() {
      return aAb;
   }

   public Location lu() {
      return this.aAa;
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
      return aAb;
   }
}
