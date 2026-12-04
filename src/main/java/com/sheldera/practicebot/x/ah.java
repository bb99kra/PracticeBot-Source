package com.sheldera.practicebot.x;

public class ah {
   public static final int bi = 0;
   public static final int bj = 1;
   public static final int bk = 2;
   public static final int bl = 3;
   private int bm;
   private int bn;
   private boolean[] bo;
   private int bp = 0;
   private i bq = i.aa;

   public ah(int var1) {
      this.bm = var1;
      this.bn = var1;
      this.bo = new boolean[this.bm];
   }

   public void e(int var1) {
      this.bo[var1] = true;
      this.bn++;
   }

   public int bq() {
      return this.bn;
   }

   public int bn() {
      return this.bm;
   }

   public int br() {
      return 64;
   }

   public int[] bs() {
      int[] var1 = new int[this.bn - this.bm];
      int var2 = 0;

      for (int var3 = 0; var3 < this.bo.length; var3++) {
         if (this.bo[var3]) {
            var1[var2] = var3;
            var2++;
         }
      }

      return var1;
   }

   public void f(int var1) {
      this.bp = var1;
   }

   public int bt() {
      return this.bp;
   }

   public void a(i var1) {
      this.bq = var1;
   }

   public i bu() {
      return this.bq;
   }
}
