package com.sheldera.practicebot.x;

public final class ep<T> implements eo<T> {
   private static final int pG = Integer.MAX_VALUE;
   private es<T> pH;

   ep() {
   }

   public ep(es<T> var1) {
      this.pH = var1;
   }

   @Override
   public ec<T> a(ec<T> var1, int var2) {
      return ec.a(var1, var2);
   }

   @Override
   public ec<T> a(es<T> var1, int var2, int var3, int var4) {
      return ec.a(var1, var2, var3, var4);
   }

   @Override
   public T a(long[] var1, T var2) {
      if (this.pH.fG() == null) {
         this.pH.h(var1, (T)var2);
         return null;
      } else {
         return this.a(var1, (T)var2, this.pH.fG(), null, -1L);
      }
   }

   protected T a(long[] var1, T var2, ec<T> var3, ec<T> var4, long var5) {
      long var7 = aq.a(var1, var3.bM());
      if (var3.bM() > 0) {
         if (var3.fa()) {
            return this.a(var1, (T)var2, var3, var7);
         } else {
            ec var9 = var3.i(var7, var1.length);
            if (var9 == null) {
               return this.a(var1, (T)var2, var3, var7, var4, var5);
            } else {
               return var9.eU() && this.a(var9, var1) ? this.b(var1, (T)var2, var9, var3, var7) : this.a(var1, (T)var2, var9, var3, var7);
            }
         }
      } else {
         return this.b(var1, (T)var2, var3, var7);
      }
   }

   protected T a(long[] var1, T var2, ec<T> var3, long var4) {
      et var6 = var3.t(var4);
      if (var6 != null && var6.oy != null) {
         ec var7 = var6.oy;
         return var7.eU() && this.a(var7, var1) ? this.b(var1, (T)var2, var7, var3, var4) : this.a(var1, (T)var2, var7, var3, var4);
      } else {
         return this.a(this.pH, var1, (T)var2, var3, var6, var4);
      }
   }

   protected final T a(es<T> var1, long[] var2, T var3, ec<T> var4, et<T> var5, long var6) {
      if (var5 == null) {
         var4.b(var6, -1, var2, var3);
         var1.cw();
         return null;
      } else {
         Object var8 = var5.ag();
         if (var4.ag(var5.ae(), var2)) {
            var5.j(var5.ae(), var3);
            return (T)var8;
         } else {
            ec var9 = this.c(var2, (T)var3, var5.ae(), (T)var8, var4.bM());
            var4.t1(var4.fc() - 1);
            var4.u0(var4.fe() + 1);
            var5.f(var9);
            var1.cw();
            return null;
         }
      }
   }

   protected T b(long[] var1, T var2, ec<T> var3, ec<T> var4, long var5) {
      int var7 = var1.length;
      long[] var8 = new long[var7];
      var3.af(var8);
      int var9 = this.pH.b(var1, var8, var3);
      int var10 = var3.bL() + 1 + var3.bM() - var9;
      int var11 = var3.bL() - var10 - 1;
      long var12 = this.pH.b(var3, var10);
      int var14 = var9 - 1;
      ec var15 = this.a(this.pH, var10, var14, 1);
      if (var10 > 0) {
         var15.ag(var8);
      }

      int var16 = var3.bL();
      var3.az(var11);
      eb.d(var3.eK, var3.ff(), (var16 - var11) * var7);
      var3.ag(var8);
      var3.eK = eb.i(var3.eK, var3.e(var3.fc(), var7));
      var15.a(var12, var3, var7);
      long var17 = aq.a(var1, var14);
      var15.i(var17, var1, var2);
      this.pH.cw();
      var4.b(var5, var15, var7);
      return null;
   }

   protected boolean a(ec<T> var1, long[] var2) {
      int var3 = this.pH.bn();
      long[] var4 = new long[var3];
      var1.af(var4);
      int var5 = this.pH.b(var2, var4, var1);
      return var5 != 0;
   }

   protected T a(long[] var1, T var2, ec<T> var3, long var4, ec<T> var6, long var7) {
      int var9 = var1.length;
      int var10 = var3.m(var4, var9);
      if (var10 >= 0) {
         if (var3.e(var10, var4, var1)) {
            return (T)var3.a(var10, var4, var1, var9, var2);
         }

         long[] var12 = new long[var9];
         Object var13 = var3.f(var10, var4, var12);
         ec var11 = this.c(var1, (T)var2, var12, (T)var13, var3.bM());
         var3.c(var4, var10, var9);
         var3.a(var4, var11, var9);
      } else {
         var3.b(var4, var10, var1, var2);
      }

      this.pH.cw();
      return null;
   }

   protected T b(long[] var1, T var2, ec<T> var3, long var4) {
      int var6 = var1.length;
      int var7 = var3.m(var4, var6);
      if (var7 < 0) {
         var3.b(var4, var7, var1, var2);
         this.pH.cw();
         return null;
      } else if (var3.fa() && !var3.n(var4, var6)) {
         var3.b(var4, var7, var1, var2);
         this.pH.cw();
         return null;
      } else {
         return (T)var3.a(var7, var4, var1, var6, var2);
      }
   }

   private ec<T> c(long[] var1, T var2, long[] var3, T var4, int var5) {
      int var6 = aq.a(var1, var3, var5);
      int var7 = var5 - var6;
      int var8 = var6 - 1;
      ec var9 = this.a(this.pH, var7, var8, 2);
      var9.ag(var1);
      long var10 = aq.a(var1, var8);
      var9.i(var10, var1, var2);
      long var12 = aq.a(var3, var8);
      var9.i(var12, var3, var4);
      return var9;
   }

   @Override
   public T e(long... var1) {
      return this.pH.fG() == null ? null : this.a(var1, this.pH.fG(), null, -1L, null, null);
   }

   protected T a(long[] var1, ec<T> var2, ec<T> var3, long var4, long[] var6, int[] var7) {
      if (var2.bL() > 0 && !this.b(var2, var1)) {
         return null;
      } else if (var2.fa()) {
         Object var12 = this.b(var1, var2, var3, var4, var6, var7);
         if (var7 != null && var7[0] < var2.bM()) {
            this.a(var6, (T)var12, var2, var3, var4);
            var7[0] = Integer.MAX_VALUE;
         }

         return (T)var12;
      } else {
         long var8 = aq.a(var1, var2.bM());
         ec var10 = var2.i(var8, var1.length);
         if (var10 != null) {
            Object var11 = this.a(var1, var10, var2, var8, var6, var7);
            if (var7 != null && var7[0] < var2.bM()) {
               this.a(var6, (T)var11, var2, var3, var4);
               var7[0] = Integer.MAX_VALUE;
            }

            return (T)var11;
         } else {
            return this.a(var1, var2, var3, var4, var6, var7, var8);
         }
      }
   }

   protected boolean b(ec<T> var1, long[] var2) {
      long var3 = (1L << var1.bL()) - 1L;
      int var5 = var1.bM() + 1;
      var3 = var5 == 64 ? 0L : var3 << var5;

      for (int var6 = 0; var6 < var2.length; var6++) {
         if (((var2[var6] ^ var1.t0(var6)) & var3) != 0L) {
            return false;
         }
      }

      return true;
   }

   protected T b(long[] var1, ec<T> var2, ec<T> var3, long var4, long[] var6, int[] var7) {
      long var8 = aq.a(var1, var2.bM());
      et var10 = var2.t(var8);
      if (var10 == null) {
         return null;
      } else if (var10.oy != null) {
         Object var11 = this.a(var1, var10.oy, var2, var8, var6, var7);
         if (var7 != null && var7[0] < var2.bM()) {
            this.a(var6, (T)var11, var2, var3, var4);
            var7[0] = Integer.MAX_VALUE;
         }

         return (T)var11;
      } else {
         return this.a(this.pH, var1, var10, var2, var3, var4, var6, var7, var8);
      }
   }

   protected T a(es<T> var1, long[] var2, et<T> var3, ec<T> var4, ec<T> var5, long var6, long[] var8, int[] var9, long var10) {
      int var12 = var2.length;
      if (!var4.ag(var3.ae(), var2)) {
         return null;
      } else {
         if (var8 != null) {
            long var13 = 0L;

            for (int var15 = 0; var15 < var2.length; var15++) {
               var13 |= var2[var15] ^ var8[var15];
            }

            int var22 = 64 - Long.numberOfLeadingZeros(var13);
            if (var22 <= var4.bM()) {
               et var24 = var4.v(var10);
               Object var25 = var24.ag();
               var24.j((long[])var8.clone(), var25);
               return (T)var25;
            }

            var9[0] = var22;
         }

         var1.cx();
         int var21 = var4.fc();
         int var14 = var4.fe();
         if (var5 != null && var21 + var14 <= 2) {
            var1.fI();
            Object var23 = var3.ag();
            wJ var16 = var4.fh();
            wK var17 = var16.Si();
            if (var17.ao() == var10) {
               var17 = var16.Si();
            }

            var3 = (et)var17.value();
            if (var3.ae() != null) {
               long[] var26 = var3.ae();
               var4.af(var26);
               Object var19 = var3.ag();
               aq.a(var17.ao(), var4.bM(), var26);
               var5.k(var6, var12);
               var4.m(true);
               var5.i(var6, var26, var19);
               return (T)var23;
            } else {
               ec var18 = var3.oy;
               this.a(var4, var5, var6, var18, var17.ao(), var12);
               return (T)var23;
            }
         } else {
            var4.c(var10, -1, var12);
            return (T)var3.ag();
         }
      }
   }

   T a(long[] var1, ec<T> var2, ec<T> var3, long var4, long[] var6, int[] var7, long var8) {
      int var10 = var1.length;
      int var11 = var2.m(var8, var10);
      if (var11 < 0) {
         return null;
      } else if (!var2.e(var11, var8, var1)) {
         return null;
      } else {
         if (var6 != null) {
            long var12 = 0L;

            for (int var14 = 0; var14 < var1.length; var14++) {
               var12 |= var1[var14] ^ var6[var14];
            }

            int var23 = 64 - Long.numberOfLeadingZeros(var12);
            if (var23 <= var2.bM()) {
               Object var25 = var2.b(var11, var8, var10);
               var2.c(var11, var8, var6, var25);
               return (T)var25;
            }

            var7[0] = var23;
         }

         this.pH.cx();
         int var22 = var2.fc();
         int var13 = var2.fe();
         if (var3 != null && var22 + var13 <= 2) {
            this.pH.fI();
            Object var24 = var2.l(var8, var10);
            ed var15 = new ed(var2, var10, null);
            long var16 = var15.cK();
            if (var16 == var8) {
               var15.fk();
               var16 = var15.cK();
            }

            boolean var18 = var15.cG();
            int var19 = var15.fo();
            if (!var18) {
               long[] var26 = new long[var10];
               var2.af(var26);
               Object var21 = var2.i(var16, var26);
               aq.a(var16, var2.bM(), var26);
               var3.k(var4, var10);
               var3.i(var4, var26, var21);
               var2.m(true);
               return (T)var24;
            } else {
               ec var20 = this.a(var2, var16, var19);
               this.a(var2, var3, var4, var20, var16, var10);
               return (T)var24;
            }
         } else {
            return (T)var2.c(var8, var11, var10);
         }
      }
   }

   protected void a(ec<T> var1, ec<T> var2, long var3, ec<T> var5, long var6, int var8) {
      long[] var9 = new long[var8];
      var1.af(var9);
      var5.d(var9, var1.bL(), var1.bM(), var6);
      var2.b(var3, var5, var8);
      var1.m(true);
   }

   protected ec<T> a(ec<T> var1, long var2, int var4) {
      return var1.j(var2, var4);
   }

   @Override
   public T d(long[] var1, long[] var2) {
      if (this.pH.fG() == null) {
         return null;
      } else {
         int[] var3 = new int[]{Integer.MAX_VALUE};
         Object var4 = this.a(var1, this.pH.fG(), null, -1L, var2, var3);
         if (var3[0] != Integer.MAX_VALUE) {
            this.a(var2, (T)var4);
         }

         return (T)var4;
      }
   }

   protected ec<T> a(ec<T> var1, ec<T> var2, long var3) {
      if (var2 != null) {
         var1 = this.a(var1, this.pH.bn());
         var2.b(var3, var1, this.pH.bn());
      }

      return var1;
   }

   protected ec<T> b(ec<T> var1, long var2) {
      et var4 = var1.t(var2);
      if (var4 != null) {
         if (var4.oy != null) {
            var1.a(var2, this.a(var4.oy, this.pH.bn()));
         } else {
            var1.g(var2, var4.ae(), var4.ag());
         }
      }

      return var1;
   }

   public void a(es<T> var1) {
      this.pH = var1;
   }
}
