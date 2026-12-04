package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class PlayerCreateNPCEvent extends CommandSenderCreateNPCEvent implements Cancellable {
   private static final HandlerList aAC = new HandlerList();

   public PlayerCreateNPCEvent(Player var1, NPC var2) {
      super(var1, var2);
   }

   public Player lN() {
      return (Player)super.kW();
   }

   @Override
   public HandlerList getHandlers() {
      return aAC;
   }

   public static HandlerList getHandlerList() {
      return aAC;
   }
}
