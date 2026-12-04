package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCDespawnEvent extends NPCEvent implements Cancellable {
   private boolean aqm;
   private final DespawnReason aze;
   private static final HandlerList azf = new HandlerList();

   public NPCDespawnEvent(NPC var1, DespawnReason var2) {
      super(var1);
      this.aze = var2;
   }

   @Override
   public HandlerList getHandlers() {
      return azf;
   }

   public DespawnReason lo() {
      return this.aze;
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
      return azf;
   }
}
