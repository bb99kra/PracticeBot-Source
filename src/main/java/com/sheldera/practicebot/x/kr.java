package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NexusEvent;
import java.util.ListIterator;
import org.bukkit.event.HandlerList;

public class kr extends NexusEvent {
   private ListIterator<kv> bwo;
   private final kx provider;
   private static HandlerList apr = new HandlerList();

   public kr(kx var1, ListIterator<kv> var2) {
      this.bwo = var2;
      this.provider = var1;
   }

   @Override
   public HandlerList getHandlers() {
      return apr;
   }

   public ListIterator<kv> si() {
      return this.bwo;
   }

   public kx sj() {
      return this.provider;
   }

   public void a(ListIterator<kv> var1) {
      this.bwo = var1;
   }

   public static HandlerList getHandlerList() {
      return apr;
   }
}
