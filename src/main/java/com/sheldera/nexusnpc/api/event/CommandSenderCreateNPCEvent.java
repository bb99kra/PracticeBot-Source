package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class CommandSenderCreateNPCEvent extends NPCCreateEvent implements Cancellable {
   private boolean aqm;
   private final CommandSender ayA;
   private String aeY;
   private static final HandlerList ayB = new HandlerList();

   public CommandSenderCreateNPCEvent(CommandSender var1, NPC var2) {
      super(var2);
      this.ayA = var1;
   }

   public String kV() {
      return this.aeY;
   }

   public CommandSender kW() {
      return this.ayA;
   }

   @Override
   public HandlerList getHandlers() {
      return ayB;
   }

   @Override
   public boolean isCancelled() {
      return this.aqm;
   }

   @Override
   public void setCancelled(boolean var1) {
      this.aqm = var1;
   }

   public void h1(String var1) {
      this.aeY = var1;
   }

   public static HandlerList getHandlerList() {
      return ayB;
   }
}
