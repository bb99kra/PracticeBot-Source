package com.sheldera.practicebot.x;

import java.util.List;

public class cK<T, R> {
   private final dc<T, R> lf;
   private int fh;
   private long[] fj;
   private long[] fk;
   private final cN<T, R> lg;

   cK(dc<T, R> var1) {
      this.lf = var1;
      this.lg = new cN(this, null);
   }

   List<R> a(cF var1, long[] var2, long[] var3, int var4) {
      this.lf.clear();
      this.fj = var2;
      this.fk = var3;
      this.fh = var4;
      this.a(var1, null);
      return this.lf;
   }

   private void a(cF var1, long[] var2) {
      cM var3 = this.lg.dK();
      var3.b(var1, var2);
      this.lg.dL();
   }
}
