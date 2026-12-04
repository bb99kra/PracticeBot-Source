package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;

public class dh<T> implements ac<T> {
   public static final boolean lV = true;
   static final int lW = 64;
   private static final int lX = Integer.MAX_VALUE;
   private final int lY;
   private final int lZ;
   private final int ma;
   private int iF = 0;
   private cF mb = null;
   private final Q<cF> mc;
   private final Q<di> md;
   private final O me;
   private final dm mf;

   cF dT() {
      return this.mb;
   }

   public dh(int var1) {
      this.ma = var1;
      this.mc = Q.c(cF::new);
      this.md = Q.c(di::new);
      this.me = O.aW();
      this.mf = dm.ea();
      aq.e1();
      switch (this.ma) {
         case 1:
            this.lY = 2;
            this.lZ = 2;
            break;
         case 2:
            this.lY = 4;
            this.lZ = 2;
            break;
         case 3:
            this.lY = 8;
            this.lZ = 2;
            break;
         case 4:
            this.lY = 16;
            this.lZ = 2;
            break;
         case 5:
            this.lY = 16;
            this.lZ = 3;
            break;
         case 6:
            this.lY = 16;
            this.lZ = 5;
            break;
         case 7:
            this.lY = 16;
            this.lZ = 9;
            break;
         case 8:
            this.lY = 16;
            this.lZ = 17;
            break;
         case 9:
            this.lY = 32;
            this.lZ = 17;
            break;
         case 10:
            this.lY = 32;
            this.lZ = 33;
            break;
         case 11:
            this.lY = 32;
            this.lZ = 65;
            break;
         case 12:
            this.lY = 64;
            this.lZ = 65;
            break;
         default:
            this.lY = 100;
            this.lZ = 100;
      }
   }

   public dh(ah var1) {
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
      return this.dT() == null ? new D(64) : this.a(0, this.dT(), new D(64));
   }

   private D a(int var1, cF var2, D var3) {
      var3.dF++;
      var3.dN[var2.bL()]++;
      var3.dO[var1]++;
      int var4 = var2.bG();
      var3.dP[32 - Integer.numberOfLeadingZeros(var4)]++;
      var1 += var2.bL();
      var3.dL += var1;
      ArrayList var5 = new ArrayList();
      var2.a(var3, var5);

      for (cG var7 : var5) {
         if (var7.ag() instanceof cF) {
            cF var8 = (cF)var7.ag();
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
      if (var11 == 1 && var2 != this.dT() && this.iF > 1) {
         System.err.println("WARNING: found lonely node...");
      }

      if (var11 == 0 && var2 != this.dT()) {
         System.err.println("WARNING: found ZOMBIE node...");
      }

      if (this.ma <= 31 && var2.bG() > 1L << this.ma) {
         System.err.println("WARNING: Over-populated node found: ec=" + var2.bG());
      }

      var3.dJ += var11;
      return var3;
   }

   @Override
   public T a(long[] var1, T var2) {
      Object var3 = aq.j(var2);
      if (this.dT() == null) {
         this.h(var1, var3);
         return null;
      } else {
         Object var4 = this.dT();

         while (var4 instanceof cF) {
            cF var5 = (cF)var4;
            var4 = var5.a(var1, var3, this);
         }

         return (T)var4;
      }
   }

   private void h(long[] var1, Object var2) {
      this.mb = cF.b(this.ma, 0, 63, this);
      long var3 = aq.a(var1, this.mb.bM());
      this.mb.b(var3, var1, var2, this);
      this.cw();
   }

   @Override
   public boolean c(long... var1) {
      Object var2 = this.dT();

      while (var2 instanceof cF) {
         cF var3 = (cF)var2;
         var2 = var3.a(var1, true, null, null, this);
      }

      return var2 != null;
   }

   @Override
   public T d(long... var1) {
      Object var2 = this.dT();

      while (var2 instanceof cF) {
         cF var3 = (cF)var2;
         var2 = var3.a(var1, true, null, null, this);
      }

      return (T)(var2 == aq.h0 ? null : var2);
   }

   @Override
   public T e(long... var1) {
      Object var2 = this.dT();
      cF var3 = null;

      while (var2 instanceof cF) {
         cF var4 = (cF)var2;
         var2 = var4.a(var1, false, var3, null, this);
         var3 = var4;
      }

      return (T)var2;
   }

   @Override
   public T d(long[] var1, long[] var2) {
      cF[] var3 = new cF[64];
      int var4 = 0;
      Object var5 = this.dT();
      cF var6 = null;
      di var7 = this.md.get().u(var2);

      while (var5 instanceof cF) {
         cF var8 = (cF)var5;
         var3[var4++] = var8;
         var5 = var8.a(var1, false, var6, var7, this);
         var6 = var8;
      }

      Object var11 = var5 == aq.h0 ? null : var5;
      if (var7.mh != Integer.MAX_VALUE) {
         if (var3[var4 - 1].bG() == 0 && var4 > 1) {
            var4--;
         }

         while (var4 > 0) {
            if (var3[--var4].bM() + 1 >= var7.mh) {
               var5 = var3[var4];

               while (var5 instanceof cF) {
                  cF var9 = (cF)var5;
                  var5 = var9.a(var2, var11, this);
               }

               var7.mh = Integer.MAX_VALUE;
               break;
            }
         }
      }

      this.md.p(var7);
      return (T)var11;
   }

   @Override
   public T c(long[] var1, T var2) {
      Object var3 = this.d(var1);
      return (T)(var3 == null ? var2 : var3);
   }

   @Override
   public T d(long[] var1, T var2) {
      if (this.dT() == null) {
         this.h(var1, aq.j(var2));
         return null;
      } else {
         Object var3 = this.dT();

         do {
            cF var4 = (cF)var3;
            long var5 = aq.a(var1, var4.bM());
            cG var7 = var4.h(var5, var1);
            if (var7 == null) {
               this.cw();
               var4.b(var5, var1, aq.j(var2), this);
               return null;
            }

            var3 = var7.ag();
         } while (var3 instanceof cF);

         return aq.k(var3);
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
      if (this.dT() == null) {
         return false;
      } else {
         Object var4 = this.dT();

         cG var8;
         do {
            cF var5 = (cF)var4;
            long var6 = aq.a(var1, var5.bM());
            var8 = var5.h(var6, var1);
            if (var8 == null) {
               return false;
            }

            var4 = var8.ag();
         } while (var4 instanceof cF);

         if (Objects.equals(aq.j(var2), var4)) {
            var8.c(aq.j(var3));
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public T f(long[] var1, T var2) {
      if (this.dT() == null) {
         return null;
      } else {
         Object var3 = this.dT();

         cG var7;
         do {
            cF var4 = (cF)var3;
            long var5 = aq.a(var1, var4.bM());
            var7 = var4.h(var5, var1);
            if (var7 == null) {
               return null;
            }

            var3 = var7.ag();
         } while (var3 instanceof cF);

         var7.c(aq.j(var2));
         return aq.k(var3);
      }
   }

   @Override
   public T a(long[] var1, Function<long[], ? extends T> var2) {
      if (this.dT() == null) {
         Object var9 = var2.apply(var1);
         if (var9 != null) {
            this.h(var1, aq.j(var9));
         }

         return (T)var9;
      } else {
         Object var3 = this.dT();

         do {
            cF var4 = (cF)var3;
            long var5 = aq.a(var1, var4.bM());
            cG var7 = var4.h(var5, var1);
            if (var7 == null) {
               Object var8 = var2.apply(var1);
               if (var8 != null) {
                  this.cw();
                  var4.b(var5, var1, aq.j(var8), this);
               }

               return (T)var8;
            }

            var3 = var7.ag();
         } while (var3 instanceof cF);

         return aq.k(var3);
      }
   }

   @Override
   public T a(long[] var1, BiFunction<long[], ? super T, ? extends T> var2) {
      if (this.dT() == null) {
         return null;
      } else {
         Object var3 = this.dT();
         cF var4 = null;

         while (var3 instanceof cF) {
            cF var5 = (cF)var3;
            long var6 = aq.a(var1, var5.bM());
            var3 = var5.a(var6, var1, var4, this, false, var2);
            var4 = var5;
         }

         return (T)var3;
      }
   }

   @Override
   public T b(long[] var1, BiFunction<long[], ? super T, ? extends T> var2) {
      if (this.dT() == null) {
         Object var8 = var2.apply(var1, null);
         if (var8 != null) {
            this.h(var1, aq.j(var8));
         }

         return (T)var8;
      } else {
         Object var3 = this.dT();
         cF var4 = null;

         while (var3 instanceof cF) {
            cF var5 = (cF)var3;
            long var6 = aq.a(var1, var5.bM());
            var3 = var5.a(var6, var1, var4, this, true, var2);
            var4 = var5;
         }

         return (T)var3;
      }
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + " HCI-on=" + true + " BstSize=" + this.lZ + "/" + this.lY + " DEBUG=" + false;
   }

   @Override
   public String bl() {
      K var1 = new K();
      if (this.dT() != null) {
         this.a(var1, this.dT());
      }

      return var1.toString();
   }

   private void a(K var1, cF var2) {
      dj var3 = var2.dF();

      while (var3.dX()) {
         cG var4 = var3.dY();
         if (var4.ag() instanceof cF) {
            this.a(var1, (cF)var4.ag());
         } else {
            var1.b(cE.e(var4.af(), 64));
            var1.c("  v=" + var4.ag());
         }
      }
   }

   @Override
   public String u() {
      K var1 = new K();
      if (this.dT() != null) {
         this.a(var1, 0, this.dT(), new long[this.ma], true);
      }

      return var1.toString();
   }

   private void a(K var1, int var2, cF var3, long[] var4, boolean var5) {
      String var6 = "*";

      for (int var7 = 0; var7 < var2; var7++) {
         var6 = var6 + "-";
      }

      var1.b(var6 + "il=" + var3.bL() + " pl=" + var3.bM() + " ec=" + var3.bG() + " inf=[");
      if (var3.bL() > 0) {
         long var11 = -1L << var3.bL();
         var11 = ~var11;
         var11 <<= var3.bM() + 1;

         for (int var9 = 0; var9 < this.ma; var9++) {
            var1.b(cE.i(var4[var9] & var11) + ",");
         }
      }

      var2 += var3.bL();
      var1.c("]  " + var3);
      dj var14 = var3.dF();

      while (var14.dX()) {
         cG var8 = var14.dY();
         if (var8.ag() instanceof cF) {
            var1.c(var6 + "# " + var8.an() + "  +");
            this.a(var1, var2 + 1, (cF)var8.ag(), var8.af(), var5);
         } else {
            var1.b(var6 + cE.e(var8.af(), 64));
            var1.b("  hcPos=" + var8.an());
            if (var5) {
               var1.b("  v=" + var8.ag());
            }

            var1.c("");
         }
      }
   }

   @Override
   public ad<T> bm() {
      return new cP<>(this, null).dM();
   }

   @Override
   public ag<T> c(long[] var1, long[] var2) {
      if (var1.length == this.ma && var2.length == this.ma) {
         cU var3 = new cU<>(this, null);
         var3.f(var1, var2);
         return var3;
      } else {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.ma);
      }
   }

   @Override
   public ag<T> a(long[] var1, long[] var2, y var3) {
      if (var1.length == this.ma && var2.length == this.ma) {
         cU var4 = new cU<>(this, var3);
         var4.f(var1, var2);
         return var4;
      } else {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.ma);
      }
   }

   @Override
   public List<t<T>> e(long[] var1, long[] var2) {
      return this.a(var1, var2, Integer.MAX_VALUE, null, z1.aE());
   }

   @Override
   public <R> List<R> a(long[] var1, long[] var2, int var3, y var4, z1<T, R> var5) {
      if (var1.length != this.ma || var2.length != this.ma) {
         throw new IllegalArgumentException("Invalid number of arguments: " + var1.length + " / " + var2.length + "  DIM=" + this.ma);
      } else if (this.dT() == null) {
         return new ArrayList<>();
      } else {
         if (var4 == null) {
            aa var6 = new aa();
            var6.b(var1, var2);
            var4 = var6;
         }

         dd var8 = new dd((y)var4, var5, () -> new t<>(new long[this.ma], null));
         cK var7 = new cK<>(var8);
         return var7.a(this.dT(), var1, var2, var3);
      }
   }

   @Override
   public int bn() {
      return this.ma;
   }

   @Override
   public int bo() {
      return 64;
   }

   @Override
   public af<T> b(int var1, long... var2) {
      return new cW<>(this).a(var1, n.ae, var2);
   }

   @Override
   public af<T> a(int var1, k var2, y var3, long... var4) {
      return new cR<>(this, var1, var4, var2);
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
      cU var6 = new cU<>(this, var5);
      ab var7 = new ab<>(var6, this, (k)var3, var5);
      var7.a(var1, var4);
      return var7;
   }

   @Override
   public void clear() {
      this.mb = null;
      this.iF = 0;
   }

   Q<cF> de() {
      return this.mc;
   }

   public O dg() {
      return this.me;
   }

   public dm dU() {
      return this.mf;
   }
}
