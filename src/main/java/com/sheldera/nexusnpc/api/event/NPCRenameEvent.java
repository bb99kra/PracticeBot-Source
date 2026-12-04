package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCRenameEvent extends NPCEvent {
   private String azN;
   private final String azO;
   private static final HandlerList azP = new HandlerList();

   public NPCRenameEvent(NPC var1, String var2, String var3) {
      super(var1);
      this.azO = var2;
      this.i0(var3);
   }

   @Override
   public HandlerList getHandlers() {
      return azP;
   }

   public String lA() {
      return this.azN;
   }

   public String lB() {
      return this.azO;
   }

   public void i0(String var1) {
      this.azN = var1;
   }

   public static HandlerList getHandlerList() {
      return azP;
   }
}
