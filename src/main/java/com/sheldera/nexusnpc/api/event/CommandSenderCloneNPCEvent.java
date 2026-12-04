package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class CommandSenderCloneNPCEvent extends CommandSenderCreateNPCEvent {
   private final NPC ayy;
   private static final HandlerList ayz = new HandlerList();

   public CommandSenderCloneNPCEvent(CommandSender var1, NPC var2, NPC var3) {
      super(var1, var3);
      this.ayy = var2;
   }

   @Override
   public HandlerList getHandlers() {
      return ayz;
   }

   public NPC kU() {
      return this.ayy;
   }

   public static HandlerList getHandlerList() {
      return ayz;
   }
}
