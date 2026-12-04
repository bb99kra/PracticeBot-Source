package com.sheldera.practicebot.x;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class iV {
   private volatile boolean bpi;
   private final iY bpj;
   public volatile iW bpk;

   public iV(iY var1) {
      this.bpj = var1;
   }

   public boolean ab(Player var1) {
      return this.bpj.bpA.ab(var1);
   }

   public void px() {
      this.bpi = true;
   }

   public float getBodyYaw() {
      return this.bpk.bodyYaw;
   }

   public float qz() {
      return this.bpk.bpE;
   }

   public float qA() {
      return this.bpk.pitch;
   }

   public iY qB() {
      return this.bpj;
   }

   public boolean isActive() {
      return !this.bpi && this.bpj.isActive();
   }

   public void qC() {
      if (this.bpk != null) {
         this.bpk.qD();
      }
   }

   public void k(Entity var1) {
      if (this.bpk == null) {
         this.bpk = new iW(var1);
      }

      this.bpj.a(this.bpk);
      if (!this.bpj.isActive()) {
         this.bpk = null;
      }
   }
}
