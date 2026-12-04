package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class aM<T> implements ac<T> {
   public static final boolean gw = true;
   static final boolean gx = true;
   public static final int gy = 50;
   static final int gz = 64;
   private static final int gA = Integer.MAX_VALUE;
   private final int gB;
   private final AtomicInteger gC = new AtomicInteger();
   private S gD = null;

   S cv() {
      return this.gD;
   }

   void f(S var1) {
      this.gD = var1;
   }

   public aM(int var1) {
      this.gB = var1;
      aq.e1();
   }

   public aM(ah var1) {
      this.gB = var1.bq();
      aq.e1();
      switch (var1.bt()) {
         case 0:
            return;
         default:
            throw new UnsupportedOperationException("type= " + var1.bt());
      }
   }

   void cw() {
      this.gC.incrementAndGet();
   }

   void cx() {
      this.gC.decrementAndGet();
   }

   @Override
   public int size() {
      return this.gC.get();
   }

   @Override
   public D bk() {
      return this.cv() == null ? new D(64) : this.a(0, this.cv(), new D(64));
   }

   private D a(int var1, S var2, D var3) {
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
            if (var8 instanceof S) {
               this.a(var1 + 1, (S)var8, var3);
            } else if (var8 != null) {
               var3.dM[var1]++;
            }
         }
      } else {
         ArrayList var10 = new ArrayList();
         aO.a(var2.bN(), var3, this.gB, var10);

         for (Object var14 : var10) {
            if (var14 instanceof S) {
               this.a(var1 + 1, (S)var14, var3);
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
      var3.dK = var3.dK + (16 + aq.i(R.n(var2.eK)));
      var3.dK = var3.dK + (var2.bO() != null ? 16 + aq.i(var2.bO().length * 4) : 0L);
      if (var13 == 1 && var2 != this.cv() && this.gC.get() > 1) {
         System.err.println("WARNING: found lonely node...");
      }

      if (var13 == 0 && var2 != this.cv()) {
         System.err.println("WARNING: found ZOMBIE node...");
      }

      if (this.gB <= 31 && var2.bG() > 1L << this.gB) {
         System.err.println("WARNING: Over-populated node found: ec=" + var2.bG());
      }

      int var15 = var2.e(var2.bG(), this.gB);
      var15 = R.s(var15);
      if (var15 < var2.eK.length) {
         System.err.println("Array too large: " + var2.eK.length + " - " + var15 + " = " + (var2.eK.length - var15));
      }

      var3.dJ += var13;
      return var3;
   }

   @Override
   public T a(long[] var1, T var2) {
      Object var3 = var2 == null ? aq.h0 : var2;
      if (this.cv() == null) {
         this.h(var1, var3);
         return null;
      } else {
         Object var4 = this.cv();

         while (var4 instanceof S) {
            S var5 = (S)var4;
            var4 = var5.a(var1, var3, this);
         }

         return (T)var4;
      }
   }

   void h(long[] var1, Object var2) {
      this.gD = S.d(this.gB, 0, 63);
      long var3 = aq.a(var1, this.gD.bM());
      this.gD.a(var3, -1, var1, var2);
      this.cw();
   }

   @Override
   public boolean c(long... var1) {
      Object var2 = this.cv();

      while (var2 instanceof S) {
         S var3 = (S)var2;
         var2 = var3.a(var1, true, null, null, null, this);
      }

      return var2 != null;
   }

   @Override
   public T d(long... var1) {
      Object var2 = this.cv();

      while (var2 instanceof S) {
         S var3 = (S)var2;
         var2 = var3.a(var1, true, null, null, null, this);
      }

      return (T)(var2 == aq.h0 ? null : var2);
   }

   @Override
   public T e(long... var1) {
      Object var2 = this.cv();
      S var3 = null;

      while (var2 instanceof S) {
         S var4 = (S)var2;
         var2 = var4.a(var1, false, var3, null, null, this);
         var3 = var4;
      }

      return (T)var2;
   }

   @Override
   public T d(long[] var1, long[] var2) {
      S[] var3 = new S[64];
      int var4 = 0;
      Object var5 = this.cv();
      S var6 = null;
      int[] var7 = new int[]{Integer.MAX_VALUE};

      while (var5 instanceof S) {
         S var8 = (S)var5;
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

               while (var5 instanceof S) {
                  S var9 = (S)var5;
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
         + 6
         + " DEBUG="
         + false;
   }

   @Override
   public String bl() {
      K var1 = new K();
      if (this.cv() != null) {
         this.a(var1, this.cv(), new long[this.gB]);
      }

      return var1.toString();
   }

   private void a(K var1, S var2, long[] var3) {
      for (int var4 = 0; var4 < 1L << this.gB; var4++) {
         Object var5 = var2.b(var4, var3);
         if (var5 != null) {
            if (var5 instanceof S) {
               this.a(var1, (S)var5, var3);
            } else {
               var1.b(R.e(var3, 64));
               var1.c("  v=" + var5);
            }
         }
      }
   }

   @Override
   public String u() {
      K var1 = new K();
      if (this.cv() != null) {
         this.a(var1, 0, this.cv(), new long[this.gB], true);
      }

      return var1.toString();
   }

   private void a(K var1, int var2, S var3, long[] var4, boolean var5) {
      String var6 = "*";

      for (int var7 = 0; var7 < var2; var7++) {
         var6 = var6 + "-";
      }

      var1.b(var6 + "il=" + var3.bL() + " pl=" + var3.bM() + " ec=" + var3.bG() + " inf=[");
      if (var3.bL() > 0) {
         long var11 = -1L << var3.bL();
         var11 = ~var11;
         var11 <<= var3.bM() + 1;

         for (int var9 = 0; var9 < this.gB; var9++) {
            var1.b(R.i(var4[var9] & var11) + ",");
         }
      }

      var2 += var3.bL();
      var1.c("]  " + var3);

      for (int var14 = 0; var14 < 1L << this.gB; var14++) {
         Object var8 = var3.b(var14, var4);
         if (var8 != null) {
            if (var8 instanceof S) {
               var1.c(var6 + "# " + var14 + "  +");
               this.a(var1, var2 + 1, (S)var8, var4, var5);
            } else {
               var1.b(var6 + R.e(var4, 64));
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
      return new aA<>(this, null).cf();
   }

   @Override
   public ag<T> c(long[] var1, long[] var2) {
      if (var1.length == this.gB && var2.length == this.gB) {
         aC var3 = new aC<>(this, null);
         var3.f(var1, var2);
         return var3;
      } else {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.gB);
      }
   }

   @Override
   public List<t<T>> e(long[] var1, long[] var2) {
      return this.a(var1, var2, Integer.MAX_VALUE, null, z1.aE());
   }

   @Override
   public <R> List<R> a(long[] var1, long[] var2, int var3, y var4, z1<T, R> var5) {
      if (var1.length != this.gB || var2.length != this.gB) {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.gB);
      } else if (this.cv() == null) {
         return new ArrayList<>();
      } else {
         aI var6 = new aI(null, var5, () -> new t<>(new long[this.gB], null));
         U var7 = new U<>(this.gB, var6);
         return var7.a(this.cv(), var1, var2, var3);
      }
   }

   @Override
   public int bn() {
      return this.gB;
   }

   @Override
   public int bo() {
      return 64;
   }

   @Override
   public af<T> b(int var1, long... var2) {
      return new aF<>(this).a(var1, n.ae, var2);
   }

   @Override
   public af<T> a(int var1, k var2, y var3, long... var4) {
      return new aF<>(this).a(var1, var2, var4);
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
      aC var6 = new aC<>(this, var5);
      ab var7 = new ab<>(var6, this, (k)var3, var5);
      var7.a(var1, var4);
      return var7;
   }

   @Override
   public void clear() {
      this.gD = null;
      this.gC.set(0);
   }

   void bd(int var1) {
      this.gC.addAndGet(-var1);
   }

   static long a(long var0, long var2, long var4) {
      long var6 = var0 | ~var4;
      return ++var6 & var4 | var2;
   }
}
