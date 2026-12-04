package com.sheldera.practicebot.x;

public class z implements y {
   private static final long av = 1L;
   private long[] aw;
   private k ax;
   private double ay;

   public void a(long[] var1, k var2, double var3) {
      this.aw = var1;
      this.ax = var2;
      this.ay = var3;
   }

   public void c(double var1) {
      this.ay = var1;
   }

   @Override
   public boolean j(long[] var1) {
      return this.ax.a(this.aw, var1) <= this.ay;
   }

   @Override
   public boolean a(int var1, long[] var2) {
      long var3 = -1L << var1;
      long var5 = ~var3;
      long[] var7 = new long[var2.length];

      for (int var8 = 0; var8 < var7.length; var8++) {
         long var9 = var2[var8] & var3;
         long var11 = var2[var8] | var5;
         var7[var8] = var9 > this.aw[var8] ? var9 : (var11 < this.aw[var8] ? var11 : this.aw[var8]);
      }

      return this.ax.a(this.aw, var7) <= this.ay;
   }

   public k bd() {
      return this.ax;
   }

   public long[] be() {
      return this.aw;
   }

   public double bf() {
      return this.ay;
   }
}
