package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class NPCTraitCommandDetachEvent extends NPCEvent {
   private final CommandSender aAf;
   private final Class<? extends Trait> aAg;
   private static final HandlerList aAh = new HandlerList();

   public NPCTraitCommandDetachEvent(NPC var1, Class<? extends Trait> var2, CommandSender var3) {
      super(var1);
      this.aAg = var2;
      this.aAf = var3;
   }

   public CommandSender lF() {
      return this.aAf;
   }

   @Override
   public HandlerList getHandlers() {
      return aAh;
   }

   public Class<? extends Trait> lG() {
      return this.aAg;
   }

   public static HandlerList getHandlerList() {
      return aAh;
   }
}
