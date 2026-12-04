package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class cW<T> implements af<T> {
   private static final cY lB = new cY(null);
   private final int lC;
   private dh<T> lo;
   private k fT;
   private long[] gn;
   private final ArrayList<v<T>> lD = new ArrayList<>();
   private final ArrayList<v<Object>> lE = new ArrayList<>();
   private final PriorityQueue<v<Object>> lF = new PriorityQueue<>(lB);
   private final dj lG = new dj();
   private Iterator<v<T>> jC;

   public cW(dh<T> var1) {
      this.lC = var1.bn();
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
      this.lF.clear();
      this.lD.clear();
      if (var1 > 0 && this.lo.size() != 0) {
         v var4 = this.b(new long[this.lC], this.lo.dT(), 0.0);
         this.lF.add(var4);
         this.bu(var1);
         this.jC = this.lD.iterator();
         return this;
      } else {
         this.jC = Collections.emptyIterator();
         return this;
      }
   }

   private void bu(int var1) {
      while (!this.lF.isEmpty()) {
         v var2 = this.lF.poll();
         Object var3 = var2.ag();
         if (!(var3 instanceof cF)) {
            this.lD.add(var2);
            if (this.lD.size() >= var1) {
               return;
            }
         } else {
            cF var4 = (cF)var3;
            this.lG.c(var4.dE());

            while (this.lG.dX()) {
               cG var5 = this.lG.dY();
               if (var5.ag() instanceof cF) {
                  cF var6 = (cF)var5.ag();
                  double var7 = this.n(var5.af(), var6.bM() + 1);
                  this.lF.add(this.b(var5.af(), var5.ag(), var7));
               } else {
                  double var9 = this.fT.a(this.gn, var5.af());
                  this.lF.add(this.b(var5.af(), var5.ag(), var9));
               }
            }

            this.lE.add(var2);
         }
      }
   }

   private v<Object> b(long[] var1, Object var2, double var3) {
      if (this.lE.isEmpty()) {
         return new v<>(var1, var2, var3);
      } else {
         v var5 = this.lE.remove(this.lE.size() - 1);
         var5.h(var1);
         var5.a(var2, var3);
         return var5;
      }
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
