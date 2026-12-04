package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class cg<T> implements af<T> {
   private static final cj jw = new cj(null);
   private final int jx;
   private cs<T> jn;
   private k fT;
   private long[] gn;
   private final ArrayList<v<T>> jy = new ArrayList<>();
   private final ArrayList<v<T>> jz = new ArrayList<>();
   private final PriorityQueue<v<T>> jA = new PriorityQueue<>(jw);
   private final bV<T> jB;
   private Iterator<v<T>> jC;
   private final ci<T> jD;

   public cg(cs<T> var1) {
      this.jx = var1.bn();
      this.jn = var1;
      this.jD = new ci<>(this.jx, this.jz);
      this.jB = new bV<>(this.jx);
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
      this.jA.clear();
      this.jy.clear();
      if (var1 > 0 && this.jn.size() != 0) {
         v var4 = a(this.jz, new long[this.jx], null, 0.0);
         var4.i(this.jn.du());
         this.jA.add(var4);
         this.bu(var1);
         this.jC = this.jy.iterator();
         return this;
      } else {
         this.jC = Collections.emptyIterator();
         return this;
      }
   }

   private void bu(int var1) {
      while (!this.jA.isEmpty()) {
         v var2 = this.jA.poll();
         if (!var2.ba()) {
            this.jy.add(var2);
            if (this.jy.size() >= var1) {
               return;
            }
         } else {
            bT var3 = (bT)var2.az();
            this.jD.clear();
            this.jB.b(var3, this.jD, var2.ae());

            for (int var4 = 0; var4 < this.jD.size(); var4++) {
               v var5 = this.jD.bb(var4);
               if (var5.ba()) {
                  bT var6 = (bT)var5.az();
                  double var7 = this.n(var5.ae(), var6.bM() + 1);
                  var5.b(var7);
               } else {
                  double var9 = this.fT.a(this.gn, var5.ae());
                  var5.b(var9);
               }

               this.jA.add(var5);
            }

            this.jz.add(var2);
         }
      }
   }

   private static <T> v<T> a(ArrayList<v<T>> var0, long[] var1, T var2, double var3) {
      if (var0.isEmpty()) {
         return new v<>(var1, (T)var2, var3);
      } else {
         v var5 = (v)var0.remove(var0.size() - 1);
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
