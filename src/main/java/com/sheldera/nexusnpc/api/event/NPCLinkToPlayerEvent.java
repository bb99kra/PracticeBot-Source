package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class NPCLinkToPlayerEvent extends NPCEvent {
   private final Player azm;
   private static final HandlerList azn = new HandlerList();

   public NPCLinkToPlayerEvent(NPC var1, Player var2, boolean var3) {
      super(var1, var3);
      this.azm = var2;
   }

   @Override
   public HandlerList getHandlers() {
      return azn;
   }

   public Player le() {
      return this.azm;
   }

   public static HandlerList getHandlerList() {
      return azn;
   }
}
