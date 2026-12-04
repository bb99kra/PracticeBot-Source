package com.sheldera.practicebot.x;

import java.util.List;

public class U<T, R> {
   private final int ff;
   private final aH<T, R> fg;
   private int fh;
   private final long[] fi;
   private long[] fj;
   private long[] fk;
   private final X<T, R> fl;

   U(int var1, aH<T, R> var2) {
      this.ff = var1;
      this.fi = new long[var1];
      this.fg = var2;
      this.fl = new X(this, null);
   }

   List<R> a(S var1, long[] var2, long[] var3, int var4) {
      this.fg.clear();
      this.fj = var2;
      this.fk = var3;
      this.fh = var4;
      this.b(var1);
      return this.fg;
   }

   void b(S var1) {
      long var2 = 1L << var1.bM();
      long var4 = -1L << var1.bM();
      long var6 = 0L;
      long var8 = 0L;
      if (var2 >= 0L) {
         for (int var10 = 0; var10 < this.fi.length; var10++) {
            var6 <<= 1;
            var8 <<= 1;
            long var11 = (this.fi[var10] | var2) & var4;
            if (this.fj[var10] >= var11) {
               var6 |= 1L;
            }

            if (this.fk[var10] >= var11) {
               var8 |= 1L;
            }
         }
      } else {
         for (int var13 = 0; var13 < this.fi.length; var13++) {
            var6 <<= 1;
            var8 <<= 1;
            if (this.fj[var13] < 0L) {
               var8 |= 1L;
            }

            if (this.fk[var13] < 0L) {
               var6 |= 1L;
            }
         }
      }

      W var14 = this.fl.bW();
      var14.a(var1, var6, var8);
      this.fl.bX();
   }
}
