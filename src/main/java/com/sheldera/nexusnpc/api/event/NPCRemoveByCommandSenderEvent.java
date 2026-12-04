package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class NPCRemoveByCommandSenderEvent extends NPCRemoveEvent {
   private final CommandSender azJ;
   private static final HandlerList azK = new HandlerList();

   public NPCRemoveByCommandSenderEvent(NPC var1, CommandSender var2) {
      super(var1);
      this.azJ = var2;
   }

   @Override
   public HandlerList getHandlers() {
      return azK;
   }

   public CommandSender lz() {
      return this.azJ;
   }

   public static HandlerList getHandlerList() {
      return azK;
   }
}
