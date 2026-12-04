package com.sheldera.practicebot.x;

class p1 {
   final int dg;
   final long dh;
   final long di;
   final long dj;
   final long dk;
   long dl;

   public p1(int var1, long var2, long var4, long var6, long var8) {
      this.dg = var1;
      this.dh = var2;
      this.di = var4;
      this.dj = var6;
      this.dk = var8;
   }

   public void j(long var1) {
      this.dl += var1;
   }

   @Override
   public String toString() {
      return "threads=" + this.dg + "  id=" + this.di + "  dur=" + this.dh + "  diff=" + this.dl;
   }
}
