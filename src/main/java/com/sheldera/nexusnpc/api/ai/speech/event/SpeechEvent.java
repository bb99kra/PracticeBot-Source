package com.sheldera.nexusnpc.api.ai.speech.event;

import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.ai.speech.Talkable;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class SpeechEvent extends Event implements Cancellable {
   private boolean aqm = false;
   SpeechContext aqn;
   String message;
   Talkable aqp;
   private static final HandlerList aqq = new HandlerList();

   public SpeechEvent(Talkable var1, SpeechContext var2, String var3) {
      this.aqp = var1;
      this.aqn = var2;
      this.message = var3;
   }

   public SpeechContext jy() {
      return this.aqn;
   }

   @Override
   public HandlerList getHandlers() {
      return aqq;
   }

   public String getMessage() {
      return this.message;
   }

   @Override
   public boolean isCancelled() {
      return this.aqm;
   }

   @Override
   public void setCancelled(boolean var1) {
      this.aqm = var1;
   }

   public void br(String var1) {
      this.message = var1;
   }

   public static HandlerList getHandlerList() {
      return aqq;
   }
}
