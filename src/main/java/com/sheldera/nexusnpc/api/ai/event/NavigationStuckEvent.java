package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.StuckAction;
import org.bukkit.event.HandlerList;

public class NavigationStuckEvent extends NavigationEvent {
   private StuckAction apx;
   private static final HandlerList apy = new HandlerList();

   public NavigationStuckEvent(Navigator var1, StuckAction var2) {
      super(var1);
      this.apx = var2;
   }

   public StuckAction jo() {
      return this.apx;
   }

   @Override
   public HandlerList getHandlers() {
      return apy;
   }

   public void b(StuckAction var1) {
      this.apx = var1;
   }

   public static HandlerList getHandlerList() {
      return apy;
   }
}
