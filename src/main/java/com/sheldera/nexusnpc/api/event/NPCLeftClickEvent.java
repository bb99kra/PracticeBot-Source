package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class NPCLeftClickEvent extends NPCClickEvent {
   private static final HandlerList azl = new HandlerList();

   public NPCLeftClickEvent(NPC var1, Player var2) {
      super(var1, var2);
   }

   @Override
   public HandlerList getHandlers() {
      return azl;
   }

   public static HandlerList getHandlerList() {
      return azl;
   }
}
