package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCSeenByPlayerEvent extends NPCEvent implements Cancellable {
   private boolean azS;
   private final Player azT;
   private static final HandlerList azU = new HandlerList();

   public NPCSeenByPlayerEvent(NPC var1, Player var2) {
      super(var1);
      this.azT = var2;
   }

   @Override
   public HandlerList getHandlers() {
      return azU;
   }

   public Player le() {
      return this.azT;
   }

   @Override
   public boolean isCancelled() {
      return this.azS;
   }

   @Override
   public void setCancelled(boolean var1) {
      this.azS = var1;
   }

   public static HandlerList getHandlerList() {
      return azU;
   }
}
