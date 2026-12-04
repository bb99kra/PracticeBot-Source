package com.sheldera.nexusnpc.api.event;

import org.bukkit.event.HandlerList;

public class NexusEnableEvent extends NexusEvent {
   private static final HandlerList aAr = new HandlerList();

   @Override
   public HandlerList getHandlers() {
      return aAr;
   }

   public static HandlerList getHandlerList() {
      return aAr;
   }
}
