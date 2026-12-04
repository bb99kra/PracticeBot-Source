package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;

public class aE<T> implements af<T> {
   private final int fR;
   private int fS;
   private aM<T> fF;
   private k fT;
   private final ArrayList<v<T>> fU = new ArrayList<>();
   private int fV = 0;
   private int db = -1;
   private final long[] fW;
   private final long[] fX;
   private final aC<T> fY;
   private final z fZ;

   public aE(aM<T> var1) {
      this.fR = var1.bn();
      this.fW = new long[this.fR];
      this.fX = new long[this.fR];
      this.fF = var1;
      this.fZ = new z();
      this.fY = new aC<>(var1, this.fZ);
   }

   @Override
   public long[] ai() {
      return this.cn().ae();
   }

   @Override
   public T ak() {
      return this.cn().ag();
   }

   public v<T> cm() {
      return new v<>(this.cn());
   }

   public v<T> cn() {
      if (this.db >= this.fV) {
         throw new NoSuchElementException();
      } else {
         return this.fU.get(this.db++);
      }
   }

   @Override
   public boolean hasNext() {
      return this.db < this.fV;
   }

   @Override
   public T next() {
      return this.ak();
   }

   @Override
   public af<T> a(int var1, k var2, long... var3) {
      this.fT = var2 == null ? this.fT : var2;
      this.fS = var1;
      this.co();
      if (var1 > 0) {
         this.l(var3, var1);
      }

      this.db = 0;
      return this;
   }

   private void t(long[] var1, long[] var2) {
      this.a(var1, this.fF.cv(), var2);
   }

   private long[] a(long[] var1, S var2, long[] var3) {
      Object var4 = var2.a(var1, true, null, null, null, this.fF);
      if (var4 == null) {
         return this.a(var3, var1, var2);
      } else if (var4 instanceof S) {
         return this.a(var1, (S)var4, var3);
      } else if (this.fS == 1) {
         System.arraycopy(var1, 0, var3, 0, var1.length);
         return var3;
      } else {
         return this.a(var3, var1, var2);
      }
   }

   private long[] a(long[] var1, long[] var2, S var3) {
      long var4 = -1L << var3.bM() + 1;

      for (int var6 = 0; var6 < this.fR; var6++) {
         var1[var6] = var2[var6] & var4;
      }

      T var8 = new T(this.fR, var1);
      t var7 = new t(var1, null);
      var8.b(var3, null);

      while (var8.i(var7)) {
         if (!var7.ba()) {
            if (this.fS <= 1 || !Arrays.equals(var2, var7.ae())) {
               return var1;
            }
         } else {
            var8.b((S)var7.az(), null);
         }
      }

      throw new IllegalStateException();
   }

   private void l(long[] var1, int var2) {
      if (var2 == 1 && this.fF.c(var1)) {
         this.a(new t<>(var1, this.fF.d(var1)), var1);
      } else if (this.fF.size() <= var2) {
         ad var6 = this.fF.bm();

         while (var6.hasNext()) {
            t var7 = var6.bh();
            this.a(var7, var1);
         }

         this.cp();
      } else {
         long[] var3 = new long[this.fR];
         this.t(var1, var3);
         double var4 = this.fT.a(var1, var3);

         while (!this.a(var4, var2, var1)) {
            var4 *= 10.0;
         }
      }
   }

   private final boolean a(double var1, int var3, long[] var4) {
      double var5 = this.fR * var1 / 2.2517998E15F;
      byte var7 = 10;
      this.co();
      this.fZ.a(var4, this.fT, var1);
      this.fT.a(var1, var4, this.fW, this.fX);
      this.fY.s(this.fW, this.fX);

      while (this.fY.hasNext() && this.fV < var3) {
         t var8 = this.fY.bh();
         this.a(var8, var4);
      }

      this.cp();
      if (this.fV < var3) {
         return false;
      } else if (!this.fY.hasNext()) {
         return true;
      } else {
         var1 = this.fU.get(var3 - 1).bb();
         this.fZ.a(var4, this.fT, var1);
         this.fT.a(var1, var4, this.fW, this.fX);
         this.fY.cj();
         int var11 = 0;

         while (this.fY.hasNext()) {
            t var9 = this.fY.bh();
            this.a(var9, var4);
            if (++var11 % 10 == 0) {
               var1 = this.a(var3, var5, var1);
               this.fZ.a(var4, this.fT, var1);
               this.fT.a(var1, var4, this.fW, this.fX);
               this.fY.cj();
            }
         }

         this.a(var3, var5, var1);
         return true;
      }
   }

   private double a(int var1, double var2, double var4) {
      this.cp();
      double var6 = this.fU.get(var1 - 1).bb();
      if (var6 < var4 + var2) {
         var4 = var6;

         for (int var8 = var1; var8 < this.fV; var8++) {
            if (this.fU.get(var8).bb() + var2 > var4) {
               this.fV = var8;
               break;
            }
         }
      }

      return var4;
   }

   private void a(t<T> var1, long[] var2) {
      double var3 = this.fT.a(var2, var1.ae());
      if (this.fV < this.fU.size()) {
         this.fU.get(this.fV).a(var1, var3);
      } else {
         v var5 = new v(var1, var3);
         this.fU.add(var5);
      }

      this.fV++;
   }

   private void co() {
      this.fV = 0;

      for (int var1 = 0; var1 < this.fU.size(); var1++) {
         this.fU.get(var1).clear();
      }
   }

   private void cp() {
      this.fU.sort(v.aq);
   }
}
