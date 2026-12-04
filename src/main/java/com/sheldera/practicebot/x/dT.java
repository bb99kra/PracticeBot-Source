package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class dT<T> implements ac<T> {
   public static final boolean nE = true;
   static final int nF = 64;
   private static final int nG = Integer.MAX_VALUE;
   private final int nH;
   private final int nI;
   private final int nJ;
   private int iF;
   private dr nK = null;
   private final Q<dr> nL;
   private final Q<dU> nM;
   private final O nN;
   private final dY nO;

   dr eG() {
      return this.nK;
   }

   public dT(int var1) {
      this.nJ = var1;
      this.nL = Q.c(dr::new);
      this.nM = Q.c(dU::new);
      this.nN = O.aW();
      this.nO = dY.eJ();
      aq.e1();
      switch (this.nJ) {
         case 1:
            this.nH = 2;
            this.nI = 2;
            break;
         case 2:
            this.nH = 4;
            this.nI = 2;
            break;
         case 3:
            this.nH = 8;
            this.nI = 2;
            break;
         case 4:
            this.nH = 16;
            this.nI = 2;
            break;
         case 5:
            this.nH = 16;
            this.nI = 3;
            break;
         case 6:
            this.nH = 16;
            this.nI = 5;
            break;
         case 7:
            this.nH = 16;
            this.nI = 9;
            break;
         case 8:
            this.nH = 16;
            this.nI = 17;
            break;
         case 9:
            this.nH = 32;
            this.nI = 17;
            break;
         case 10:
            this.nH = 32;
            this.nI = 33;
            break;
         case 11:
            this.nH = 32;
            this.nI = 65;
            break;
         case 12:
            this.nH = 64;
            this.nI = 65;
            break;
         default:
            this.nH = 100;
            this.nI = 100;
      }
   }

   public dT(ah var1) {
      this(var1.bq());
      if (var1.bt() != 0) {
         throw new UnsupportedOperationException("type= " + var1.bt());
      }
   }

   void cw() {
      this.iF++;
   }

   void cx() {
      this.iF--;
   }

   @Override
   public int size() {
      return this.iF;
   }

   @Override
   public D bk() {
      return this.eG() == null ? new D(64) : this.a(0, this.eG(), new D(64));
   }

   private D a(int var1, dr var2, D var3) {
      var3.dF++;
      var3.dN[var2.bL()]++;
      var3.dO[var1]++;
      int var4 = var2.bG();
      var3.dP[32 - Integer.numberOfLeadingZeros(var4)]++;
      var1 += var2.bL();
      var3.dL += var1;
      ArrayList var5 = new ArrayList();
      var2.a(var3, var5);

      for (ds var7 : var5) {
         if (var7.ag() instanceof dr) {
            dr var8 = (dr)var7.ag();
            if (var8.bL() + 1 + var8.bM() != var2.bM()) {
               throw new IllegalStateException();
            }

            this.a(var1 + 1, var8, var3);
         } else {
            var3.dM[var1]++;
         }
      }

      if (var5.size() != var2.bG()) {
         System.err.println("WARNING: entry count mismatch: a-found/ec=" + var5.size() + "/" + var2.bG());
      }

      byte var10 = 4;
      var3.dK = var3.dK + aq.i(31);
      int var11 = var2.bG();
      var3.dK += 16L;
      if (var11 == 1 && var2 != this.eG() && this.iF > 1) {
         System.err.println("WARNING: found lonely node...");
      }

      if (var11 == 0 && var2 != this.eG()) {
         System.err.println("WARNING: found ZOMBIE node...");
      }

      if (this.nJ <= 31 && var2.bG() > 1L << this.nJ) {
         System.err.println("WARNING: Over-populated node found: ec=" + var2.bG());
      }

      var3.dJ += var11;
      return var3;
   }

   @Override
   public T a(long[] var1, T var2) {
      long[] var3 = dq.m1(this.nJ);
      Object var4 = var2 == null ? aq.h0 : var2;
      if (this.eG() == null) {
         this.a(var1, var4, var3);
         return null;
      } else {
         Object var5 = this.eG();

         while (var5 instanceof dr) {
            dr var6 = (dr)var5;
            var5 = var6.a(var1, var4, this, var3);
         }

         return (T)var5;
      }
   }

   private void a(long[] var1, Object var2, long[] var3) {
      this.nK = dr.b(this.nJ, 0, 63, this);
      ar.a(var1, this.nK.bM(), var3);
      this.nK.a(var3, var1, var2, this);
      this.cw();
   }

   @Override
   public boolean c(long... var1) {
      long[] var2 = dq.m1(this.nJ);
      Object var3 = this.eG();

      while (var3 instanceof dr) {
         dr var4 = (dr)var3;
         var3 = var4.a(var1, true, null, null, this, var2);
      }

      return var3 != null;
   }

   @Override
   public T d(long... var1) {
      long[] var2 = dq.m1(this.nJ);
      Object var3 = this.eG();

      while (var3 instanceof dr) {
         dr var4 = (dr)var3;
         var3 = var4.a(var1, true, null, null, this, var2);
      }

      return (T)(var3 == aq.h0 ? null : var3);
   }

   @Override
   public T e(long... var1) {
      long[] var2 = dq.m1(this.nJ);
      Object var3 = this.eG();
      dr var4 = null;

      while (var3 instanceof dr) {
         dr var5 = (dr)var3;
         var3 = var5.a(var1, false, var4, null, this, var2);
         var4 = var5;
      }

      return (T)var3;
   }

   @Override
   public T d(long[] var1, long[] var2) {
      long[] var3 = dq.m1(this.nJ);
      dr[] var4 = new dr[64];
      int var5 = 0;
      Object var6 = this.eG();
      dr var7 = null;
      dU var8 = this.nM.get().z(var2);

      while (var6 instanceof dr) {
         dr var9 = (dr)var6;
         var4[var5++] = var9;
         var6 = var9.a(var1, false, var7, var8, this, var3);
         var7 = var9;
      }

      Object var12 = var6 == aq.h0 ? null : var6;
      if (var8.mh != Integer.MAX_VALUE) {
         if (var4[var5 - 1].bG() == 0 && var5 > 1) {
            var5--;
         }

         while (var5 > 0) {
            if (var4[--var5].bM() + 1 >= var8.mh) {
               var6 = var4[var5];

               while (var6 instanceof dr) {
                  dr var10 = (dr)var6;
                  var6 = var10.a(var2, var12, this, var3);
               }

               var8.mh = Integer.MAX_VALUE;
               break;
            }
         }
      }

      this.nM.p(var8);
      return (T)var12;
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + " HCI-on=" + true + " BstSize=" + this.nI + "/" + this.nH + " DEBUG=" + false;
   }

   @Override
   public String bl() {
      K var1 = new K();
      if (this.eG() != null) {
         this.a(var1, this.eG());
      }

      return var1.toString();
   }

   private void a(K var1, dr var2) {
      dV var3 = var2.eu();

      while (var3.dX()) {
         ds var4 = var3.eI();
         if (var4.ag() instanceof dr) {
            this.a(var1, (dr)var4.ag());
         } else {
            var1.b(dp.e(var4.af(), 64));
            var1.c("  v=" + var4.ag());
         }
      }
   }

   @Override
   public String u() {
      K var1 = new K();
      if (this.eG() != null) {
         this.a(var1, 0, this.eG(), new long[this.nJ], true);
      }

      return var1.toString();
   }

   private void a(K var1, int var2, dr var3, long[] var4, boolean var5) {
      String var6 = "*";

      for (int var7 = 0; var7 < var2; var7++) {
         var6 = var6 + "-";
      }

      var1.b(var6 + "il=" + var3.bL() + " pl=" + var3.bM() + " ec=" + var3.bG() + " inf=[");
      if (var3.bL() > 0) {
         long var11 = -1L << var3.bL();
         var11 = ~var11;
         var11 <<= var3.bM() + 1;

         for (int var9 = 0; var9 < this.nJ; var9++) {
            var1.b(dp.i(var4[var9] & var11) + ",");
         }
      }

      var2 += var3.bL();
      var1.c("]  " + var3);
      dV var14 = var3.eu();

      while (var14.dX()) {
         ds var8 = var14.eI();
         if (var8.ag() instanceof dr) {
            var1.c(var6 + "# " + Arrays.toString(var8.ae()) + "  +");
            this.a(var1, var2 + 1, (dr)var8.ag(), var8.af(), var5);
         } else {
            var1.b(var6 + dp.e(var8.af(), 64));
            var1.b("  hcPos=" + Arrays.toString(var8.ae()));
            if (var5) {
               var1.b("  v=" + var8.ag());
            }

            var1.c("");
         }
      }
   }

   @Override
   public ad<T> bm() {
      return new dB<>(this, null).ez();
   }

   @Override
   public ag<T> c(long[] var1, long[] var2) {
      if (var1.length == this.nJ && var2.length == this.nJ) {
         dG var3 = new dG<>(this, null);
         var3.f(var1, var2);
         return var3;
      } else {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.nJ);
      }
   }

   @Override
   public ag<T> a(long[] var1, long[] var2, y var3) {
      if (var1.length == this.nJ && var2.length == this.nJ) {
         dG var4 = new dG<>(this, var3);
         var4.f(var1, var2);
         return var4;
      } else {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.nJ);
      }
   }

   @Override
   public List<t<T>> e(long[] var1, long[] var2) {
      return this.a(var1, var2, Integer.MAX_VALUE, null, z1.aE());
   }

   @Override
   public <R> List<R> a(long[] var1, long[] var2, int var3, y var4, z1<T, R> var5) {
      if (var1.length != this.nJ || var2.length != this.nJ) {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.nJ);
      } else if (this.eG() == null) {
         return new ArrayList<>();
      } else {
         if (var4 == null) {
            aa var6 = new aa();
            var6.b(var1, var2);
            var4 = var6;
         }

         dP var8 = new dP((y)var4, var5, () -> new t<>(new long[this.nJ], null));
         dw var7 = new dw<>(this.nJ, var8);
         return var7.a(this.eG(), var1, var2, var3);
      }
   }

   @Override
   public int bn() {
      return this.nJ;
   }

   @Override
   public int bo() {
      return 64;
   }

   @Override
   public af<T> b(int var1, long... var2) {
      return new dI<>(this).a(var1, n.ae, var2);
   }

   @Override
   public af<T> a(int var1, k var2, y var3, long... var4) {
      return new dD<>(this, var1, var4, var2);
   }

   @Override
   public ab<T> b(double var1, long... var3) {
      return this.a(var1, null, var3);
   }

   @Override
   public ab<T> a(double var1, k var3, long... var4) {
      z var5 = new z();
      if (var3 == null) {
         var3 = n.ae;
      }

      var5.a(var4, (k)var3, var1);
      dG var6 = new dG<>(this, var5);
      ab var7 = new ab<>(var6, this, (k)var3, var5);
      var7.a(var1, var4);
      return var7;
   }

   @Override
   public void clear() {
      this.nK = null;
      this.iF = 0;
   }

   Q<dr> de() {
      return this.nL;
   }

   O dg() {
      return this.nN;
   }

   public dY eH() {
      return this.nO;
   }
}
