package com.sheldera.practicebot.x;

class ec<T> {
   private static final int oi = 32;
   static final int oj = 0;
   static final int ok = 1;
   private ec<T>[] ol;
   private T[] eI;
   private int om = 0;
   private int on = 0;
   long[] eK = null;
   private byte oo = 0;
   private byte eM = 0;
   private byte eN = 0;
   private wH<et<T>> oq = null;

   private static final boolean p(int var0, int var1) {
      return var0 > 500 || var1 > 50;
   }

   static final int r1(int var0) {
      return var0;
   }

   static final int s0(int var0) {
      return var0;
   }

   protected ec(ec<T> var1, int var2) {
      if (var1.ol != null) {
         int var3 = var1.ol.length;
         this.ol = E.a(ec.class, var3);
         System.arraycopy(var1.ol, 0, this.ol, 0, var3);
      }

      if (var1.eI != null) {
         this.eI = (T[])((Object[])var1.eI.clone());
      }

      if (var1.eK != null) {
         this.eK = new long[var1.eK.length];
         System.arraycopy(var1.eK, 0, this.eK, 0, var1.eK.length);
      }

      this.om = var1.om;
      this.on = var1.on;
      this.eN = var1.eN;
      this.oo = var1.oo;
      this.eM = var1.eM;
      this.eN = var1.eN;
      if (var1.oq != null) {
         this.oq = ((wO)var1.oq).Sk();
      }

      if (var1.eK != null) {
         int var4 = var1.fa() ? this.s1(var2) : this.e(var1.fc(), var2);
         this.eK = eb.v(var4);
         System.arraycopy(var1.eK, 0, this.eK, 0, var1.eK.length);
      }
   }

   protected ec(int var1, int var2, int var3, es<T> var4) {
      this.eN = (byte)var1;
      this.eM = (byte)var2;
      var4.fH();
      if (var3 >= 0) {
         int var5 = this.e(var3, var4.bn());
         this.eK = eb.v(var5);
      }
   }

   static <T> ec<T> a(es<T> var0, int var1, int var2, int var3) {
      return new ec<>(var1, var2, var3, var0);
   }

   static <T> ec<T> a(ec<T> var0, int var1) {
      return new ec<>(var0, var1);
   }

   et<T> a(ec<T> var1) {
      return new et<>(var1, this.getClass() != ec.class);
   }

   et<T> i(long[] var1, T var2) {
      return new et<>(var1, (T)var2, this.getClass() != ec.class);
   }

   boolean eU() {
      return this.eN > 0;
   }

   int e(int var1, int var2) {
      int var3 = this.u1(var2);
      if (this.eW()) {
         var3 += (1 + var2 * this.eM) * (1 << var2);
      } else if (this.fa()) {
         var3 += 0;
      } else {
         var3 += var1 * (r1(var2) + var2 * this.eM);
      }

      return var3;
   }

   private int s1(int var1) {
      return this.u1(var1);
   }

   long t0(int var1) {
      return eb.g(this.eK, this.ff() + var1 * this.eN, this.eN) << this.eM + 1;
   }

   void ae(long[] var1) {
      if (this.eU()) {
         int var2 = this.eM + 1 + this.eN;
         long var3 = -1L << var2;

         for (int var5 = 0; var5 < var1.length; var5++) {
            var1[var5] &= var3;
            var1[var5] |= this.t0(var5);
         }
      }
   }

   void af(long[] var1) {
      if (this.eU()) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] |= this.t0(var2);
         }
      }
   }

   void ag(long[] var1) {
      int var2 = this.ff();
      int var3 = this.eM + 1;

      for (long var7 : var1) {
         eb.c(this.eK, var2, this.eN, var7 >>> var3);
         var2 += this.eN;
      }
   }

   long q(int var1, int var2) {
      int var3 = var1 * this.eN + var2;
      return eb.k(this.eK, this.ff() + var3);
   }

   et<T> t(long var1) {
      return this.v(var1);
   }

   ec<T> i(long var1, int var3) {
      if (this.oq != null) {
         et var6 = this.v(var1);
         return var6 == null ? null : var6.oy;
      } else if (this.ol == null) {
         return null;
      } else if (this.eX()) {
         return this.ol[(int)var1];
      } else {
         int var4 = this.v0(var3);
         int var5 = eb.a(this.eK, var4, this.fe(), var1, s0(var3), 0);
         return var5 < 0 ? null : this.ol[var5];
      }
   }

   ec<T> j(long var1, int var3) {
      if (this.fb()) {
         return this.v(var1).oy;
      } else {
         ec var4;
         if (this.eX()) {
            var4 = this.ol[(int)var1];
         } else {
            var4 = this.ol[var3];
         }

         return var4;
      }
   }

   void a(long var1, ec<T> var3, int var4) {
      int var5 = this.fe();
      int var6 = this.fc();
      if (!this.fb() && p(var5, var6)) {
         this.n(var5, var6, var4);
      }

      if (this.fb()) {
         this.a(var1, var3);
         this.u0(var5 + 1);
      } else {
         if (this.ol == null) {
            this.ol = E.a(ec.class, 2);
         }

         if (this.eX()) {
            this.ol[(int)var1] = var3;
            this.u0(var5 + 1);
         } else {
            int var7 = this.v0(var4);
            if (var4 <= 31 && (32 + s0(var4)) * (this.ol.length + 1L) >= 32L * (1L << var4)) {
               ec[] var13 = E.a(ec.class, 1 << var4);

               for (int var14 = 0; var14 < var5; var14++) {
                  int var16 = (int)eb.g(this.eK, var7 + var14 * s0(var4), s0(var4));
                  var13[var16] = this.ol[var14];
               }

               this.ol = var13;
               eb.d(this.eK, var7, var5 * s0(var4));
               this.j(true);
               this.ol[(int)var1] = var3;
               this.u0(var5 + 1);
               int var15 = this.e(var6, var4);
               this.eK = eb.i(this.eK, var15);
            } else {
               int var8 = eb.a(this.eK, var7, var5, var1, s0(var4), 0);
               this.u0(var5 + 1);
               int var9 = -(var8 + 1);
               int var10 = var5 + 1 - var9 - 1;
               if (this.ol.length < var5 + 1) {
                  int var11 = var5 + 1;
                  var11 = (var11 & 1) == 0 ? var11 : var11 + 1;
                  ec[] var12 = E.a(ec.class, var11);
                  System.arraycopy(this.ol, 0, var12, 0, var9);
                  System.arraycopy(this.ol, var9, var12, var9 + 1, var10);
                  this.ol = var12;
               } else {
                  System.arraycopy(this.ol, var9, this.ol, var9 + 1, var10);
               }

               this.ol[var9] = var3;
               this.eK = eb.g(this.eK, this.e(var6, var4));
               eb.c(this.eK, var7 + var9 * s0(var4), s0(var4));
               eb.c(this.eK, var7 + var9 * s0(var4), s0(var4), var1);
            }
         }
      }
   }

   public void c(int var1, long var2, long[] var4, T var5) {
      if (this.fa()) {
         this.g(var2, var4, (T)var5);
      } else {
         long[] var6 = this.eK;
         int var7 = var1;

         for (long var11 : var4) {
            eb.c(var6, var7, this.eM, var11);
            var7 += this.eM;
         }
      }
   }

   void b(long var1, ec<T> var3, int var4) {
      if (this.fb()) {
         this.a(var1, var3);
      } else {
         if (this.eX()) {
            this.ol[(int)var1] = var3;
         } else {
            int var5 = this.v0(var4);
            int var6 = eb.a(this.eK, var5, this.fe(), var1, s0(var4), 0);
            this.ol[var6] = var3;
         }
      }
   }

   void k(long var1, int var3) {
      int var4 = this.fe();
      if (this.fb()) {
         int var5 = this.fc();
         if (!p(var4, var5)) {
            this.a(var3, var1, true);
            return;
         }
      }

      if (this.fb()) {
         this.w(var1);
         this.u0(var4 - 1);
      } else {
         int var19 = this.fc();
         long var6 = 32L * (1L << var3);
         long var8 = (32 + s0(var3)) * (this.ol.length - 1L);
         if (this.eX() && var8 < var6) {
            int var20 = this.u1(var3);
            this.j(false);
            this.u0(--var4);
            int var21 = this.u1(var3);
            int var22 = this.e(var19, var3);
            long[] var25 = eb.v(var22);
            ec[] var26 = E.a(ec.class, var4);
            int var15 = this.v0(var3);
            eb.d(this.eK, 0, var25, 0, var15);
            int var16 = 0;

            for (int var17 = 0; var17 < 1L << var3; var17++) {
               if (var17 != var1 && this.ol[var17] != null) {
                  var26[var16] = this.ol[var17];
                  eb.c(var25, var15 + var16 * s0(var3), s0(var3), var17);
                  var16++;
               }
            }

            eb.d(this.eK, var20, var25, var21, var22 - var21);
            this.eK = var25;
            this.ol = var26;
         } else {
            if (this.eX()) {
               this.u0(var4 - 1);
               this.ol[(int)var1] = null;
            } else {
               int var10 = this.v0(var3);
               int var11 = eb.a(this.eK, var10, var4, var1, s0(var3), 0);
               this.u0(var4 - 1);
               int var12 = var4 - var11 - 1;
               if (this.ol.length > var4) {
                  int var13 = var4 - 1;
                  var13 = (var13 & 1) == 0 ? var13 : var13 + 1;
                  if (var13 > 0) {
                     ec[] var14 = E.a(ec.class, var13);
                     System.arraycopy(this.ol, 0, var14, 0, var11);
                     System.arraycopy(this.ol, var11 + 1, var14, var11, var12);
                     this.ol = var14;
                  } else {
                     this.ol = null;
                  }
               } else if (var11 + 1 < this.ol.length) {
                  System.arraycopy(this.ol, var11 + 1, this.ol, var11, var12);
               }

               int var24 = this.v0(var3) + s0(var3) * var11;
               eb.d(this.eK, var24, s0(var3));
               this.eK = eb.i(this.eK, this.e(var19, var3));
            }
         }
      }
   }

   boolean e(int var1, long var2, long[] var4) {
      if (this.fa()) {
         et var12 = this.v(var2);
         if (var12 == null) {
            return false;
         } else {
            long[] var13 = var12.ae();
            long var14 = ~(-1L << this.eM);

            for (int var15 = 0; var15 < var4.length; var15++) {
               if (((var13[var15] ^ var4[var15]) & var14) != 0L) {
                  return false;
               }
            }

            return true;
         }
      } else {
         long[] var5 = this.eK;
         int var6 = var1;
         long var7 = ~(-1L << this.eM);

         for (int var9 = 0; var9 < var4.length; var9++) {
            long var10 = eb.g(var5, var6 + var9 * this.eM, this.eM);
            if (var10 != (var4[var9] & var7)) {
               return false;
            }
         }

         return true;
      }
   }

   boolean u(long var1) {
      return this.oq.a(var1);
   }

   et<T> v(long var1) {
      return this.oq.b(var1);
   }

   et<T> g(long var1, long[] var3, T var4) {
      long[] var5 = new long[var3.length];
      System.arraycopy(var3, 0, var5, 0, var3.length);
      return this.oq.a(var1, this.i(var5, (T)var4));
   }

   et<T> h(long var1, long[] var3, T var4) {
      return this.oq.a(var1, this.i(var3, (T)var4));
   }

   et<T> a(long var1, ec<T> var3) {
      return this.oq.a(var1, this.a(var3));
   }

   et<T> w(long var1) {
      return this.oq.c(var1);
   }

   boolean ag(long[] var1, long[] var2) {
      long var3 = ~(-1L << this.eM);

      for (int var5 = 0; var5 < var1.length; var5++) {
         if (((var1[var5] ^ var2[var5]) & var3) != 0L) {
            return false;
         }
      }

      return true;
   }

   void i(long var1, long[] var3, T var4) {
      int var5 = var3.length;
      if (this.fa()) {
         this.b(var1, -1, var3, (T)var4);
      } else {
         int var6 = this.m(var1, var5);
         this.b(var1, var6, var3, (T)var4);
      }
   }

   void b(long var1, int var3, long[] var4, T var5) {
      int var6 = var4.length;
      int var7 = this.fe();
      int var8 = this.fc();
      if (!this.fa() && p(var7, var8)) {
         this.n(var7, var8, var6);
      }

      if (this.fa()) {
         this.g(var1, var4, (T)var5);
         this.t1(var8 + 1);
      } else {
         if (this.eI == null) {
            this.eI = (T[])E.am(1);
         }

         long var9 = (var6 * this.eM + 1) * (1L << var6);
         long var11 = (var6 * this.eM + r1(var6)) * (var8 + 1L);
         if (!this.eW() && var6 <= 31 && var11 >= var9) {
            int var13 = this.u1(var6);
            this.i(true);
            long[] var14 = eb.v(this.e(var8 + 1, var6));
            Object[] var15 = E.am(1 << var6);
            eb.d(this.eK, 0, var14, 0, var13);
            int var16 = var6 * this.eM;

            for (int var17 = 0; var17 < var8; var17++) {
               int var18 = var13 + var17 * (r1(var6) + var16);
               int var19 = (int)eb.g(this.eK, var18, r1(var6));
               eb.a(var14, var13 + 1 * var19, true);
               eb.d(this.eK, var18 + r1(var6), var14, var13 + (1 << var6) * 1 + var16 * var19, var16);
               var15[var19] = this.eI[var17];
            }

            this.eK = var14;
            this.eI = (T[])var15;
            var3 = this.m(var1, var6);
         }

         var3 = -(var3 + 1);
         this.t1(var8 + 1);
         if (this.eW()) {
            for (int var21 = 0; var21 < var4.length; var21++) {
               eb.c(this.eK, var3 + this.eM * var21, this.eM, var4[var21]);
            }

            int var22 = this.u1(var6);
            eb.a(this.eK, (int)(var22 + 1L * var1), true);
            this.eI[(int)var1] = (T)var5;
         } else {
            if (this.fa()) {
               throw new IllegalStateException();
            }

            this.eK = eb.g(this.eK, this.e(var8 + 1, var6));
            long[] var23 = this.eK;
            int var24 = var3;
            eb.c(var23, var3 - r1(var6), r1(var6) + var6 * this.eM);
            eb.c(var23, var3 - r1(var6), r1(var6), var1);

            for (int var25 = 0; var25 < var6; var25++) {
               eb.c(var23, var24 + this.eM * var25, this.eM, var4[var25]);
            }

            this.eI = (T[])E.c(this.eI, var8 + 1);
            E.a(this.eI, this.c(var24, var1, var6), var5);
         }
      }
   }

   long[] m(int var1, int var2, int var3) {
      long[] var4 = new long[var3];

      for (int var5 = 0; var5 < var4.length; var5++) {
         var4[var5] |= eb.g(this.eK, var1, var2);
         var1 += var2;
      }

      return var4;
   }

   void a(long[] var1, int var2, long[] var3, int var4) {
      for (int var5 = 0; var5 < var3.length; var5++) {
         eb.c(var1, var2 + var4 * var5, var4, var3[var5]);
      }
   }

   wH<et<T>> eV() {
      return wH.Sf();
   }

   void n(int var1, int var2, int var3) {
      if (this.oq == null && !this.fa() && !this.fb()) {
         this.oq = this.eV();
         if (this.eW()) {
            int var4 = this.u1(var3);
            int var5 = var4 + (1 << var3) * 1;
            int var6 = var3 * this.eM;

            for (int var7 = 0; var7 < 1L << var3; var7++) {
               if (eb.d(this.eK, var4 + 1 * var7)) {
                  int var8 = var5 + var7 * var6;
                  long[] var9 = this.m(var8, this.eM, var3);
                  var8 += var3 * this.eM;
                  this.h(var7, var9, this.eI[var7]);
               }
            }
         } else {
            int var10 = this.u1(var3);
            int var13 = var10;

            for (int var16 = 0; var16 < var2; var16++) {
               long var18 = eb.g(this.eK, var13, r1(var3));
               var13 += r1(var3);
               long[] var20 = this.m(var13, this.eM, var3);
               var13 += var3 * this.eM;
               this.h(var18, var20, this.eI[var16]);
            }
         }

         if (this.eX()) {
            for (int var11 = 0; var11 < 1L << var3; var11++) {
               if (this.ol[var11] != null) {
                  this.a(var11, this.ol[var11]);
               }
            }
         } else {
            int var12 = this.v0(var3);

            for (int var15 = 0; var15 < var1; var15++) {
               long var17 = eb.g(this.eK, var12, s0(var3));
               var12 += s0(var3);
               this.a(var17, this.ol[var15]);
            }
         }

         this.i(false);
         this.j(false);
         this.k(true);
         this.l(true);
         this.eK = eb.i(this.eK, this.s1(var3));
         this.ol = null;
         this.eI = null;
      } else {
         throw new IllegalStateException();
      }
   }

   T a(int var1, long var2, boolean var4) {
      if (this.oq != null && this.fa() && this.fb()) {
         this.k(false);
         this.l(false);
         int var5;
         int var6;
         if (var4) {
            var5 = this.fe() - 1;
            var6 = this.fc();
            this.u0(var5);
         } else {
            var5 = this.fe();
            var6 = this.fc() - 1;
            this.t1(var6);
         }

         long var7 = (var1 * this.eM + 1) * (1L << var1);
         long var9 = (var1 * this.eM + r1(var1)) * var6;
         boolean var11 = var1 <= 31 && var9 >= var7;
         this.i(var11);
         if (var1 <= 31 && (32 + s0(var1)) * var5 >= 32L * (1L << var1)) {
            ec[] var23 = E.a(ec.class, 1 << var1);
            wJ var25 = this.oq.Sg();

            while (var25.hasNext()) {
               wK var27 = var25.Si();
               if (((et)var27.value()).oy != null && var27.ao() != var2) {
                  var23[(int)var27.ao()] = ((et)var27.value()).oy;
               }
            }

            this.ol = var23;
            this.j(true);
         } else {
            this.j(false);
            int var12 = this.e(var6, var1);
            long[] var13 = eb.v(var12);
            ec[] var14 = E.a(ec.class, var5);
            int var15 = this.v0(var1);
            eb.d(this.eK, 0, var13, 0, var15);
            int var16 = 0;
            wJ var17 = this.oq.Sg();

            while (var17.hasNext()) {
               wK var18 = var17.Si();
               if (((et)var18.value()).oy != null) {
                  long var19 = var18.ao();
                  if (var19 != var2) {
                     var14[var16] = ((et)var18.value()).oy;
                     eb.c(var13, var15 + var16 * s0(var1), s0(var1), var19);
                     var16++;
                  }
               }
            }

            this.eK = var13;
            this.ol = var14;
         }

         Object var24 = null;
         int var26 = this.u1(var1);
         long[] var28 = eb.v(this.e(var6, var1));
         eb.d(this.eK, 0, var28, 0, var26);
         int var29 = var1 * this.eM;
         if (var11) {
            Object[] var30 = E.am(1 << var1);
            int var32 = var26 + (1 << var1) * 1;
            wJ var34 = this.oq.Sg();

            while (var34.hasNext()) {
               wK var36 = var34.Si();
               if (((et)var36.value()).ae() != null) {
                  if (var36.ao() == var2) {
                     var24 = ((et)var36.value()).ag();
                  } else {
                     int var20 = (int)var36.ao();
                     eb.a(var28, var26 + 1 * var20, true);
                     int var21 = var32 + var29 * var20;
                     this.a(var28, var21, ((et)var36.value()).ae(), this.eM);
                     var30[var20] = ((et)var36.value()).ag();
                  }
               }
            }

            this.eK = var28;
            this.eI = (T[])var30;
         } else {
            Object[] var31 = E.am(var6);
            int var33 = 0;
            wJ var35 = this.oq.Sg();
            int var37 = var26;

            while (var35.hasNext()) {
               wK var39 = var35.Si();
               long var40 = var39.ao();
               if (((et)var39.value()).ae() != null) {
                  if (var40 == var2) {
                     var24 = ((et)var39.value()).ag();
                  } else {
                     var31[var33] = ((et)var39.value()).ag();
                     eb.c(var28, var37, r1(var1), var40);
                     var37 += r1(var1);
                     this.a(var28, var37, ((et)var39.value()).ae(), this.eM);
                     var37 += var29;
                     var33++;
                  }
               }
            }

            this.eK = var28;
            this.eI = (T[])var31;
         }

         if (var6 == 0) {
            this.eI = null;
         }

         this.oq = null;
         return (T)var24;
      } else {
         throw new IllegalStateException();
      }
   }

   T f(int var1, long var2, long[] var4) {
      if (this.fa()) {
         long var11 = -1L << this.eM;
         et var12 = this.v(var2);
         long[] var13 = var12.ae();

         for (int var9 = 0; var9 < var4.length; var9++) {
            var4[var9] &= var11;
            var4[var9] |= var13[var9];
         }

         return (T)var12.ag();
      } else {
         long[] var5 = this.eK;
         int var6 = var1;
         int var7 = this.c(var1, var2, var4.length);
         long var8 = -1L << this.eM;

         for (int var10 = 0; var10 < var4.length; var10++) {
            var4[var10] &= var8;
            var4[var10] |= eb.g(var5, var6, this.eM);
            var6 += this.eM;
         }

         return this.eI[var7];
      }
   }

   et<T> a(int var1, long var2, long[] var4, long[] var5, long[] var6) {
      long[] var7 = this.eK;
      int var8 = var1;
      long var9 = -1L << this.eM;

      for (int var11 = 0; var11 < var4.length; var11++) {
         var4[var11] &= var9;
         var4[var11] |= eb.g(var7, var8, this.eM);
         if (var4[var11] < var5[var11] || var4[var11] > var6[var11]) {
            return null;
         }

         var8 += this.eM;
      }

      int var12 = this.c(var1, var2, var4.length);
      return this.i(var4, this.eI[var12]);
   }

   boolean a(int var1, long var2, t<T> var4, long[] var5, long[] var6) {
      long[] var7 = this.eK;
      int var8 = var1;
      long[] var9 = var4.ae();
      long var10 = -1L << this.eM;

      for (int var12 = 0; var12 < var9.length; var12++) {
         var9[var12] &= var10;
         var9[var12] |= eb.g(var7, var8, this.eM);
         if (var9[var12] < var5[var12] || var9[var12] > var6[var12]) {
            return false;
         }

         var8 += this.eM;
      }

      int var13 = this.c(var1, var2, var9.length);
      var4.c(this.eI[var13]);
      return true;
   }

   et<T> g(int var1, long var2, long[] var4) {
      long[] var5 = this.eK;
      int var6 = var1;
      long var7 = -1L << this.eM;

      for (int var9 = 0; var9 < var4.length; var9++) {
         var4[var9] &= var7;
         var4[var9] |= eb.g(var5, var6, this.eM);
         var6 += this.eM;
      }

      int var10 = this.c(var1, var2, var4.length);
      return this.i(var4, this.eI[var10]);
   }

   t<T> a(int var1, long var2, int var4, long[] var5, long[] var6, long[] var7, int[] var8, int[] var9) {
      long[] var10 = this.eK;
      int var11 = this.c(var1, var2, var4);
      Object var12 = this.eI[var11];
      if (var12 instanceof t) {
         long[] var20 = ((t)var12).ae();

         for (int var30 : var8) {
            if (var20[var30] < var6[var30]) {
               return null;
            }
         }

         for (int var31 : var9) {
            if (var20[var31] > var7[var31]) {
               return null;
            }
         }

         return (t<T>)var12;
      } else {
         long[] var13 = new long[var4];
         System.arraycopy(var5, 0, var13, 0, var4);
         aq.a(var2, this.eM, var13);
         long var14 = -1L << this.eM;

         for (int var19 : var8) {
            var13[var19] &= var14;
            var13[var19] |= eb.g(var10, var1 + var19 * this.eM, this.eM);
            if (var13[var19] < var6[var19]) {
               return null;
            }
         }

         for (int var33 : var9) {
            var13[var33] &= var14;
            var13[var33] |= eb.g(var10, var1 + var33 * this.eM, this.eM);
            if (var13[var33] > var7[var33]) {
               return null;
            }
         }

         int var25 = var1;

         for (int var29 = 0; var29 < var13.length; var29++) {
            var13[var29] &= var14;
            var13[var29] |= eb.g(var10, var25, this.eM);
            var25 += this.eM;
         }

         return this.i(var13, (T)var12);
      }
   }

   t<T> a(int var1, long var2, int var4, long[] var5, long[] var6, long[] var7) {
      int var8 = this.c(var1, var2, var4);
      Object var9 = this.eI[var8];
      if (var9 instanceof t) {
         return (t<T>)var9;
      } else {
         long[] var10 = new long[var4];
         System.arraycopy(var5, 0, var10, 0, var4);
         aq.a(var2, this.eM, var10);
         long[] var11 = this.eK;
         int var12 = var1;
         long var13 = -1L << this.eM;

         for (int var15 = 0; var15 < var10.length; var15++) {
            var10[var15] &= var13;
            var10[var15] |= eb.g(var11, var12, this.eM);
            var12 += this.eM;
         }

         return new t<>(var10, (T)var9);
      }
   }

   T b(int var1, long var2, int var4) {
      if (!this.fa()) {
         int var5 = this.c(var1, var2, var4);
         return this.eI[var5];
      } else {
         return this.v(var2).ag();
      }
   }

   T a(int var1, long var2, long[] var4, int var5, T var6) {
      if (!this.fa()) {
         int var9 = this.c(var1, var2, var5);
         Object var8 = this.eI[var9];
         this.eI[var9] = (T)var6;
         return (T)var8;
      } else {
         et var7 = this.h(var2, var4, (T)var6);
         return (T)(var7 == null ? null : var7.ag());
      }
   }

   T l(long var1, int var3) {
      if (this.eW()) {
         return this.b(-1, var1, -1);
      } else {
         int var4 = this.m(var1, var3);
         return this.b(var4, var1, var3);
      }
   }

   T i(long var1, long[] var3) {
      if (this.fa()) {
         return this.f(-1, var1, var3);
      } else {
         int var4 = var3.length;
         int var5 = this.m(var1, var4);
         return this.f(var5, var1, var3);
      }
   }

   T c(long var1, int var3, int var4) {
      int var5 = this.fc();
      int var6 = this.fe();
      if (this.fa() && !p(var6, var5)) {
         return this.a(var4, var1, false);
      } else if (this.fa()) {
         this.t1(var5 - 1);
         return this.w(var1).ag();
      } else {
         Object var7 = null;
         long var8 = (var4 * this.eM + 1) * (1L << var4);
         long var10 = (var4 * this.eM + r1(var4)) * (var5 - 1L);
         if (this.eW() && var10 < var8) {
            this.i(false);
            long[] var22 = eb.v(this.e(var5 - 1, var4));
            Object[] var13 = E.am(var5);
            int var14 = this.u1(var4);
            int var15 = var14 + (1 << var4) * 1;
            eb.d(this.eK, 0, var22, 0, var14);
            int var16 = var4 * this.eM;
            int var17 = 0;

            for (int var18 = 0; var18 < 1L << var4; var18++) {
               if (var18 == var1) {
                  var7 = this.eI[var18];
               } else if (eb.d(this.eK, var14 + 1 * var18)) {
                  int var19 = var14 + var17 * (r1(var4) + var16);
                  eb.c(var22, var19, r1(var4), var18);
                  eb.d(this.eK, var15 + var16 * var18, var22, var19 + r1(var4), var16);
                  var13[var17] = this.eI[var18];
                  var17++;
               }
            }

            this.eK = var22;
            this.eI = (T[])var13;
            this.t1(var5 - 1);
            if (var5 - 1 == 0) {
               this.eI = null;
            }

            return (T)var7;
         } else {
            this.t1(var5 - 1);
            if (this.eW()) {
               int var12 = this.u1(var4);
               eb.a(this.eK, (int)(var12 + 1L * var1), false);
               var7 = this.eI[(int)var1];
               this.eI[(int)var1] = null;
            } else {
               if (this.fa()) {
                  throw new IllegalStateException();
               }

               eb.d(this.eK, var3 - r1(var4), r1(var4) + var4 * this.eM);
               this.eK = eb.i(this.eK, this.e(var5 - 1, var4));
               int var21 = this.c(var3, var1, var4);
               var7 = this.eI[var21];
               E.f(this.eI, var21);
               this.eI = (T[])E.e(this.eI, var5 - 1);
            }

            if (var5 - 1 == 0) {
               this.eI = null;
            }

            return (T)var7;
         }
      }
   }

   boolean eW() {
      return (this.oo & 2) != 0;
   }

   void i(boolean var1) {
      this.oo = (byte)(var1 ? this.oo | 2 : this.oo & -3);
   }

   boolean eX() {
      return (this.oo & 1) != 0;
   }

   void j(boolean var1) {
      this.oo = (byte)(var1 ? this.oo | 1 : this.oo & -2);
   }

   boolean eY() {
      return (this.oo & 5) == 0;
   }

   boolean eZ() {
      return (this.oo & 6) == 0;
   }

   boolean fa() {
      return (this.oo & 4) != 0;
   }

   void k(boolean var1) {
      this.oo = (byte)(var1 ? this.oo | 4 : this.oo & -5);
   }

   boolean fb() {
      return this.fa();
   }

   void l(boolean var1) {
      this.k(var1);
   }

   int fc() {
      return this.on;
   }

   void t1(int var1) {
      this.on = var1;
   }

   int fe() {
      return this.om;
   }

   void u0(int var1) {
      this.om = var1;
   }

   int u1(int var1) {
      int var2 = 0;
      if (this.eY()) {
         var2 = this.fe() * s0(var1);
      }

      return this.v0(var1) + var2;
   }

   int v0(int var1) {
      return this.ff() + this.eN * var1;
   }

   int ff() {
      return 0;
   }

   private int c(int var1, long var2, int var4) {
      if (this.eW()) {
         return (int)var2;
      } else {
         int var5 = this.u1(var4);
         return (var1 - r1(var4) - var5) / (this.eM * var4 + r1(var4));
      }
   }

   int m(long var1, int var3) {
      int var4 = this.u1(var3);
      if (this.eW()) {
         int var11 = (int)var1;
         boolean var6 = eb.d(this.eK, var4 + 1 * var11);
         var4 += 1 * (1 << var3);
         return !var6 ? -(var11 * this.eM * var3 + var4) - 1 : var11 * this.eM * var3 + var4;
      } else if (!this.fa()) {
         int var5 = eb.a(this.eK, var4, this.fc(), var1, r1(var3), var3 * this.eM);
         if (var5 < 0) {
            var5 = -(var5 + 1);
            var5 *= r1(var3) + this.eM * var3;
            var5 += r1(var3);
            return -(var5 + var4) - 1;
         } else {
            return var5 * (r1(var3) + this.eM * var3) + var4 + r1(var3);
         }
      } else {
         return Integer.MAX_VALUE;
      }
   }

   boolean n(long var1, int var3) {
      if (!this.fa()) {
         return this.m(var1, var3) >= 0;
      } else {
         et var4 = this.v(var1);
         return var4 != null && var4.ae() != null;
      }
   }

   public void d(long[] var1, int var2, int var3, long var4) {
      aq.a(var4, var3, var1);
      this.af(var1);
      int var6 = var1.length;
      int var7 = this.ff();
      int var8 = var2 + 1 + this.bL();
      this.az(var8);
      this.eK = eb.g(this.eK, this.e(this.fc(), var6));
      eb.c(this.eK, var7, var6 * (var2 + 1));
      this.ag(var1);
   }

   int bL() {
      return this.eN;
   }

   void az(int var1) {
      this.eN = (byte)var1;
   }

   int bM() {
      return this.eM;
   }

   ec<T> v1(int var1) {
      return this.ol[var1];
   }

   wH<et<T>> fg() {
      return this.oq;
   }

   wJ<et<T>> fh() {
      return this.oq.Sg();
   }

   ec<T>[] fi() {
      return this.ol;
   }

   boolean fj() {
      throw new UnsupportedOperationException();
   }

   void m(boolean var1) {
   }
}
