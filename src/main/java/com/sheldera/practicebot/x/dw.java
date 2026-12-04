package com.sheldera.practicebot.x;

import java.util.List;

public class dw<T, R> {
   private final int mI;
   private final dO<T, R> mJ;
   private int fh;
   private long[] fj;
   private long[] fk;
   private final dz<T, R> mK;

   dw(int var1, dO<T, R> var2) {
      this.mI = var1;
      this.mJ = var2;
      this.mK = new dz(this, null);
   }

   List<R> a(dr var1, long[] var2, long[] var3, int var4) {
      this.mJ.clear();
      this.fj = var2;
      this.fk = var3;
      this.fh = var4;
      this.a(var1, null);
      return this.mJ;
   }

   private void a(dr var1, long[] var2) {
      dy var3 = this.mK.ex();
      var3.b(var1, var2);
      this.mK.ey();
   }
}
