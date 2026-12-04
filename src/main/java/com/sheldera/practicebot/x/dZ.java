package com.sheldera.practicebot.x;

import java.util.Arrays;

public class dZ {
   private static final int nY = 4;
   private dZ nZ;
   private long[][] oa;
   private ds[] ob;
   private int iF;
   private boolean mu;
   private dZ[] oc;
   private dZ od;
   private dZ oe;
   private final dT<?> of;
   @Deprecated
   private static final int og = -1000;

   dZ(dr var1, dZ var2, boolean var3, dZ var4, dT<?> var5) {
      this.of = var5;
      this.a(var1, var2, var3, var4);
   }

   void a(dr var1, dZ var2, boolean var3, dZ var4) {
      this.oe = null;
      this.od = null;
      this.nZ = var2;
      if (var3) {
         this.iF = 0;
         int var5 = var1.dH() <= 8 ? 2 : 4;
         this.oa = this.of.eH().n1(var5);
         this.ob = this.of.eH().n0(var5);
         this.oc = null;
         dr.kS++;
      } else {
         this.iF = -1;
         this.oa = this.of.eH().n1(var1.dI());
         this.ob = null;
         this.oc = this.of.eH().o0(var1.dI() + 1);
         dr.kT++;
      }

      this.mu = var3;
      if (var3 && var4 != null) {
         this.oe = var4.oe;
         this.od = var4;
         var4.oe = this;
         if (this.oe != null) {
            this.oe.od = this;
         }
      } else {
         this.oe = null;
         this.od = null;
      }
   }

   public static dZ b(dr var0, dZ var1, boolean var2, dZ var3, dT<?> var4) {
      return var4.eH().a(var0, var1, var2, var3, var4);
   }

   public static dZ a(dr var0, dZ var1, dZ var2, dZ var3, dT<?> var4) {
      dZ var5 = b(var0, var1, false, null, var4);
      var5.iF++;
      var5.oc[0] = var2;
      var5.iF++;
      var5.oc[1] = var3;
      var5.oa[0] = var3.eK();
      var2.f(var5);
      var3.f(var5);
      return var5;
   }

   private int dI() {
      return this.oa.length;
   }

   private int e1(int var1) {
      return var1 >> 1;
   }

   private int f0(int var1) {
      return var1 >> 1;
   }

   public dZ ab(long[] var1) {
      int var2 = this.ad(var1);
      if (var2 >= 0) {
         var2++;
      } else {
         var2 = -(var2 + 1);
      }

      return this.oc[var2];
   }

   public ds a(long[] var1, long[] var2, dr var3, dU var4) {
      int var5 = this.ad(var1);
      if (var5 >= 0) {
         var5++;
      } else {
         var5 = -(var5 + 1);
      }

      dZ var6 = this.oc[var5];
      ds var7;
      if (var6.el()) {
         var7 = var6.b(var1, var2, var3, var4);
         this.b(var5, var3);
      } else {
         var7 = var6.a(var1, var2, var3, var4);
         this.g1(var5);
      }

      return var7;
   }

   public Object a(long[] var1, dr var2) {
      int var3 = this.ad(var1);
      if (var3 >= 0) {
         var3++;
      } else {
         var3 = -(var3 + 1);
      }

      dZ var4 = this.r0(var3);
      if (var4.el()) {
         ds var5 = var4.a(var1, this, var3, var2);
         if (var5.af() == null && var5.ag() instanceof dZ) {
            dZ var6 = (dZ)var5.ag();
            this.a(var6, var6.eK(), var3, var2);
            var5.a(var1, null, null);
            return var5;
         } else {
            return var5;
         }
      } else {
         return var4;
      }
   }

   public ds ac(long[] var1) {
      int var2 = this.ad(var1);
      return var2 >= 0 ? this.ob[var2] : null;
   }

   private int ad(long[] var1) {
      return dq.a(this.oa, 0, this.iF, var1);
   }

   private void a(int var1, long[] var2, ds var3, dr var4) {
      this.a(var1, var4);
      this.oa[var1] = var2;
      this.ob[var1] = var3;
      this.iF++;
      var4.bI();
   }

   private void a(int var1, dr var2) {
      this.b(var2);
      if (var1 < this.iF) {
         System.arraycopy(this.oa, var1, this.oa, var1 + 1, this.iF - var1);
         System.arraycopy(this.ob, var1, this.ob, var1 + 1, this.iF - var1);
      }
   }

   private void b(dr var1) {
      if (this.iF + 1 > this.oa.length) {
         int var2 = this.oa.length * 2 > var1.dH() ? var1.dH() : this.oa.length * 2;
         this.oa = this.of.eH().a(this.oa, var2);
         this.ob = this.of.eH().a(this.ob, var2);
      }
   }

   private void f1(int var1) {
      if (var1 > this.oa.length) {
         this.oa = this.of.eH().a(this.oa, var1);
         this.ob = this.of.eH().a(this.ob, var1);
      }
   }

   public final ds a(long[] var1, dZ var2, int var3, dr var4) {
      if (!this.mu) {
         throw new IllegalStateException("Tree inconsistency.");
      } else {
         int var5 = this.ad(var1);
         if (var5 >= 0) {
            return this.ob[var5];
         } else {
            ds var6 = new ds(var1, null, null);
            if (this.iF < var4.dH()) {
               var5 = -(var5 + 1);
               this.b(var4);
               if (var5 < this.iF) {
                  System.arraycopy(this.oa, var5, this.oa, var5 + 1, this.iF - var5);
                  System.arraycopy(this.ob, var5, this.ob, var5 + 1, this.iF - var5);
               }

               this.oa[var5] = var1;
               this.ob[var5] = var6;
               this.iF++;
               var4.bI();
               return var6;
            } else {
               boolean var8 = false;
               boolean var9 = false;
               dZ var7;
               if (var2 == null) {
                  var7 = var4.a(null, true, this, this.of);
                  var8 = true;
               } else {
                  dZ var10 = var2.q1(var3);
                  if (var10 != null && var10.iF < var4.dH() - 1) {
                     var7 = var10;
                     var9 = false;
                  } else {
                     dZ var11 = var2.q0(var3);
                     if (var11 != null && var11.iF < var4.dH() - 1) {
                        var7 = var11;
                        var9 = true;
                     } else {
                        var7 = var4.a(var2, true, this, this.of);
                        var8 = true;
                     }
                  }
               }

               this.f1(var4.dH());
               var7.f1(var4.dH());
               int var15 = this.iF + var7.iF >> 1;
               int var16 = this.iF - var15;
               if (var8) {
                  System.arraycopy(this.oa, var15, var7.oa, 0, var16);
                  System.arraycopy(this.ob, var15, var7.ob, 0, var16);
               } else if (var9) {
                  System.arraycopy(this.oa, 0, var7.oa, var7.iF, var16);
                  System.arraycopy(this.ob, 0, var7.ob, var7.iF, var16);
                  System.arraycopy(this.oa, var16, this.oa, 0, this.iF - var16);
                  System.arraycopy(this.ob, var16, this.ob, 0, this.iF - var16);
               } else {
                  System.arraycopy(var7.oa, 0, var7.oa, var16, var7.iF);
                  System.arraycopy(var7.ob, 0, var7.ob, var16, var7.iF);
                  System.arraycopy(this.oa, var15, var7.oa, 0, var16);
                  System.arraycopy(this.ob, var15, var7.ob, 0, var16);
               }

               var5 = -(var5 + 1);
               int var12 = var7.iF;
               this.iF = (short)var15;
               var7.iF = (short)(var16 + var7.iF);
               if (!var8 && var9) {
                  if (dq.aa(var1, this.oa[0])) {
                     var7.a(var5 + var12, var1, var6, var4);
                  } else {
                     this.a(var5 - var16, var1, var6, var4);
                  }
               } else if (dq.aa(var1, var7.oa[0])) {
                  this.a(var5, var1, var6, var4);
               } else {
                  var7.a(var5 - var15, var1, var6, var4);
               }

               if (var8) {
                  var6.c(var7);
                  return var6;
               } else {
                  if (var9) {
                     var2.o(this.eK(), var3 - 1);
                  } else {
                     var2.o(var7.eK(), var3 - 1 + 1);
                  }

                  return var6;
               }
            }
         }
      }
   }

   private void o(long[] var1, int var2) {
      if (var2 >= 0 && this.oa[var2] != var1) {
         this.oa[var2] = var1;
      }
   }

   private void a(dZ var1, long[] var2, int var3, dr var4) {
      if (this.mu) {
         throw new IllegalStateException("Tree inconsistency");
      } else {
         if (this.iF < this.dI()) {
            if (var3 == -1000) {
               int var5 = this.ad(var2);
               var3 = -(var5 + 1);
            }

            if (var3 > 0) {
               System.arraycopy(this.oa, var3, this.oa, var3 + 1, this.iF - var3);
               System.arraycopy(this.oc, var3 + 1, this.oc, var3 + 2, this.iF - var3);
               this.oa[var3] = var2;
               this.oc[var3 + 1] = var1;
               var1.f(this);
               this.iF++;
            } else {
               byte var9;
               if (this.iF < 0) {
                  var9 = 0;
               } else {
                  System.arraycopy(this.oa, 0, this.oa, 1, this.iF);
                  long[] var6 = this.oc[0].eK();
                  if (dq.aa(var6, var2)) {
                     var9 = 1;
                     this.oa[0] = var2;
                  } else {
                     var9 = 0;
                     this.oa[0] = var6;
                  }

                  System.arraycopy(this.oc, var9, this.oc, var9 + 1, this.iF - var9 + 1);
               }

               this.oc[var9] = var1;
               var1.f(this);
               this.iF++;
            }
         } else {
            dZ var10 = var4.a(this.nZ, false, null, this.of);
            int var11 = this.f0(this.oa.length);
            System.arraycopy(this.oa, var11 + 1, var10.oa, 0, this.iF - var11 - 1);
            System.arraycopy(this.oc, var11 + 1, var10.oc, 0, this.iF - var11);
            var10.iF = (short)(this.iF - var11 - 1);
            var10.ej();
            if (this.nZ == null) {
               dZ var7 = var4.a(null, false, null, this.of);
               var7.oc[0] = this;
               var7.iF = 0;
               this.f(var7);
               var4.a(var7);
            }

            this.nZ.a(var10, this.oa[var11], -1000, var4);
            this.iF = (short)var11;
            long[] var8 = var10.eK();
            dZ var12;
            if (dq.aa(var2, var8)) {
               var12 = this;
            } else {
               var12 = var10;
            }

            var12.a(var1, var2, -1000, var4);
         }
      }
   }

   private long[] eK() {
      return this.mu ? this.oa[0] : this.r0(0).eK();
   }

   public void e(String var1) {
      if (this.mu) {
         System.out.println(var1 + "Leaf page: nK=" + this.iF + " keys=" + Arrays.toString((Object[])this.oa));
         System.out.println(var1 + "                         " + Arrays.toString((Object[])this.ob));
      } else {
         System.out.println(var1 + "Inner page: nK=" + this.iF + " keys=" + Arrays.toString((Object[])this.oa));
         System.out.print(var1 + "[");

         for (int var2 = 0; var2 <= this.iF; var2++) {
            if (this.oc[var2] != null) {
               System.out.print(var1 + "i=" + var2 + ": ");
               this.oc[var2].e(var1 + "  ");
            }
         }

         System.out.println(']');
      }
   }

   public void a(K var1, String var2) {
      if (this.mu) {
         var1.c(var2 + "Leaf page: nK=" + this.iF + " keys=" + Arrays.toString((Object[])this.oa));
         var1.c(var2 + "                         " + Arrays.toString((Object[])this.ob));
      } else {
         var1.c(var2 + "Inner page: nK=" + this.iF + " keys=" + Arrays.toString((Object[])this.oa));
         var1.b(var2 + "[");

         for (int var3 = 0; var3 <= this.iF; var3++) {
            if (this.oc[var3] != null) {
               var1.b(var2 + "i=" + var3 + ": ");
               this.oc[var3].a(var1, var2 + "  ");
            }
         }

         var1.c("]");
      }
   }

   public void ed() {
      System.out.println("PrintLocal() for " + this);
      if (this.mu) {
         System.out.println("Leaf page: nK=" + this.iF + " oids=" + Arrays.toString((Object[])this.oa));
         System.out.println("                         " + Arrays.toString((Object[])this.ob));
      } else {
         System.out.println("Inner page: nK=" + this.iF + " oids=" + Arrays.toString((Object[])this.oa));
         System.out.println("                      " + Arrays.toString((Object[])this.oc));
      }
   }

   public int ee() {
      return this.iF;
   }

   public ds b(long[] var1, long[] var2, dr var3, dU var4) {
      int var5 = this.ad(var1);
      if (var5 < 0) {
         return null;
      } else {
         ds var6 = this.ob[var5];
         du var7 = var3.a(var6, var2, var4);
         switch (var7) {
            case mD:
               System.arraycopy(this.oa, var5 + 1, this.oa, var5, this.iF - var5 - 1);
               System.arraycopy(this.ob, var5 + 1, this.ob, var5, this.iF - var5 - 1);
               this.iF--;
               var3.bH();
               return var6;
            case mE:
               return var6;
            case mF:
               return null;
            default:
               throw new IllegalArgumentException();
         }
      }
   }

   private void b(int var1, dr var2) {
      dZ var3 = this.r0(var1);
      if (var3.iF == 0) {
         dr.kS--;
         this.g0(var1);
      } else if (var3.iF < this.e1(var2.dH()) && var3.iF % 8 == 0) {
         dZ var4 = this.q0(var1);
         if (var4 != null && var3.iF + var4.iF < var2.dH()) {
            System.arraycopy(var3.oa, 0, var4.oa, var4.iF, var3.iF);
            System.arraycopy(var3.ob, 0, var4.ob, var4.iF, var3.iF);
            var4.iF = var4.iF + var3.iF;
            dr.kS--;
            this.g0(var1);
         }
      }
   }

   private void g0(int var1) {
      dZ var2 = this.r0(var1);
      this.of.eH().e(var2);
      if (this.iF > 0) {
         this.i0(var1);
         this.iF--;
      }
   }

   private void g1(int var1) {
      dZ var2 = this.r0(var1);
      if (var2.iF < this.dI() >> 1) {
         if (var2.iF >= 0) {
            dZ var3 = this.p1(var1);
            if (var3 != null && !var3.mu) {
               if (var2.iF % 2 == 0 && var3.iF + var2.iF < this.dI()) {
                  System.arraycopy(var2.oa, 0, var3.oa, var3.iF + 1, var2.iF);
                  System.arraycopy(var2.oc, 0, var3.oc, var3.iF + 1, var2.iF + 1);
                  var3.oa[var3.iF] = this.oa[var1 - 1];
                  var3.iF = var3.iF + var2.iF + 1;
                  var3.ej();
                  this.g0(var1);
               }

               return;
            }

            if (var2.iF == 0) {
               dZ var4 = var2.r0(0);
               this.a(var4, var1);
               dr.kT--;
               this.of.eH().e(var2);
            }
         } else {
            if (var2.nZ != null) {
               dr.kT--;
               return;
            }

            var2.oc[0] = null;
            var2.iF--;
         }
      }
   }

   private void h0(int var1) {
      System.arraycopy(this.oa, var1 + 1, this.oa, var1, this.iF - var1 - 1);
   }

   private void h1(int var1) {
      System.arraycopy(this.oc, var1 + 1, this.oc, var1, this.iF - var1);
      this.oc[this.iF] = null;
   }

   private void i0(int var1) {
      if (var1 > 0) {
         this.h0(var1 - 1);
      } else {
         this.h0(0);
      }

      this.h1(var1);
   }

   private void a(dZ var1, int var2) {
      this.oc[var2] = var1;
      if (var2 > 0) {
         this.oa[var2 - 1] = var1.eK();
      }

      var1.f(this);
   }

   void f(dZ var1) {
      this.nZ = var1;
   }

   final long[][] eL() {
      return this.oa;
   }

   final ds[] eM() {
      return this.ob;
   }

   private void i1(int var1) {
      this.iF = (short)var1;
   }

   private dZ p1(int var1) {
      if (var1 > 0) {
         dZ var2 = this.r0(var1 - 1);
         return var2.mu ? null : var2;
      } else {
         return null;
      }
   }

   private dZ q0(int var1) {
      if (var1 > 0) {
         dZ var2 = this.r0(var1 - 1);
         return var2.eO();
      } else {
         return null;
      }
   }

   private dZ q1(int var1) {
      return var1 < this.ee() ? this.r0(var1 + 1).eN() : null;
   }

   private dZ eN() {
      return this.mu ? this : this.r0(0).eN();
   }

   private dZ eO() {
      return this.mu ? this : this.r0(this.ee()).eO();
   }

   dZ r0(int var1) {
      return this.oc[var1];
   }

   private void ej() {
      for (int var1 = 0; var1 <= this.ee(); var1++) {
         if (this.oc[var1] != null) {
            this.oc[var1].f(this);
         }
      }
   }

   public final void eP() {
      if (!this.mu) {
         for (int var1 = 0; var1 < this.ee() + 1; var1++) {
            dZ var2 = this.r0(var1);
            var2.eP();
            this.of.eH().e(var2);
         }
      }

      if (this.oc != null) {
         for (int var3 = 0; var3 < this.oc.length; var3++) {
            this.oc[var3] = null;
         }
      }

      this.i1(-1);
   }

   public boolean el() {
      return this.mu;
   }

   public void a(dt var1) {
      if (this.el()) {
         var1.kV++;
         var1.kZ = var1.kZ + this.iF;
         var1.kX = var1.kX + this.oa.length;
         if (this.iF < 1 && this.nZ != null && this.nZ.nZ != null) {
            throw new IllegalStateException();
         }
      } else {
         var1.kU++;
         var1.kY = var1.kY + this.iF + 1;
         var1.kW = var1.kW + this.oa.length + 1;
         if (this.iF < 1 && this.nZ != null) {
            throw new IllegalStateException();
         }

         for (int var2 = 0; var2 < this.ee() + 1; var2++) {
            this.r0(var2).a(var1);
         }
      }
   }

   public ds eQ() {
      return this.ob[0];
   }

   public dZ eR() {
      return this.oc[0];
   }

   dZ[] eS() {
      return this.oc;
   }

   void ep() {
      this.oa = (long[][])null;
      this.ob = null;
      this.oc = null;
      this.oe = null;
      this.od = null;
      this.nZ = null;
   }

   dZ eT() {
      return this.oe;
   }

   void er() {
      if (this.od != null) {
         this.od.oe = this.oe;
      }

      if (this.oe != null) {
         this.oe.od = this.od;
      }
   }
}
