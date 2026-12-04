package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.function.BiFunction;

public class dn {
   private static final int mq = 4;
   private dn mr;
   private long[] ms;
   private cG[] mt;
   private int iF;
   private boolean mu;
   private dn[] mv;
   private dn mw;
   private dn mx;
   private final dh<?> my;
   @Deprecated
   private static final int mz = -1000;

   dn(cF var1, dn var2, boolean var3, dn var4, dh<?> var5) {
      this.my = var5;
      this.a(var1, var2, var3, var4);
   }

   void a(cF var1, dn var2, boolean var3, dn var4) {
      this.mx = null;
      this.mw = null;
      this.mr = var2;
      if (var3) {
         this.iF = 0;
         int var5 = var1.dH() <= 8 ? 2 : 4;
         this.ms = this.my.dU().c1(var5);
         this.mt = this.my.dU().c0(var5);
         this.mv = null;
         cF.kS++;
      } else {
         this.iF = -1;
         this.ms = this.my.dU().c1(var1.dI());
         this.mt = null;
         this.mv = this.my.dU().d0(var1.dI() + 1);
         cF.kT++;
      }

      this.mu = var3;
      if (var3 && var4 != null) {
         this.mx = var4.mx;
         this.mw = var4;
         var4.mx = this;
         if (this.mx != null) {
            this.mx.mw = this;
         }
      } else {
         this.mx = null;
         this.mw = null;
      }
   }

   public void a(cG var1, cG var2) {
      if (!this.mu) {
         throw new IllegalStateException();
      } else if (this.iF > 0) {
         throw new IllegalStateException("nEntries=" + this.iF);
      } else {
         this.mt[0] = var1;
         this.ms[0] = var1.an();
         this.mt[1] = var2;
         this.ms[1] = var2.an();
         this.iF = 2;
      }
   }

   public static dn b(cF var0, dn var1, boolean var2, dn var3, dh<?> var4) {
      return var4.dU().a(var0, var1, var2, var3, var4);
   }

   public static dn a(cF var0, dn var1, dn var2, dn var3, dh<?> var4) {
      dn var5 = b(var0, var1, false, null, var4);
      var5.iF++;
      var5.mv[0] = var2;
      var5.iF++;
      var5.mv[1] = var3;
      var5.ms[0] = var3.ec();
      var2.g(var5);
      var3.g(var5);
      return var5;
   }

   private int dI() {
      return this.ms.length;
   }

   private int e1(int var1) {
      return var1 >> 1;
   }

   private int f0(int var1) {
      return var1 >> 1;
   }

   public dn o(long var1) {
      int var3 = this.q(var1);
      return this.mv[var3];
   }

   public cG a(long var1, long[] var3, cF var4, di var5) {
      int var6 = this.q(var1);
      dn var7 = this.mv[var6];
      cG var8;
      if (var7.el()) {
         var8 = var7.b(var1, var3, var4, var5);
         this.b(var6, var4);
      } else {
         var8 = var7.a(var1, var3, var4, var5);
         this.g1(var6);
      }

      return var8;
   }

   public Object a(long var1, cF var3) {
      int var4 = this.q(var1);
      dn var5 = this.k1(var4);
      if (var5.el()) {
         cG var6 = var5.a(var1, this, var4, var3);
         if (var6.af() == null && var6.ag() instanceof dn) {
            dn var7 = (dn)var6.ag();
            this.a(var7, var7.ec(), var4, var3);
            var6.c(null);
            return var6;
         } else {
            return var6;
         }
      } else {
         return var5;
      }
   }

   public cG p(long var1) {
      int var3 = this.r(var1);
      return var3 >= 0 ? this.mt[var3] : null;
   }

   public int q(long var1) {
      if (this.iF <= 8) {
         long[] var9 = this.ms;

         for (int var10 = 0; var10 < this.iF; var10++) {
            if (var1 <= var9[var10]) {
               return var1 == var9[var10] ? var10 + 1 : var10;
            }
         }

         return this.iF;
      } else {
         long[] var3 = this.ms;
         int var4 = 0;
         int var5 = this.iF - 1;

         while (var4 <= var5) {
            int var6 = var4 + var5 >>> 1;
            long var7 = var3[var6];
            if (var7 < var1) {
               var4 = var6 + 1;
            } else {
               if (var7 <= var1) {
                  return var6 + 1;
               }

               var5 = var6 - 1;
            }
         }

         return var4;
      }
   }

   int r(long var1) {
      if (this.iF <= 8) {
         return this.s(var1);
      } else {
         long[] var3 = this.ms;
         int var4 = 0;
         int var5 = this.iF - 1;

         while (var4 <= var5) {
            int var6 = var4 + var5 >>> 1;
            long var7 = var3[var6];
            if (var7 < var1) {
               var4 = var6 + 1;
            } else {
               if (var7 <= var1) {
                  return var6;
               }

               var5 = var6 - 1;
            }
         }

         return -(var4 + 1);
      }
   }

   private int s(long var1) {
      long[] var3 = this.ms;

      for (int var4 = 0; var4 < this.iF; var4++) {
         if (var1 <= var3[var4]) {
            return var1 == var3[var4] ? var4 : -(var4 + 1);
         }
      }

      return -(this.iF + 1);
   }

   private void a(int var1, long var2, cG var4, cF var5) {
      this.a(var1, var5);
      this.ms[var1] = var2;
      this.mt[var1] = var4;
      this.iF++;
      var5.bI();
   }

   private void a(int var1, cF var2) {
      this.b(var2);
      if (var1 < this.iF) {
         System.arraycopy(this.ms, var1, this.ms, var1 + 1, this.iF - var1);
         System.arraycopy(this.mt, var1, this.mt, var1 + 1, this.iF - var1);
      }
   }

   private void b(cF var1) {
      if (this.iF + 1 > this.ms.length) {
         int var2 = this.ms.length * 2 > var1.dH() ? var1.dH() : this.ms.length * 2;
         this.ms = this.my.dU().f(this.ms, var2);
         this.mt = this.my.dU().a(this.mt, var2);
      }
   }

   private void f1(int var1) {
      if (var1 > this.ms.length) {
         this.ms = this.my.dU().f(this.ms, var1);
         this.mt = this.my.dU().a(this.mt, var1);
      }
   }

   public final cG a(long var1, dn var3, int var4, cF var5) {
      if (!this.mu) {
         throw new IllegalStateException("Tree inconsistency.");
      } else {
         int var6 = this.r(var1);
         return var6 >= 0 ? this.mt[var6] : this.a(var1, var6, var3, var4, var5);
      }
   }

   private cG a(long var1, int var3, dn var4, int var5, cF var6) {
      cG var7 = this.my.dU().eb();
      var7.b(var1, null, null);
      if (this.iF < var6.dH()) {
         var3 = -(var3 + 1);
         this.b(var6);
         if (var3 < this.iF) {
            System.arraycopy(this.ms, var3, this.ms, var3 + 1, this.iF - var3);
            System.arraycopy(this.mt, var3, this.mt, var3 + 1, this.iF - var3);
         }

         this.ms[var3] = var1;
         this.mt[var3] = var7;
         this.iF++;
         var6.bI();
         return var7;
      } else {
         boolean var9 = false;
         boolean var10 = false;
         dn var8;
         if (var4 == null) {
            var8 = var6.a(null, true, this, this.my);
            var9 = true;
         } else {
            dn var11 = var4.k0(var5);
            if (var11 != null && var11.iF < var6.dH() - 1) {
               var8 = var11;
               var10 = false;
            } else {
               dn var12 = var4.j1(var5);
               if (var12 != null && var12.iF < var6.dH() - 1) {
                  var8 = var12;
                  var10 = true;
               } else {
                  var8 = var6.a(var4, true, this, this.my);
                  var9 = true;
               }
            }
         }

         this.f1(var6.dH());
         var8.f1(var6.dH());
         int var16 = this.iF + var8.iF >> 1;
         int var17 = this.iF - var16;
         if (var9) {
            System.arraycopy(this.ms, var16, var8.ms, 0, var17);
            System.arraycopy(this.mt, var16, var8.mt, 0, var17);
         } else if (var10) {
            System.arraycopy(this.ms, 0, var8.ms, var8.iF, var17);
            System.arraycopy(this.mt, 0, var8.mt, var8.iF, var17);
            System.arraycopy(this.ms, var17, this.ms, 0, this.iF - var17);
            System.arraycopy(this.mt, var17, this.mt, 0, this.iF - var17);
         } else {
            System.arraycopy(var8.ms, 0, var8.ms, var17, var8.iF);
            System.arraycopy(var8.mt, 0, var8.mt, var17, var8.iF);
            System.arraycopy(this.ms, var16, var8.ms, 0, var17);
            System.arraycopy(this.mt, var16, var8.mt, 0, var17);
         }

         var3 = -(var3 + 1);
         int var13 = var8.iF;
         this.iF = (short)var16;
         var8.iF = (short)(var17 + var8.iF);
         if (!var9 && var10) {
            if (this.ms[0] > var1) {
               var8.a(var3 + var13, var1, var7, var6);
            } else {
               this.a(var3 - var17, var1, var7, var6);
            }
         } else if (var8.ms[0] > var1) {
            this.a(var3, var1, var7, var6);
         } else {
            var8.a(var3 - var16, var1, var7, var6);
         }

         if (var9) {
            var7.c(var8);
            return var7;
         } else {
            if (var10) {
               var4.h(this.ec(), var5 - 1);
            } else {
               var4.h(var8.ec(), var5 - 1 + 1);
            }

            return var7;
         }
      }
   }

   private void h(long var1, int var3) {
      if (var3 >= 0 && this.ms[var3] != var1) {
         this.ms[var3] = var1;
      }
   }

   private void a(dn var1, long var2, int var4, cF var5) {
      if (this.mu) {
         throw new IllegalStateException("Tree inconsistency");
      } else {
         if (this.iF < this.dI()) {
            if (var4 == -1000) {
               var4 = this.q(var2);
            }

            if (var4 > 0) {
               System.arraycopy(this.ms, var4, this.ms, var4 + 1, this.iF - var4);
               System.arraycopy(this.mv, var4 + 1, this.mv, var4 + 2, this.iF - var4);
               this.ms[var4] = var2;
               this.mv[var4 + 1] = var1;
               var1.g(this);
               this.iF++;
            } else {
               byte var6;
               if (this.iF < 0) {
                  var6 = 0;
               } else {
                  System.arraycopy(this.ms, 0, this.ms, 1, this.iF);
                  long var7 = this.mv[0].ec();
                  if (var2 > var7) {
                     var6 = 1;
                     this.ms[0] = var2;
                  } else {
                     var6 = 0;
                     this.ms[0] = var7;
                  }

                  System.arraycopy(this.mv, var6, this.mv, var6 + 1, this.iF - var6 + 1);
               }

               this.mv[var6] = var1;
               var1.g(this);
               this.iF++;
            }
         } else {
            dn var11 = var5.a(this.mr, false, null, this.my);
            int var12 = this.f0(this.ms.length);
            System.arraycopy(this.ms, var12 + 1, var11.ms, 0, this.iF - var12 - 1);
            System.arraycopy(this.mv, var12 + 1, var11.mv, 0, this.iF - var12);
            var11.iF = (short)(this.iF - var12 - 1);
            var11.ej();
            if (this.mr == null) {
               dn var8 = var5.a(null, false, null, this.my);
               var8.mv[0] = this;
               var8.iF = 0;
               this.g(var8);
               var5.b(var8);
            }

            this.mr.a(var11, this.ms[var12], -1000, var5);
            this.iF = (short)var12;
            long var9 = var11.ec();
            dn var13;
            if (var2 < var9) {
               var13 = this;
            } else {
               var13 = var11;
            }

            var13.a(var1, var2, -1000, var5);
         }
      }
   }

   private long ec() {
      return this.mu ? this.ms[0] : this.k1(0).ec();
   }

   public void e(String var1) {
      if (this.mu) {
         System.out.println(var1 + "Leaf page: nK=" + this.iF + " keys=" + Arrays.toString(this.ms));
         System.out.println(var1 + "                         " + Arrays.toString((Object[])this.mt));
      } else {
         System.out.println(var1 + "Inner page: nK=" + this.iF + " keys=" + Arrays.toString(this.ms));
         System.out.print(var1 + "[");

         for (int var2 = 0; var2 <= this.iF; var2++) {
            if (this.mv[var2] != null) {
               System.out.print(var1 + "i=" + var2 + ": ");
               this.mv[var2].e(var1 + "  ");
            }
         }

         System.out.println(']');
      }
   }

   public void a(K var1, String var2) {
      if (this.mu) {
         var1.c(var2 + "Leaf page: nK=" + this.iF + " keys=" + Arrays.toString(this.ms));
         var1.c(var2 + "                         " + Arrays.toString((Object[])this.mt));
      } else {
         var1.c(var2 + "Inner page: nK=" + this.iF + " keys=" + Arrays.toString(this.ms));
         var1.b(var2 + "[");

         for (int var3 = 0; var3 <= this.iF; var3++) {
            if (this.mv[var3] != null) {
               var1.b(var2 + "i=" + var3 + ": ");
               this.mv[var3].a(var1, var2 + "  ");
            }
         }

         var1.c("]");
      }
   }

   public void ed() {
      System.out.println("PrintLocal() for " + this);
      if (this.mu) {
         System.out.println("Leaf page: nK=" + this.iF + " oids=" + Arrays.toString(this.ms));
         System.out.println("                         " + Arrays.toString((Object[])this.mt));
      } else {
         System.out.println("Inner page: nK=" + this.iF + " oids=" + Arrays.toString(this.ms));
         System.out.println("                      " + Arrays.toString((Object[])this.mv));
      }
   }

   public int ee() {
      return this.iF;
   }

   public cG b(long var1, long[] var3, cF var4, di var5) {
      int var6 = this.r(var1);
      if (var6 < 0) {
         return null;
      } else {
         cG var7 = this.mt[var6];
         cI var8 = var4.a(var7, var3, var5);
         switch (var8) {
            case la:
               System.arraycopy(this.ms, var6 + 1, this.ms, var6, this.iF - var6 - 1);
               System.arraycopy(this.mt, var6 + 1, this.mt, var6, this.iF - var6 - 1);
               this.iF--;
               var4.bH();
               return var7;
            case lb:
               return var7;
            case lc:
               return null;
            default:
               throw new IllegalArgumentException();
         }
      }
   }

   public <T> Object a(long var1, long[] var3, int var4, cF var5, boolean var6, BiFunction<long[], ? super T, ? extends T> var7) {
      int var8 = this.r(var1);
      if (var8 < 0) {
         if (var6) {
            Object var14 = var7.apply(var3, null);
            if (var14 != null) {
               cG var15 = this.a(var1, var8, var4, var5);
               var15.b(var1, var3, var14);
               return var14;
            }
         }

         return null;
      } else {
         cG var9 = this.mt[var8];
         Object var10 = var9.ag();
         if (var10 instanceof cF && ((cF)var10).bL() == 0) {
            return var10;
         } else {
            long[] var11 = var9.af();
            int var12 = cF.w(var3, var11);
            if (var12 == 0) {
               if (var10 instanceof cF) {
                  return var10;
               } else {
                  Object var17 = var7.apply(var3, aq.k(var9.ag()));
                  if (var17 == null) {
                     this.b(var1, var8, var4, var5);
                     this.my.dU().d(var9);
                     return null;
                  } else {
                     var9.c(var17);
                     return var17;
                  }
               }
            } else {
               if (var10 instanceof cF) {
                  cF var13 = (cF)var10;
                  if (var13.bM() + 1 >= var12) {
                     return var13;
                  }
               }

               if (var6) {
                  Object var16 = var7.apply(var3, null);
                  if (var16 != null) {
                     this.a(var9, var3, var16, this.my, var12, var5);
                     return var16;
                  } else {
                     return null;
                  }
               } else {
                  return null;
               }
            }
         }
      }
   }

   private cG a(long var1, int var3, int var4, cF var5) {
      cG var6 = this.a(var1, var3, this.mr, var4, var5);
      cF.c(this.my);
      if (var6.af() == null && var6.ag() instanceof dn) {
         dn var7 = (dn)var6.ag();
         if (this.mr != null) {
            this.mr.a(var7, var7.ec(), var4, var5);
         } else {
            var5.a(a(var5, null, this, var7, this.my));
         }

         var6.c(null);
         return var6;
      } else {
         return var6;
      }
   }

   private void b(long var1, int var3, int var4, cF var5) {
      System.arraycopy(this.ms, var3 + 1, this.ms, var3, this.iF - var3 - 1);
      System.arraycopy(this.mt, var3 + 1, this.mt, var3, this.iF - var3 - 1);
      this.iF--;
      var5.b(this.my);
      if (this.mr != null) {
         dn var7 = this.mr;
         var7.b(var4, var5);

         for (dn var9 = var7.mr; var9 != null; var9 = var9.mr) {
            var3 = var9.q(var1);
            var9.g1(var3);
         }
      }
   }

   private void a(cG var1, long[] var2, Object var3, dh<?> var4, int var5, cF var6) {
      long[] var7 = var1.af();
      cF var8 = var6.a(var2, var3, var7, var1.ag(), var5, var4);
      var1.b(var1.an(), var4.dg().m(var7), var8);
      cF.c(var4);
   }

   private void b(int var1, cF var2) {
      dn var3 = this.k1(var1);
      if (var3.iF == 0) {
         cF.kS--;
         this.g0(var1);
      } else if (var3.iF < this.e1(var2.dH()) && var3.iF % 8 == 0) {
         dn var4 = this.j1(var1);
         if (var4 != null && var3.iF + var4.iF < var2.dH()) {
            System.arraycopy(var3.ms, 0, var4.ms, var4.iF, var3.iF);
            System.arraycopy(var3.mt, 0, var4.mt, var4.iF, var3.iF);
            var4.iF = var4.iF + var3.iF;
            cF.kS--;
            this.g0(var1);
         }
      }
   }

   private void g0(int var1) {
      dn var2 = this.k1(var1);
      this.my.dU().f(var2);
      if (this.iF > 0) {
         this.i0(var1);
         this.iF--;
      }
   }

   private void g1(int var1) {
      dn var2 = this.k1(var1);
      if (var2.iF < this.dI() >> 1) {
         if (var2.iF >= 0) {
            dn var3 = this.j0(var1);
            if (var3 != null && !var3.mu) {
               if (var2.iF % 2 == 0 && var3.iF + var2.iF < this.dI()) {
                  System.arraycopy(var2.ms, 0, var3.ms, var3.iF + 1, var2.iF);
                  System.arraycopy(var2.mv, 0, var3.mv, var3.iF + 1, var2.iF + 1);
                  var3.ms[var3.iF] = this.ms[var1 - 1];
                  var3.iF = var3.iF + var2.iF + 1;
                  var3.ej();
                  this.g0(var1);
               }

               return;
            }

            if (var2.iF == 0) {
               dn var4 = var2.k1(0);
               this.a(var4, var1);
               cF.kT--;
               this.my.dU().f(var2);
            }
         } else {
            if (var2.mr != null) {
               cF.kT--;
               return;
            }

            var2.mv[0] = null;
            var2.iF--;
         }
      }
   }

   private void h0(int var1) {
      System.arraycopy(this.ms, var1 + 1, this.ms, var1, this.iF - var1 - 1);
   }

   private void h1(int var1) {
      System.arraycopy(this.mv, var1 + 1, this.mv, var1, this.iF - var1);
      this.mv[this.iF] = null;
   }

   private void i0(int var1) {
      if (var1 > 0) {
         this.h0(var1 - 1);
      } else {
         this.h0(0);
      }

      this.h1(var1);
   }

   private void a(dn var1, int var2) {
      this.mv[var2] = var1;
      if (var2 > 0) {
         this.ms[var2 - 1] = var1.ec();
      }

      var1.g(this);
   }

   public void g(dn var1) {
      this.mr = var1;
   }

   final long[] ef() {
      return this.ms;
   }

   final cG[] eg() {
      return this.mt;
   }

   private void i1(int var1) {
      this.iF = (short)var1;
   }

   private dn j0(int var1) {
      if (var1 > 0) {
         dn var2 = this.k1(var1 - 1);
         return var2.mu ? null : var2;
      } else {
         return null;
      }
   }

   private dn j1(int var1) {
      if (var1 > 0) {
         dn var2 = this.k1(var1 - 1);
         return var2.ei();
      } else {
         return null;
      }
   }

   private dn k0(int var1) {
      return var1 < this.ee() ? this.k1(var1 + 1).eh() : null;
   }

   private dn eh() {
      return this.mu ? this : this.k1(0).eh();
   }

   private dn ei() {
      return this.mu ? this : this.k1(this.ee()).ei();
   }

   dn k1(int var1) {
      return this.mv[var1];
   }

   private void ej() {
      for (int var1 = 0; var1 <= this.ee(); var1++) {
         if (this.mv[var1] != null) {
            this.mv[var1].g(this);
         }
      }
   }

   public final void ek() {
      if (!this.mu) {
         for (int var1 = 0; var1 < this.ee() + 1; var1++) {
            dn var2 = this.k1(var1);
            var2.ek();
            this.my.dU().f(var2);
         }
      }

      if (this.mv != null) {
         for (int var3 = 0; var3 < this.mv.length; var3++) {
            this.mv[var3] = null;
         }
      }

      this.i1(-1);
   }

   public boolean el() {
      return this.mu;
   }

   public void a(cH var1) {
      if (this.el()) {
         var1.kV++;
         var1.kZ = var1.kZ + this.iF;
         var1.kX = var1.kX + this.ms.length;
         if (this.iF < 1 && this.mr != null && this.mr.mr != null) {
            throw new IllegalStateException();
         }
      } else {
         var1.kU++;
         var1.kY = var1.kY + this.iF + 1;
         var1.kW = var1.kW + this.ms.length + 1;
         if (this.iF < 1 && this.mr != null) {
            throw new IllegalStateException();
         }

         for (int var2 = 0; var2 < this.ee() + 1; var2++) {
            this.k1(var2).a(var1);
         }
      }
   }

   public cG em() {
      return this.mt[0];
   }

   public dn en() {
      return this.mv[0];
   }

   public dn[] eo() {
      return this.mv;
   }

   void ep() {
      this.ms = null;
      this.mt = null;
      this.mv = null;
      this.mx = null;
      this.mw = null;
      this.mr = null;
      this.iF = 0;
   }

   dn eq() {
      return this.mx;
   }

   void er() {
      if (this.mw != null) {
         this.mw.mx = this.mx;
      }

      if (this.mx != null) {
         this.mx.mw = this.mw;
      }
   }
}
