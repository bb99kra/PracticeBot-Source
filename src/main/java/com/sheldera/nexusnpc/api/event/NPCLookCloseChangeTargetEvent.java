package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class NPCLookCloseChangeTargetEvent extends NPCEvent {
   private Player azo;
   private final Player azp;
   private static final HandlerList azq = new HandlerList();

   public NPCLookCloseChangeTargetEvent(NPC var1, Player var2, Player var3) {
      super(var1);
      this.azp = var2;
      this.azo = var3;
   }

   @Override
   public HandlerList getHandlers() {
      return azq;
   }

   public Player lr() {
      return this.azo;
   }

   public Player ls() {
      return this.azp;
   }

   public void n(Player var1) {
      this.azo = var1;
   }

   public static HandlerList getHandlerList() {
      return azq;
   }
}
