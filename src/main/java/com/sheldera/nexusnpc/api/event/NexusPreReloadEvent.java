package com.sheldera.nexusnpc.api.event;

import org.bukkit.event.HandlerList;

public class NexusPreReloadEvent extends NexusEvent {
   private static final HandlerList aAv = new HandlerList();

   @Override
   public HandlerList getHandlers() {
      return aAv;
   }

   public static HandlerList getHandlerList() {
      return aAv;
   }
}
