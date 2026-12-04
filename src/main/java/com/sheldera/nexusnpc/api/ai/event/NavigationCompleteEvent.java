package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import org.bukkit.event.HandlerList;

public class NavigationCompleteEvent extends NavigationEvent {
   private static final HandlerList apu = new HandlerList();

   public NavigationCompleteEvent(Navigator var1) {
      super(var1);
   }

   @Override
   public HandlerList getHandlers() {
      return apu;
   }

   public static HandlerList getHandlerList() {
      return apu;
   }
}
