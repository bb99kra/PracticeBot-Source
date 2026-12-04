package com.sheldera.practicebot.x;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class jg extends Event {
   private final jc bri;
   private final Player brj;
   private final ja brk;
   static final HandlerList brl = new HandlerList();

   public jg(Player var1, ja var2, jc var3) {
      this.brj = var1;
      this.brk = var2;
      this.bri = var3;
   }

   @Override
   public HandlerList getHandlers() {
      return brl;
   }

   public jc qY() {
      return this.bri;
   }

   public Player le() {
      return this.brj;
   }

   public ja qZ() {
      return this.brk;
   }

   public static HandlerList getHandlerList() {
      return brl;
   }
}
