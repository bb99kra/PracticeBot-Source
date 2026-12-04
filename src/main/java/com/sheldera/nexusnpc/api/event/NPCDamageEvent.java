package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;

public class NPCDamageEvent extends NPCEvent implements Cancellable {
   private final EntityDamageEvent aza;
   private static final HandlerList azb = new HandlerList();

   public NPCDamageEvent(NPC var1, EntityDamageEvent var2) {
      super(var1);
      this.aza = var2;
   }

   public DamageCause li() {
      return this.aza.getCause();
   }

   public double lj() {
      return this.aza.getDamage();
   }

   public EntityDamageEvent lk() {
      return this.aza;
   }

   @Override
   public HandlerList getHandlers() {
      return azb;
   }

   @Override
   public boolean isCancelled() {
      return this.aza.isCancelled();
   }

   @Override
   public void setCancelled(boolean var1) {
      this.aza.setCancelled(var1);
   }

   public void n(double var1) {
      this.aza.setDamage(var1);
   }

   public void I(int var1) {
      this.aza.setDamage(var1);
   }

   public static HandlerList getHandlerList() {
      return azb;
   }
}
