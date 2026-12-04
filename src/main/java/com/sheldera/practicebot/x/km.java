package com.sheldera.practicebot.x;

import java.util.AbstractList;

class km extends AbstractList<kv> {
   km(kl var1) {
      this.bvF = var1;
   }

   public void a(int var1, kv var2) {
      this.bvF.waypoints.add(var1, var2);
      this.rX();
   }

   public boolean g(kv var1) {
      boolean var2 = this.bvF.waypoints.add(var1);
      this.rX();
      return var2;
   }

   @Override
   public void clear() {
      this.bvF.waypoints.clear();
      this.rX();
   }

   public kv aK(int var1) {
      return this.bvF.waypoints.get(var1);
   }

   private void rX() {
      if (this.bvF.bvC != null) {
         this.bvF.bvC.rT();
      }
   }

   public kv aL(int var1) {
      kv var2 = this.bvF.waypoints.remove(var1);
      this.rX();
      return var2;
   }

   @Override
   public boolean remove(Object var1) {
      boolean var2 = this.bvF.waypoints.remove(var1);
      this.rX();
      return var2;
   }

   public kv b(int var1, kv var2) {
      kv var3 = this.bvF.waypoints.set(var1, var2);
      this.rX();
      return var3;
   }

   @Override
   public int size() {
      return this.bvF.waypoints.size();
   }
}
