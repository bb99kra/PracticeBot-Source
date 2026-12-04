package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class NPCRightClickEvent extends NPCClickEvent {
   private boolean azQ;
   private static final HandlerList azR = new HandlerList();

   public NPCRightClickEvent(NPC var1, Player var2) {
      super(var1, var2);
   }

   @Override
   public HandlerList getHandlers() {
      return azR;
   }

   public boolean lC() {
      return this.azQ;
   }

   public void y(boolean var1) {
      this.azQ = true;
   }

   public static HandlerList getHandlerList() {
      return azR;
   }
}
