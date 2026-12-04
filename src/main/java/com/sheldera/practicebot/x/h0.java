package com.sheldera.practicebot.x;

public class h0 implements g1 {
   @Override
   public void b(long[] var1, long[] var2, long[] var3) {
      int var4 = var1.length;

      for (int var5 = 0; var5 < var4; var5++) {
         var3[var5] = var1[var5];
         var3[var5 + var4] = var2[var5];
      }
   }

   @Override
   public void c(long[] var1, long[] var2, long[] var3) {
      int var4 = var2.length;

      for (int var5 = 0; var5 < var4; var5++) {
         var2[var5] = var1[var5];
         var3[var5] = var1[var5 + var4];
      }
   }
}
