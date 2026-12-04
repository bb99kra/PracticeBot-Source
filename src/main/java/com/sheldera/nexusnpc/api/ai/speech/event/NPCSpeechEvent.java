package com.sheldera.nexusnpc.api.ai.speech.event;

import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCSpeechEvent extends NPCEvent implements Cancellable {
   private boolean aqm = false;
   private final SpeechContext aqn;
   private static final HandlerList aqo = new HandlerList();

   public NPCSpeechEvent(NPC var1, SpeechContext var2) {
      super(var1);
      this.aqn = var2;
   }

   public SpeechContext jy() {
      return this.aqn;
   }

   @Override
   public HandlerList getHandlers() {
      return aqo;
   }

   @Override
   public boolean isCancelled() {
      return this.aqm;
   }

   @Override
   public void setCancelled(boolean var1) {
      this.aqm = var1;
   }

   public static HandlerList getHandlerList() {
      return aqo;
   }
}
