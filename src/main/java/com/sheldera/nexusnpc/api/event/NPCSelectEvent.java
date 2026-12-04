package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class NPCSelectEvent extends NPCEvent {
   private final CommandSender azV;
   private static final HandlerList azW = new HandlerList();

   public NPCSelectEvent(NPC var1, CommandSender var2) {
      super(var1);
      this.azV = var2;
   }

   @Override
   public HandlerList getHandlers() {
      return azW;
   }

   public CommandSender lD() {
      return this.azV;
   }

   public static HandlerList getHandlerList() {
      return azW;
   }
}
