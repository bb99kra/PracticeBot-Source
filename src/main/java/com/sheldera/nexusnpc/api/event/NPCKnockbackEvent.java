package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.util.Vector;

public class NPCKnockbackEvent extends NPCEvent implements Cancellable {
   private boolean aqm;
   private final Entity azh;
   private final double azi;
   private final Vector azj;
   private static final HandlerList azk = new HandlerList();

   public NPCKnockbackEvent(NPC var1, double var2, Vector var4, Entity var5) {
      super(var1);
      this.azh = var5;
      this.azi = var2;
      this.azj = var4;
   }

   @Override
   public HandlerList getHandlers() {
      return azk;
   }

   public Vector lp() {
      return this.azj;
   }

   public Entity lq() {
      return this.azh;
   }

   public double getStrength() {
      return this.azi;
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
      return azk;
   }
}
