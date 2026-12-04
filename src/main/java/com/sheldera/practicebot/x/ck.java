package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;

public class ck<T> implements af<T> {
   private final int jG;
   private int fS;
   private cs<T> jn;
   private k fT;
   private final ArrayList<v<T>> jH = new ArrayList<>();
   private int fV = 0;
   private int db = -1;
   private final long[] jI;
   private final long[] jJ;
   private final ce<T> jK;
   private final z jL;

   public ck(cs<T> var1) {
      this.jG = var1.bn();
      this.jI = new long[this.jG];
      this.jJ = new long[this.jG];
      this.jn = var1;
      this.jL = new z();
      this.jK = new ce<>(var1, this.jL);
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
         return this.jH.get(this.db++);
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
      this.a(var1, this.jn.du(), var2);
   }

   private long[] a(long[] var1, bT var2, long[] var3) {
      Object var4 = var2.a(var1, true, null, null, null, this.jn);
      if (var4 == null) {
         return this.a(var3, var1, var2);
      } else if (var4 instanceof bT) {
         return this.a(var1, (bT)var4, var3);
      } else if (this.fS == 1) {
         System.arraycopy(var1, 0, var3, 0, var1.length);
         return var3;
      } else {
         return this.a(var3, var1, var2);
      }
   }

   private long[] a(long[] var1, long[] var2, bT var3) {
      long var4 = -1L << var3.bM() + 1;

      for (int var6 = 0; var6 < this.jG; var6++) {
         var1[var6] = var2[var6] & var4;
      }

      bU var8 = new bU(this.jG, var1);
      t var7 = new t(var1, null);
      var8.b(var3, null);

      while (var8.i(var7)) {
         if (!var7.ba()) {
            if (this.fS <= 1 || !Arrays.equals(var2, var7.ae())) {
               return var1;
            }
         } else {
            var8.b((bT)var7.az(), null);
         }
      }

      throw new IllegalStateException();
   }

   private void l(long[] var1, int var2) {
      if (var2 == 1 && this.jn.c(var1)) {
         this.a(new t<>(var1, this.jn.d(var1)), var1);
      } else if (this.jn.size() <= var2) {
         ad var6 = this.jn.bm();

         while (var6.hasNext()) {
            t var7 = var6.bh();
            this.a(var7, var1);
         }

         this.cp();
      } else {
         long[] var3 = new long[this.jG];
         this.t(var1, var3);
         double var4 = this.fT.a(var1, var3);

         while (!this.c(var4, var2, var1)) {
            var4 *= 10.0;
         }
      }
   }

   private final boolean c(double var1, int var3, long[] var4) {
      double var5 = this.jG * var1 / 2.2517998E15F;
      byte var7 = 10;
      this.co();
      this.jL.a(var4, this.fT, var1);
      this.fT.a(var1, var4, this.jI, this.jJ);
      this.jK.v(this.jI, this.jJ);

      while (this.jK.hasNext() && this.fV < var3) {
         t var8 = this.jK.bh();
         this.a(var8, var4);
      }

      this.cp();
      if (this.fV < var3) {
         return false;
      } else if (!this.jK.hasNext()) {
         return true;
      } else {
         var1 = this.jH.get(var3 - 1).bb();
         this.jL.a(var4, this.fT, var1);
         this.fT.a(var1, var4, this.jI, this.jJ);
         this.jK.cj();
         int var11 = 0;

         while (this.jK.hasNext()) {
            t var9 = this.jK.bh();
            this.a(var9, var4);
            if (++var11 % 10 == 0) {
               var1 = this.a(var3, var5, var1);
               this.jL.a(var4, this.fT, var1);
               this.fT.a(var1, var4, this.jI, this.jJ);
               this.jK.cj();
            }
         }

         this.a(var3, var5, var1);
         return true;
      }
   }

   private double a(int var1, double var2, double var4) {
      this.cp();
      double var6 = this.jH.get(var1 - 1).bb();
      if (var6 < var4 + var2) {
         var4 = var6;

         for (int var8 = var1; var8 < this.fV; var8++) {
            if (this.jH.get(var8).bb() + var2 > var4) {
               this.fV = var8;
               break;
            }
         }
      }

      return var4;
   }

   private void a(t<T> var1, long[] var2) {
      double var3 = this.fT.a(var2, var1.ae());
      if (this.fV < this.jH.size()) {
         this.jH.get(this.fV).a(var1, var3);
      } else {
         v var5 = new v(var1, var3);
         this.jH.add(var5);
      }

      this.fV++;
   }

   private void co() {
      this.fV = 0;

      for (int var1 = 0; var1 < this.jH.size(); var1++) {
         this.jH.get(var1).clear();
      }
   }

   private void cp() {
      this.jH.sort(v.aq);
   }
}
