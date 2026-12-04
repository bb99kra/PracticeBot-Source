package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.List;

public class cs<T> implements ac<T> {
   public static final boolean kc = true;
   static final boolean kd = true;
   public static final int ke = 50;
   static final int kf = 64;
   private static final int kg = Integer.MAX_VALUE;
   private final int kh;
   private int iF = 0;
   private bT ki = null;

   bT du() {
      return this.ki;
   }

   void f(bT var1) {
      this.ki = var1;
   }

   public cs(int var1) {
      this.kh = var1;
      aq.e1();
   }

   public cs(ah var1) {
      this(var1.bq());
      switch (var1.bt()) {
         case 0:
            return;
         default:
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
      return this.du() == null ? new D(64) : this.a(0, this.du(), new D(64));
   }

   private D a(int var1, bT var2, D var3) {
      var3.dF++;
      if (var2.bE()) {
         var3.dG++;
      }

      if (var2.bF()) {
         var3.dI++;
      }

      var3.dN[var2.bL()]++;
      var3.dO[var1]++;
      int var4 = var2.bG();
      var3.dP[32 - Integer.numberOfLeadingZeros(var4)]++;
      var1 += var2.bL();
      var3.dL += var1;
      if (var2.bO() != null) {
         for (Object var8 : var2.bO()) {
            if (var8 instanceof bT) {
               this.a(var1 + 1, (bT)var8, var3);
            } else if (var8 != null) {
               var3.dM[var1]++;
            }
         }
      } else {
         ArrayList var10 = new ArrayList();
         cu.a(var2.dj(), var3, this.kh, var10);

         for (Object var14 : var10) {
            if (var14 instanceof bT) {
               this.a(var1 + 1, (bT)var14, var3);
            } else if (var14 != null) {
               var3.dM[var1]++;
            }
         }

         if (var10.size() != var2.bD()) {
            System.err.println("WARNING: entry count mismatch: a-found/ec=" + var10.size() + "/" + var2.bG());
         }
      }

      byte var11 = 4;
      var3.dK = var3.dK + aq.i(31);
      int var13 = var2.bG();
      var3.dK = var3.dK + (16 + aq.i(bS.n(var2.cQ())));
      var3.dK = var3.dK + (var2.bO() != null ? 16 + aq.i(var2.bO().length * 4) : 0L);
      if (var13 == 1 && var2 != this.du() && this.iF > 1) {
         System.err.println("WARNING: found lonely node...");
      }

      if (var13 == 0 && var2 != this.du()) {
         System.err.println("WARNING: found ZOMBIE node...");
      }

      if (this.kh <= 31 && var2.bG() > 1L << this.kh) {
         System.err.println("WARNING: Over-populated node found: ec=" + var2.bG());
      }

      int var15 = var2.e(var2.bG(), this.kh);
      var15 = bS.s(var15);
      if (var15 < var2.cQ().length) {
         System.err.println("Array too large: " + var2.cQ().length + " - " + var15 + " = " + (var2.cQ().length - var15));
      }

      var3.dJ += var13;
      return var3;
   }

   @Override
   public T a(long[] var1, T var2) {
      Object var3 = var2 == null ? aq.h0 : var2;
      if (this.du() == null) {
         this.h(var1, var3);
         return null;
      } else {
         Object var4 = this.du();

         while (var4 instanceof bT) {
            bT var5 = (bT)var4;
            var4 = var5.a(var1, var3, this);
         }

         return (T)var4;
      }
   }

   private void h(long[] var1, Object var2) {
      this.ki = bT.l(this.kh, 0, 63);
      long var3 = aq.a(var1, this.ki.bM());
      this.ki.a(var3, -1, var1, var2);
      this.cw();
   }

   @Override
   public boolean c(long... var1) {
      Object var2 = this.du();

      while (var2 instanceof bT) {
         bT var3 = (bT)var2;
         var2 = var3.a(var1, true, null, null, null, this);
      }

      return var2 != null;
   }

   @Override
   public T d(long... var1) {
      Object var2 = this.du();

      while (var2 instanceof bT) {
         bT var3 = (bT)var2;
         var2 = var3.a(var1, true, null, null, null, this);
      }

      return (T)(var2 == aq.h0 ? null : var2);
   }

   @Override
   public T e(long... var1) {
      Object var2 = this.du();
      bT var3 = null;

      while (var2 instanceof bT) {
         bT var4 = (bT)var2;
         var2 = var4.a(var1, false, var3, null, null, this);
         var3 = var4;
      }

      return (T)var2;
   }

   @Override
   public T d(long[] var1, long[] var2) {
      bT[] var3 = new bT[64];
      int var4 = 0;
      Object var5 = this.du();
      bT var6 = null;
      int[] var7 = new int[]{Integer.MAX_VALUE};

      while (var5 instanceof bT) {
         bT var8 = (bT)var5;
         var3[var4++] = var8;
         var5 = var8.a(var1, false, var6, var2, var7, this);
         var6 = var8;
      }

      Object var11 = var5 == aq.h0 ? null : var5;
      if (var7[0] != Integer.MAX_VALUE) {
         if (var3[var4 - 1].bG() == 0 && var4 > 1) {
            var4--;
         }

         while (var4 > 0) {
            if (var3[--var4].bM() + 1 >= var7[0]) {
               var5 = var3[var4];

               while (var5 instanceof bT) {
                  bT var9 = (bT)var5;
                  var5 = var9.a(var2, var11, this);
               }

               var7[0] = Integer.MAX_VALUE;
               break;
            }
         }
      }

      return (T)var11;
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName()
         + " AHC/LHC="
         + 2.0
         + " AHC-on="
         + true
         + " HCI-on="
         + true
         + " NtLimit="
         + 150
         + " NtMaxDim="
         + 8
         + " DEBUG="
         + false;
   }

   @Override
   public String bl() {
      K var1 = new K();
      if (this.du() != null) {
         this.a(var1, this.du(), new long[this.kh]);
      }

      return var1.toString();
   }

   private void a(K var1, bT var2, long[] var3) {
      for (int var4 = 0; var4 < 1L << this.kh; var4++) {
         Object var5 = var2.b(var4, var3);
         if (var5 != null) {
            if (var5 instanceof bT) {
               this.a(var1, (bT)var5, var3);
            } else {
               var1.b(bS.e(var3, 64));
               var1.c("  v=" + var5);
            }
         }
      }
   }

   @Override
   public String u() {
      K var1 = new K();
      if (this.du() != null) {
         this.a(var1, 0, this.du(), new long[this.kh], true);
      }

      return var1.toString();
   }

   private void a(K var1, int var2, bT var3, long[] var4, boolean var5) {
      String var6 = "*";

      for (int var7 = 0; var7 < var2; var7++) {
         var6 = var6 + "-";
      }

      var1.b(var6 + "il=" + var3.bL() + " pl=" + var3.bM() + " ec=" + var3.bG() + " inf=[");
      if (var3.bL() > 0) {
         long var11 = -1L << var3.bL();
         var11 = ~var11;
         var11 <<= var3.bM() + 1;

         for (int var9 = 0; var9 < this.kh; var9++) {
            var1.b(bS.i(var4[var9] & var11) + ",");
         }
      }

      var2 += var3.bL();
      var1.c("]  " + var3);

      for (int var14 = 0; var14 < 1L << this.kh; var14++) {
         Object var8 = var3.b(var14, var4);
         if (var8 != null) {
            if (var8 instanceof bT) {
               var1.c(var6 + "# " + var14 + "  +");
               this.a(var1, var2 + 1, (bT)var8, var4, var5);
            } else {
               var1.b(var6 + bS.e(var4, 64));
               var1.b("  hcPos=" + var14);
               if (var5) {
                  var1.b("  v=" + var8);
               }

               var1.c("");
            }
         }
      }
   }

   @Override
   public ad<T> bm() {
      return new cc<>(this, null).doReset();
   }

   @Override
   public ag<T> c(long[] var1, long[] var2) {
      if (var1.length == this.kh && var2.length == this.kh) {
         ce var3 = new ce<>(this, null);
         var3.f(var1, var2);
         return var3;
      } else {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.kh);
      }
   }

   @Override
   public List<t<T>> e(long[] var1, long[] var2) {
      return this.a(var1, var2, Integer.MAX_VALUE, null, z1.aE());
   }

   @Override
   public <R> List<R> a(long[] var1, long[] var2, int var3, y var4, z1<T, R> var5) {
      if (var1.length != this.kh || var2.length != this.kh) {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.kh);
      } else if (this.du() == null) {
         return new ArrayList<>();
      } else {
         co var6 = new co(null, var5, () -> new t<>(new long[this.kh], null));
         bW var7 = new bW<>(this.kh, var6);
         return var7.a(this.du(), var1, var2, var3);
      }
   }

   @Override
   public int bn() {
      return this.kh;
   }

   @Override
   public int bo() {
      return 64;
   }

   @Override
   public af<T> b(int var1, long... var2) {
      return new cg<>(this).a(var1, n.ae, var2);
   }

   @Override
   public af<T> a(int var1, k var2, y var3, long... var4) {
      return new cg<>(this).a(var1, var2, var4);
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
      ce var6 = new ce<>(this, var5);
      ab var7 = new ab<>(var6, this, (k)var3, var5);
      var7.a(var1, var4);
      return var7;
   }

   @Override
   public void clear() {
      this.ki = null;
      this.iF = 0;
   }

   static long a(long var0, long var2, long var4) {
      long var6 = var0 | ~var4;
      return ++var6 & var4 | var2;
   }
}
