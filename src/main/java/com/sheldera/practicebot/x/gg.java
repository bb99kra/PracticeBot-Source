package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.event.HandlerList;

public class gg extends NPCEvent {
   private final kS aRr;
   private static HandlerList apr = new HandlerList();

   public gg(NPC var1, kS var2) {
      super(var1);
      this.aRr = var2;
   }

   public gg(NPC var1, Location var2) {
      this(var1, new kS(var2));
   }

   @Override
   public HandlerList getHandlers() {
      return apr;
   }

   public kS oX() {
      return this.aRr;
   }

   public static HandlerList getHandlerList() {
      return apr;
   }
}
