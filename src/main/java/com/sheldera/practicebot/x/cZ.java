package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class cZ<T> implements af<T> {
   private static final db lH = new db(null);
   private final int lI;
   private dh<T> lo;
   private k fT;
   private long[] gn;
   private final ArrayList<v<T>> lJ = new ArrayList<>();
   private final ArrayList<v<Object>> lK = new ArrayList<>();
   private final PriorityQueue<v<Object>> lL = new PriorityQueue<>(lH);
   private final PriorityQueue<v<Object>> lM = new PriorityQueue<>(lH);
   private final dj lN = new dj();
   private Iterator<v<T>> jC;
   private static final double lO = 0.999999999;

   public cZ(dh<T> var1) {
      this.lI = var1.bn();
      this.lo = var1;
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
      return this.jC.next();
   }

   public v<T> cn() {
      return this.jC.next();
   }

   @Override
   public boolean hasNext() {
      return this.jC.hasNext();
   }

   @Override
   public T next() {
      return this.ak();
   }

   @Override
   public af<T> a(int var1, k var2, long... var3) {
      this.fT = var2 == null ? this.fT : var2;
      this.gn = var3;
      this.lL.clear();
      this.lM.clear();
      this.lJ.clear();
      if (var1 > 0 && this.lo.size() != 0) {
         v var4 = this.b(new long[this.lI], this.lo.dT(), 0.0);
         this.lM.add(var4);
         this.bu(var1);
         this.jC = this.lJ.iterator();
         return this;
      } else {
         this.jC = Collections.emptyIterator();
         return this;
      }
   }

   private void bz(int var1) {
      while (!this.lL.isEmpty() && (this.lM.isEmpty() || this.lL.peek().bb() <= this.lM.peek().bb())) {
         v var2 = this.lL.poll();
         var2.b(this.b(var2));
         this.lM.add(var2);
      }
   }

   private void bu(int var1) {
      while (!this.lM.isEmpty() || !this.lL.isEmpty()) {
         this.bz(var1);
         v var2 = this.lM.poll();
         Object var3 = var2.ag();
         if (!(var3 instanceof cF)) {
            this.lJ.add(var2);
            if (this.lJ.size() >= var1) {
               return;
            }
         } else {
            cF var4 = (cF)var3;
            this.lN.c(var4.dE());
            if (var4.bG() > 4) {
               double var14 = this.lM.isEmpty() ? Double.POSITIVE_INFINITY : this.lM.peek().bb();
               double[] var7 = new double[this.lI];
               this.fT.a(this.gn, var2.ae(), var4.bM() + 1, var7);
               long var8;
               if (var2.bb() <= 0.0) {
                  var8 = aq.a(this.gn, var4.bM());
               } else {
                  var8 = this.e(var4, var2.ae());
               }

               while (this.lN.dX()) {
                  cG var10 = this.lN.dY();
                  double var11 = this.a(var10, var8, var7);
                  if (var11 <= var14) {
                     v var13 = this.c(var10);
                     this.lM.add(var13);
                     var14 = var14 < var13.bb() ? var14 : var13.bb();
                  } else {
                     this.lL.add(this.b(var10.af(), var10.ag(), var11));
                  }
               }
            } else {
               while (this.lN.dX()) {
                  cG var5 = this.lN.dY();
                  v var6 = this.c(var5);
                  this.lM.add(var6);
               }
            }

            this.lK.add(var2);
         }
      }
   }

   private double b(v<Object> var1) {
      double var2;
      if (var1.ag() instanceof cF) {
         cF var4 = (cF)var1.ag();
         var2 = this.n(var1.ae(), var4.bM() + 1);
      } else {
         var2 = this.fT.a(this.gn, var1.ae());
      }

      return var2;
   }

   private v<Object> c(cG var1) {
      double var2;
      if (var1.ag() instanceof cF) {
         cF var4 = (cF)var1.ag();
         var2 = this.n(var1.af(), var4.bM() + 1);
      } else {
         var2 = this.fT.a(this.gn, var1.af());
      }

      return this.b(var1.af(), var1.ag(), var2);
   }

   private v<Object> b(long[] var1, Object var2, double var3) {
      if (this.lK.isEmpty()) {
         return new v<>(var1, var2, var3);
      } else {
         v var5 = this.lK.remove(this.lK.size() - 1);
         var5.h(var1);
         var5.a(var2, var3);
         return var5;
      }
   }

   private double a(cG var1, long var2, double[] var4) {
      int var5 = Long.bitCount(var2 ^ var1.an());
      return var5 == 0 ? 0.0 : var4[var5 - 1] * 0.999999999;
   }

   private long e(cF var1, long[] var2) {
      long[] var3 = this.gn;
      long var4 = 0L;
      long var6 = -1L << var1.bM() + 1;
      long var8 = 1L << var1.bM();

      for (int var10 = 0; var10 < var2.length; var10++) {
         var4 <<= 1;
         long var11 = var2[var10] & var6 | var8;
         var4 |= var3[var10] >= var11 ? 1L : 0L;
      }

      return var4;
   }

   private double n(long[] var1, int var2) {
      long var3 = -1L << var2;
      long var5 = ~var3;
      long[] var7 = new long[var1.length];

      for (int var8 = 0; var8 < var7.length; var8++) {
         long var9 = var1[var8] & var3;
         long var11 = var1[var8] | var5;
         var7[var8] = var9 > this.gn[var8] ? var9 : (var11 < this.gn[var8] ? var11 : this.gn[var8]);
      }

      return this.fT.a(this.gn, var7);
   }
}
