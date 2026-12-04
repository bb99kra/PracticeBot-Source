package com.sheldera.practicebot.x;

import java.util.ListIterator;

class kp implements ListIterator<kv> {
   int apO;

   kp(ko var1) {
      this.bwl = var1;
      this.apO = this.bwl.bwg ? 0 : this.bwl.bwk.waypoints.size() - 1;
   }

   public void h(kv var1) {
      this.bwl.bwk.waypoints.add(var1);
   }

   @Override
   public boolean hasNext() {
      return this.bwl.bwg ? this.apO < this.bwl.bwk.waypoints.size() : this.apO > 0;
   }

   @Override
   public boolean hasPrevious() {
      return this.bwl.bwg ? this.apO > 0 : this.apO < this.bwl.bwk.waypoints.size();
   }

   public kv sg() {
      return this.bwl.bwg ? this.bwl.bwk.waypoints.get(this.apO++) : this.bwl.bwk.waypoints.get(this.apO--);
   }

   @Override
   public int nextIndex() {
      return this.bwl.bwg ? this.apO + 1 : this.apO - 1;
   }

   public kv sh() {
      return this.bwl.bwg ? this.bwl.bwk.waypoints.get(--this.apO) : this.bwl.bwk.waypoints.get(++this.apO);
   }

   @Override
   public int previousIndex() {
      return this.bwl.bwg ? this.apO - 1 : this.apO + 1;
   }

   @Override
   public void remove() {
      this.bwl.bwk.waypoints.remove(Math.max(0, this.bwl.bwg ? this.apO - 1 : this.apO + 1));
   }

   public void i(kv var1) {
      this.bwl.bwk.waypoints.set(this.apO, var1);
   }
}
