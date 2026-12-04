package com.sheldera.nexusnpc.api.event;

import org.bukkit.event.HandlerList;

public class NexusReloadEvent extends NexusEvent {
   private static final HandlerList aAw = new HandlerList();

   @Override
   public HandlerList getHandlers() {
      return aAw;
   }

   public static HandlerList getHandlerList() {
      return aAw;
   }
}
