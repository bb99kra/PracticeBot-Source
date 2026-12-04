package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public final class es<T> implements ac<T> {
   static final boolean pO = true;
   static final int pP = 64;
   private final int pQ;
   private final AtomicInteger pR = new AtomicInteger();
   private final AtomicInteger pS = new AtomicInteger();
   static final int pT = -1;
   private eo<T> pU = new ep<>(this);
   final long[] pV;
   private final long[] pW;
   private ec<T> pX = null;

   ec<T> fG() {
      return this.pX;
   }

   void e(ec<T> var1) {
      this.pX = var1;
   }

   public es(int var1) {
      this.pQ = var1;
      this.pV = new long[this.pQ];
      Arrays.fill(this.pV, Long.MIN_VALUE);
      this.pW = new long[this.pQ];
      Arrays.fill(this.pW, Long.MAX_VALUE);
      aq.e1();
   }

   public es(ah var1) {
      this.pQ = var1.bq();
      this.pV = new long[this.pQ];
      this.pW = new long[this.pQ];
      Arrays.fill(this.pW, Long.MAX_VALUE);
      Arrays.fill(this.pV, Long.MIN_VALUE);
      aq.e1();
   }

   void fH() {
      this.pS.incrementAndGet();
   }

   void fI() {
      this.pS.decrementAndGet();
   }

   void cw() {
      this.pR.incrementAndGet();
   }

   void cx() {
      this.pR.decrementAndGet();
   }

   @Override
   public int size() {
      return this.pR.get();
   }

   @Override
   public D bk() {
      return this.fG() == null ? new D(64) : this.a(0, this.fG(), new D(64));
   }

   private D a(int var1, ec<T> var2, D var3) {
      var3.dF++;
      if (var2.eW()) {
         var3.dG++;
      }

      if (var2.eX()) {
         var3.dH++;
      }

      if (var2.fa()) {
         var3.dI++;
      }

      var3.dN[var2.bL()]++;
      var3.dO[var1]++;
      int var4 = var2.fc() + var2.fe();
      var3.dP[32 - Integer.numberOfLeadingZeros(var4)]++;
      var1 += var2.bL();
      var3.dL += var1;
      if (var2.fi() != null) {
         for (ec var8 : var2.fi()) {
            if (var8 != null) {
               this.a(var1 + 1, var8, var3);
            }
         }
      } else if (var2.fg() != null) {
         wJ var10 = var2.fg().Sg();

         while (var10.hasNext()) {
            et var11 = (et)var10.next();
            if (var11.oy != null) {
               this.a(var1 + 1, var11.oy, var3);
            }
         }
      }

      var3.dM[var1] = var3.dM[var1] + var2.fc();
      return var3;
   }

   @Override
   public T a(long[] var1, T var2) {
      return this.pU.a(var1, (T)var2);
   }

   void h(long[] var1, T var2) {
      this.pX = this.pU.a(this, 0, 63, 1);
      long var3 = aq.a(var1, this.pX.bM());
      this.pX.i(var3, var1, (T)var2);
      this.cw();
   }

   @Override
   public boolean c(long... var1) {
      return this.fG() == null ? false : this.a(var1, this.fG());
   }

   private boolean a(long[] var1, ec<T> var2) {
      if (var2.bL() > 0) {
         long var3 = ~(-1L << var2.bL());
         int var5 = var2.bM() + 1;
         var3 = var5 == 64 ? 0L : var3 << var5;

         for (int var6 = 0; var6 < var1.length; var6++) {
            if (((var1[var6] ^ var2.t0(var6)) & var3) != 0L) {
               return false;
            }
         }
      }

      long var8 = aq.a(var1, var2.bM());
      if (var2.fa()) {
         et var10 = var2.t(var8);
         if (var10 == null) {
            return false;
         } else {
            return var10.oy != null ? this.a(var1, var10.oy) : var2.ag(var10.ae(), var1);
         }
      } else {
         ec var9 = var2.i(var8, this.pQ);
         if (var9 != null) {
            return this.a(var1, var9);
         } else {
            int var11 = var2.m(var8, this.pQ);
            return var11 >= 0 ? var2.e(var11, var8, var1) : false;
         }
      }
   }

   @Override
   public T d(long... var1) {
      return this.fG() == null ? null : this.b(var1, this.fG());
   }

   private T b(long[] var1, ec<T> var2) {
      if (var2.bL() > 0) {
         long var3 = (1L << var2.bL()) - 1L;
         int var5 = var2.bM() + 1;
         var3 = var5 == 64 ? 0L : var3 << var5;

         for (int var6 = 0; var6 < var1.length; var6++) {
            if (((var1[var6] ^ var2.t0(var6)) & var3) != 0L) {
               return null;
            }
         }
      }

      long var8 = aq.a(var1, var2.bM());
      ec var9 = var2.i(var8, this.pQ);
      if (var9 != null) {
         return this.b(var1, var9);
      } else {
         int var10 = var2.m(var8, this.pQ);
         return (T)(var10 >= 0 && var2.e(var10, var8, var1) ? var2.b(var10, var8, this.pQ) : null);
      }
   }

   @Override
   public T e(long... var1) {
      return this.pU.e(var1);
   }

   int b(long[] var1, long[] var2, ec<T> var3) {
      if (var3.bL() == 0) {
         return 0;
      } else {
         long var4 = (1L << var3.bL()) - 1L;
         int var6 = var3.bM() + 1;
         var4 = var6 == 64 ? 0L : var4 << var6;
         return aq.a(var1, var2, var4);
      }
   }

   long b(ec<T> var1, int var2) {
      long var3 = 0L;

      for (int var5 = 0; var5 < this.pQ; var5++) {
         var3 <<= 1;
         var3 |= var1.q(var5, var2);
      }

      return var3;
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + " HCI-on=" + true + " DEBUG=" + false;
   }

   @Override
   public String bl() {
      K var1 = new K();
      if (this.fG() != null) {
         this.a(var1, this.fG(), new long[this.pQ]);
      }

      return var1.toString();
   }

   private void a(K var1, ec<T> var2, long[] var3) {
      var2.ae(var3);

      for (int var4 = 0; var4 < 1L << this.pQ; var4++) {
         aq.a(var4, var2.bM(), var3);
         ec var5 = var2.i(var4, this.pQ);
         if (var5 != null) {
            this.a(var1, var5, var3);
         }

         if (var2.n(var4, this.pQ)) {
            var2.i(var4, var3);
            var1.b(eb.e(var3, 64));
            var1.c("  v=" + var2.l(var4, this.pQ));
         }
      }
   }

   @Override
   public String u() {
      K var1 = new K();
      if (this.fG() != null) {
         this.a(var1, 0, this.fG(), new long[this.pQ], true);
      }

      return var1.toString();
   }

   private void a(K var1, int var2, ec<T> var3, long[] var4, boolean var5) {
      String var6 = "*";

      for (int var7 = 0; var7 < var2; var7++) {
         var6 = var6 + "-";
      }

      var1.b(var6 + "il=" + var3.bL() + " io=" + (var3.bM() + 1) + " sc=" + var3.fe() + " pc=" + var3.fc() + " inf=[");
      var3.ae(var4);
      if (var3.bL() > 0) {
         long[] var10 = new long[this.pQ];
         var3.ae(var10);
         var1.b(eb.e(var10, 64));
         var2 += var3.bL();
      }

      var1.c("]");

      for (int var11 = 0; var11 < 1L << this.pQ; var11++) {
         aq.a(var11, var3.bM(), var4);
         ec var8 = var3.i(var11, this.pQ);
         if (var8 != null) {
            var1.c(var6 + "# " + var11 + "  +");
            this.a(var1, var2 + 1, var8, var4, var5);
         }

         if (var3.n(var11, this.pQ)) {
            Object var9 = var3.i(var11, var4);
            var1.b(var6 + eb.e(var4, 64));
            if (var5) {
               var1.b("  v=" + var9);
            }

            var1.c("");
         }
      }
   }

   @Override
   public ad<T> bm() {
      return new ek<>(this, null).fA();
   }

   @Override
   public ag<T> c(long[] var1, long[] var2) {
      if (var1.length == this.pQ && var2.length == this.pQ) {
         em var3 = new em<>(this, null);
         var3.f(var1, var2);
         return var3;
      } else {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.pQ);
      }
   }

   @Override
   public List<t<T>> e(long[] var1, long[] var2) {
      return this.a(var1, var2, Integer.MAX_VALUE, null, z1.aE());
   }

   @Override
   public <R> List<R> a(long[] var1, long[] var2, int var3, y var4, z1<T, R> var5) {
      if (var1.length != this.pQ || var2.length != this.pQ) {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.pQ);
      } else {
         return this.fG() == null ? new ArrayList<>() : ef.a(this.pX, var1, var2, this.pQ, var3, var4, var5);
      }
   }

   static final <T> boolean a(ec<T> var0, long[] var1, long[] var2, long[] var3) {
      int var4 = var0.bL();
      if (var4 > 0) {
         int var5 = var0.bM();
         long var6 = -1L << var5 + var4;
         var6 <<= 1;
         long var8 = -1L << var5 + 1;

         for (int var10 = 0; var10 < var1.length; var10++) {
            long var11 = var0.t0(var10);
            var1[var10] = var1[var10] & var6 | var11;
            if (var1[var10] > var3[var10] || var1[var10] < (var2[var10] & var8)) {
               return false;
            }
         }
      }

      return true;
   }

   @Override
   public int bn() {
      return this.pQ;
   }

   @Override
   public int bo() {
      return 64;
   }

   @Override
   public af<T> b(int var1, long... var2) {
      return new eq<>(this).a(var1, n.ae, var2);
   }

   @Override
   public af<T> a(int var1, k var2, y var3, long... var4) {
      return new eq<>(this).a(var1, var2, var4);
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
      em var6 = new em<>(this, var5);
      ab var7 = new ab<>(var6, this, (k)var3, var5);
      var7.a(var1, var4);
      return var7;
   }

   @Override
   public T d(long[] var1, long[] var2) {
      return this.pU.d(var1, var2);
   }

   @Override
   public void clear() {
      this.pX = null;
      this.pR.set(0);
      this.pS.set(0);
   }

   void r(int var1, int var2) {
      this.pR.addAndGet(-var1);
      this.pS.addAndGet(-var2);
   }

   static long a(long var0, long var2, long var4) {
      long var6 = var0 | ~var4;
      return ++var6 & var4 | var2;
   }
}
