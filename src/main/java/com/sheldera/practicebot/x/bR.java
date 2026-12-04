package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;

public class bR<T> implements ac<T> {
   public static final boolean iz = true;
   static final boolean iA = true;
   public static final int iB = 50;
   static final int iC = 64;
   private static final int iD = Integer.MAX_VALUE;
   private final int iE;
   private int iF = 0;
   private aY iG = null;
   private final Q<aY> iH;
   private final P<Object> iI;
   private final O iJ;

   aY dd() {
      return this.iG;
   }

   public bR(int var1) {
      this.iE = var1;
      this.iH = Q.c(aY::cM);
      this.iI = P.aX();
      this.iJ = O.aW();
      aq.e1();
   }

   public bR(ah var1) {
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
      return this.dd() == null ? new D(64) : this.a(0, this.dd(), new D(64));
   }

   private D a(int var1, aY var2, D var3) {
      var3.dF++;
      if (var2.bE()) {
         var3.dG++;
      }

      var3.dN[var2.bL()]++;
      var3.dO[var1]++;
      int var4 = var2.bG();
      var3.dP[32 - Integer.numberOfLeadingZeros(var4)]++;
      var1 += var2.bL();
      var3.dL += var1;

      for (Object var8 : var2.bO()) {
         if (var8 instanceof aY) {
            this.a(var1 + 1, (aY)var8, var3);
         } else if (var8 != null) {
            var3.dM[var1]++;
         }
      }

      byte var10 = 4;
      var3.dK = var3.dK + aq.i(31);
      int var11 = var2.bG();
      var3.dK = var3.dK + (16 + aq.i(aX.n(var2.cQ())));
      var3.dK = var3.dK + (var2.bO() != null ? 16 + aq.i(var2.bO().length * 4) : 0L);
      if (var11 == 1 && var2 != this.dd() && this.iF > 1) {
         System.err.println("WARNING: found lonely node...");
      }

      if (var11 == 0 && var2 != this.dd()) {
         System.err.println("WARNING: found ZOMBIE node...");
      }

      if (this.iE <= 31 && var2.bG() > 1L << this.iE) {
         System.err.println("WARNING: Over-populated node found: ec=" + var2.bG());
      }

      int var12 = var2.e(var2.bG(), this.iE);
      var12 = aX.s(var12);
      if (var12 < var2.cQ().length) {
         System.err.println("Array too large: " + var2.cQ().length + " - " + var12 + " = " + (var2.cQ().length - var12) + " # baS1=" + var12);
      }

      var3.dJ += var11;
      return var3;
   }

   @Override
   public T a(long[] var1, T var2) {
      Object var3 = var2 == null ? aq.h0 : var2;
      if (this.dd() == null) {
         this.h(var1, var3);
         return null;
      } else {
         Object var4 = this.dd();

         while (var4 instanceof aY) {
            aY var5 = (aY)var4;
            var4 = var5.a(var1, var3, this);
         }

         return (T)var4;
      }
   }

   private void h(long[] var1, Object var2) {
      this.iG = aY.b(this.iE, 0, 63, this);
      long var3 = aq.a(var1, this.iG.bM());
      this.iG.a(var3, -1, var1, var2, this);
      this.cw();
   }

   @Override
   public boolean c(long... var1) {
      Object var2 = this.dd();

      while (var2 instanceof aY) {
         aY var3 = (aY)var2;
         var2 = var3.a(var1, true, null, null, null, this);
      }

      return var2 != null;
   }

   @Override
   public T d(long... var1) {
      Object var2 = this.dd();

      while (var2 instanceof aY) {
         aY var3 = (aY)var2;
         var2 = var3.a(var1, true, null, null, null, this);
      }

      return (T)(var2 == aq.h0 ? null : var2);
   }

   @Override
   public T e(long... var1) {
      Object var2 = this.dd();
      aY var3 = null;

      while (var2 instanceof aY) {
         aY var4 = (aY)var2;
         var2 = var4.a(var1, false, var3, null, null, this);
         var3 = var4;
      }

      return (T)var2;
   }

   @Override
   public T d(long[] var1, long[] var2) {
      aY[] var3 = new aY[64];
      int var4 = 0;
      Object var5 = this.dd();
      aY var6 = null;
      int[] var7 = new int[]{Integer.MAX_VALUE};

      while (var5 instanceof aY) {
         aY var8 = (aY)var5;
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

               while (var5 instanceof aY) {
                  aY var9 = (aY)var5;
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
   public T c(long[] var1, T var2) {
      Object var3 = this.d(var1);
      return (T)(var3 == null ? var2 : var3);
   }

   @Override
   public T d(long[] var1, T var2) {
      if (this.dd() == null) {
         this.h(var1, aq.j(var2));
         return null;
      } else {
         Object var3 = this.d(var1);
         if (var3 == null) {
            this.a(var1, (T)var2);
         }

         return (T)var3;
      }
   }

   @Override
   public boolean e(long[] var1, T var2) {
      boolean[] var3 = new boolean[1];
      this.a(var1, (var2x, var3x) -> (T)((var3[0] = Objects.equals(var3x, var2)) ? null : var3x));
      return var3[0];
   }

   @Override
   public boolean a(long[] var1, T var2, T var3) {
      if (this.dd() == null) {
         return false;
      } else {
         Object var4 = this.dd();

         while (var4 instanceof aY) {
            aY var5 = (aY)var4;
            var4 = var5.a(var1, true, null, null, null, this);
         }

         if (var4 != null && Objects.equals(var4, var2)) {
            this.a(var1, (T)var3);
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public T f(long[] var1, T var2) {
      if (this.dd() == null) {
         return null;
      } else {
         Object var3 = this.dd();

         while (var3 instanceof aY) {
            aY var4 = (aY)var3;
            var3 = var4.a(var1, true, null, null, null, this);
         }

         if (var3 != null) {
            this.a(var1, (T)var2);
            return aq.k(var3);
         } else {
            return null;
         }
      }
   }

   @Override
   public T a(long[] var1, Function<long[], ? extends T> var2) {
      if (this.dd() == null) {
         Object var5 = var2.apply(var1);
         if (var5 != null) {
            this.h(var1, aq.j(var5));
         }

         return (T)var5;
      } else {
         Object var3 = this.d(var1);
         if (var3 == null) {
            Object var4 = var2.apply(var1);
            if (var4 != null) {
               this.a(var1, (T)var4);
            }

            return (T)var4;
         } else {
            return (T)var3;
         }
      }
   }

   @Override
   public T a(long[] var1, BiFunction<long[], ? super T, ? extends T> var2) {
      if (this.dd() == null) {
         return null;
      } else {
         Object var3 = this.dd();
         aY var4 = null;

         while (var3 instanceof aY) {
            aY var5 = (aY)var3;
            var3 = var5.a(var1, false, var4, this, var2);
            var4 = var5;
         }

         return (T)var3;
      }
   }

   @Override
   public T b(long[] var1, BiFunction<long[], ? super T, ? extends T> var2) {
      if (this.dd() == null) {
         Object var6 = var2.apply(var1, null);
         if (var6 != null) {
            this.h(var1, aq.j(var6));
         }

         return (T)var6;
      } else {
         Object var3 = this.dd();
         aY var4 = null;

         while (var3 instanceof aY) {
            aY var5 = (aY)var3;
            var3 = var5.a(var1, true, var4, this, var2);
            var4 = var5;
         }

         return (T)var3;
      }
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + " AHC/LHC=" + 2.0 + " AHC-on=" + true + " HCI-on=" + true + " NtLimit=NT_DISABLED DEBUG=" + false;
   }

   @Override
   public String bl() {
      K var1 = new K();
      if (this.dd() != null) {
         this.a(var1, this.dd(), new long[this.iE]);
      }

      return var1.toString();
   }

   private void a(K var1, aY var2, long[] var3) {
      for (int var4 = 0; var4 < 1L << this.iE; var4++) {
         Object var5 = var2.b(var4, var3);
         if (var5 != null) {
            if (var5 instanceof aY) {
               this.a(var1, (aY)var5, var3);
            } else {
               var1.b(aX.e(var3, 64));
               var1.c("  v=" + var5);
            }
         }
      }
   }

   @Override
   public String u() {
      K var1 = new K();
      if (this.dd() != null) {
         this.a(var1, 0, this.dd(), new long[this.iE], true);
      }

      return var1.toString();
   }

   private void a(K var1, int var2, aY var3, long[] var4, boolean var5) {
      String var6 = "*";

      for (int var7 = 0; var7 < var2; var7++) {
         var6 = var6 + "-";
      }

      var1.b(var6 + "il=" + var3.bL() + " pl=" + var3.bM() + " ec=" + var3.bG() + " inf=[");
      if (var3.bL() > 0) {
         long var11 = -1L << var3.bL();
         var11 = ~var11;
         var11 <<= var3.bM() + 1;

         for (int var9 = 0; var9 < this.iE; var9++) {
            var1.b(aX.i(var4[var9] & var11) + ",");
         }
      }

      var2 += var3.bL();
      var1.c("]  " + var3);

      for (int var14 = 0; var14 < 1L << this.iE; var14++) {
         Object var8 = var3.b(var14, var4);
         if (var8 != null) {
            if (var8 instanceof aY) {
               var1.c(var6 + "# " + var14 + "  +");
               this.a(var1, var2 + 1, (aY)var8, var4, var5);
            } else {
               var1.b(var6 + aX.e(var4, 64));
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
      return new bF<>(this, null).cV();
   }

   @Override
   public ag<T> c(long[] var1, long[] var2) {
      if (var1.length == this.iE && var2.length == this.iE) {
         bK var3 = new bK<>(this, null);
         var3.f(var1, var2);
         return var3;
      } else {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.iE);
      }
   }

   @Override
   public ag<T> a(long[] var1, long[] var2, y var3) {
      if (var1.length == this.iE && var2.length == this.iE) {
         bK var4 = new bK<>(this, var3);
         var4.f(var1, var2);
         return var4;
      } else {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.iE);
      }
   }

   @Override
   public List<t<T>> e(long[] var1, long[] var2) {
      return this.a(var1, var2, Integer.MAX_VALUE, null, z1.aE());
   }

   @Override
   public <R> List<R> a(long[] var1, long[] var2, int var3, y var4, z1<T, R> var5) {
      if (var1.length != this.iE || var2.length != this.iE) {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.iE);
      } else if (this.dd() == null) {
         return new ArrayList<>();
      } else {
         bN var6 = new bN(null, var5, () -> new t<>(new long[this.iE], null));
         bA var7 = new bA<>(this.iE, var6);
         return var7.a(this.dd(), var1, var2, var3);
      }
   }

   @Override
   public int bn() {
      return this.iE;
   }

   @Override
   public int bo() {
      return 64;
   }

   @Override
   public af<T> b(int var1, long... var2) {
      return new bH<>(this, var1, var2, n.ae);
   }

   @Override
   public af<T> a(int var1, k var2, y var3, long... var4) {
      return new bH<>(this, var1, var4, var2);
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
      bK var6 = new bK<>(this, var5);
      ab var7 = new ab<>(var6, this, (k)var3, var5);
      var7.a(var1, var4);
      return var7;
   }

   @Override
   public void clear() {
      this.iG = null;
      this.iF = 0;
   }

   static long a(long var0, long var2, long var4) {
      long var6 = var0 | ~var4;
      return ++var6 & var4 | var2;
   }

   Q<aY> de() {
      return this.iH;
   }

   P<Object> df() {
      return this.iI;
   }

   O dg() {
      return this.iJ;
   }
}
