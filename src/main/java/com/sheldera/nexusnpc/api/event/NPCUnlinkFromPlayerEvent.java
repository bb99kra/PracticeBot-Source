package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class NPCUnlinkFromPlayerEvent extends NPCEvent {
   private final Player aAj;
   private static final HandlerList aAk = new HandlerList();

   public NPCUnlinkFromPlayerEvent(NPC var1, Player var2) {
      super(var1);
      this.aAj = var2;
   }

   @Override
   public HandlerList getHandlers() {
      return aAk;
   }

   public Player le() {
      return this.aAj;
   }

   public static HandlerList getHandlerList() {
      return aAk;
   }
}
