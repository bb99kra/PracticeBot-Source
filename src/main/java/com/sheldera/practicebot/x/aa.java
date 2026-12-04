package com.sheldera.practicebot.x;

public class aa implements y {
   private static final long az = 1L;
   private long[] ba;
   private long[] bb;

   public void b(long[] var1, long[] var2) {
      this.ba = var1;
      this.bb = var2;
   }

   @Override
   public boolean j(long[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2] < this.ba[var2] || var1[var2] > this.bb[var2]) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean a(int var1, long[] var2) {
      long var3 = var1 == 64 ? 0L : -1L << var1;

      for (int var5 = 0; var5 < var2.length; var5++) {
         long var6 = var2[var5] & var3;
         if (var6 > this.bb[var5] || var6 < (this.ba[var5] & var3)) {
            return false;
         }
      }

      return true;
   }
}
