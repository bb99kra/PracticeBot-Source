package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class NPCTraitCommandAttachEvent extends NPCEvent {
   private final CommandSender aAc;
   private final Class<? extends Trait> aAd;
   private static final HandlerList aAe = new HandlerList();

   public NPCTraitCommandAttachEvent(NPC var1, Class<? extends Trait> var2, CommandSender var3) {
      super(var1);
      this.aAd = var2;
      this.aAc = var3;
   }

   public CommandSender lF() {
      return this.aAc;
   }

   @Override
   public HandlerList getHandlers() {
      return aAe;
   }

   public Class<? extends Trait> lG() {
      return this.aAd;
   }

   public static HandlerList getHandlerList() {
      return aAe;
   }
}
