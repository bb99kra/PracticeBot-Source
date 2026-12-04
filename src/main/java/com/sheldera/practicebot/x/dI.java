package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class dI<T> implements af<T> {
   private static final dK nj = new dK(null);
   private final int nk;
   private dT<T> mW;
   private k fT;
   private long[] gn;
   private final ArrayList<v<T>> nl = new ArrayList<>();
   private final ArrayList<v<Object>> nm = new ArrayList<>();
   private final PriorityQueue<v<Object>> nn = new PriorityQueue<>(nj);
   private final dV no = new dV();
   private Iterator<v<T>> jC;

   public dI(dT<T> var1) {
      this.nk = var1.bn();
      this.mW = var1;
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
      this.nn.clear();
      this.nl.clear();
      if (var1 > 0 && this.mW.size() != 0) {
         v var4 = this.b(new long[this.nk], this.mW.eG(), 0.0);
         this.nn.add(var4);
         this.bu(var1);
         this.jC = this.nl.iterator();
         return this;
      } else {
         this.jC = Collections.emptyIterator();
         return this;
      }
   }

   private void bu(int var1) {
      while (!this.nn.isEmpty()) {
         v var2 = this.nn.poll();
         Object var3 = var2.ag();
         if (!(var3 instanceof dr)) {
            this.nl.add(var2);
            if (this.nl.size() >= var1) {
               return;
            }
         } else {
            dr var4 = (dr)var3;
            this.no.b(var4.et());

            while (this.no.dX()) {
               ds var5 = this.no.eI();
               if (var5.ag() instanceof dr) {
                  dr var6 = (dr)var5.ag();
                  double var7 = this.n(var5.af(), var6.bM() + 1);
                  this.nn.add(this.b(var5.af(), var5.ag(), var7));
               } else {
                  double var9 = this.fT.a(this.gn, var5.af());
                  this.nn.add(this.b(var5.af(), var5.ag(), var9));
               }
            }

            this.nm.add(var2);
         }
      }
   }

   private v<Object> b(long[] var1, Object var2, double var3) {
      if (this.nm.isEmpty()) {
         return new v<>(var1, var2, var3);
      } else {
         v var5 = this.nm.remove(this.nm.size() - 1);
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
