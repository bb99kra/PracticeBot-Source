package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class NexusGetSelectedNPCEvent extends NexusEvent {
   private NPC aAs;
   private final CommandSender aAt;
   private static final HandlerList aAu = new HandlerList();

   public NexusGetSelectedNPCEvent(CommandSender var1) {
      this.aAt = var1;
   }

   @Override
   public HandlerList getHandlers() {
      return aAu;
   }

   public NPC lK() {
      return this.aAs;
   }

   public CommandSender lL() {
      return this.aAt;
   }

   public void af(NPC var1) {
      this.aAs = var1;
   }

   public static HandlerList getHandlerList() {
      return aAu;
   }
}
