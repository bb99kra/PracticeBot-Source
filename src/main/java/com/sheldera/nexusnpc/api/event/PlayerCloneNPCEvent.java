package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class PlayerCloneNPCEvent extends PlayerCreateNPCEvent implements Cancellable {
   private final NPC aAA;
   private static final HandlerList aAB = new HandlerList();

   public PlayerCloneNPCEvent(Player var1, NPC var2, NPC var3) {
      super(var1, var3);
      this.aAA = var2;
   }

   @Override
   public Player lN() {
      return super.lN();
   }

   @Override
   public HandlerList getHandlers() {
      return aAB;
   }

   public NPC kU() {
      return this.aAA;
   }

   public static HandlerList getHandlerList() {
      return aAB;
   }
}
