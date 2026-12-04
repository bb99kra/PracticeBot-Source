package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import org.bukkit.event.HandlerList;

public class NavigationCancelEvent extends NavigationCompleteEvent {
   private final CancelReason aps;
   private static final HandlerList apt = new HandlerList();

   public NavigationCancelEvent(Navigator var1, CancelReason var2) {
      super(var1);
      this.aps = var2;
   }

   public CancelReason getCancelReason() {
      return this.aps;
   }

   @Override
   public HandlerList getHandlers() {
      return apt;
   }

   public static HandlerList getHandlerList() {
      return apt;
   }
}
