package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import org.bukkit.event.HandlerList;

public class NavigationReplaceEvent extends NavigationCancelEvent {
   private static final HandlerList apw = new HandlerList();

   public NavigationReplaceEvent(Navigator var1) {
      super(var1, CancelReason.REPLACE);
   }

   @Override
   public HandlerList getHandlers() {
      return apw;
   }

   public static HandlerList getHandlerList() {
      return apw;
   }
}
