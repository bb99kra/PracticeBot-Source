package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import org.bukkit.event.HandlerList;

public class NavigationBeginEvent extends NavigationEvent {
   private static final HandlerList apr = new HandlerList();

   public NavigationBeginEvent(Navigator var1) {
      super(var1);
   }

   @Override
   public HandlerList getHandlers() {
      return apr;
   }

   public static HandlerList getHandlerList() {
      return apr;
   }
}
