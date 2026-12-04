package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Objects;
import org.bukkit.event.HandlerList;

public class iJ extends NPCEvent {
   private final boolean boJ;
   private iI boH;
   public static final HandlerList boK = new HandlerList();

   public iJ(NPC var1, iI var2, boolean var3) {
      super(var1);
      this.boH = var2;
      this.boJ = var3;
   }

   @Override
   public HandlerList getHandlers() {
      return boK;
   }

   public iI qv() {
      return this.boH;
   }

   public boolean qw() {
      return this.boJ;
   }

   public void a(iI var1) {
      Objects.requireNonNull(var1);
      this.boH = var1;
   }

   public static HandlerList getHandlerList() {
      return boK;
   }
}
