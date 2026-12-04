package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class dL<T> implements af<T> {
   private static final dN np = new dN(null);
   private final int nq;
   private dT<T> mW;
   private k fT;
   private long[] gn;
   private final ArrayList<v<T>> nr = new ArrayList<>();
   private final ArrayList<v<Object>> ns = new ArrayList<>();
   private final PriorityQueue<v<Object>> nt = new PriorityQueue<>(np);
   private final PriorityQueue<v<Object>> nu = new PriorityQueue<>(np);
   private final dV nv = new dV();
   private Iterator<v<T>> jC;
   private final long[] nw;
   private static final double nx = 0.999999999;

   public dL(dT<T> var1) {
      this.nq = var1.bn();
      this.mW = var1;
      this.nw = dq.m1(this.nq);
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
      this.nt.clear();
      this.nu.clear();
      this.nr.clear();
      if (var1 > 0 && this.mW.size() != 0) {
         v var4 = this.b(new long[this.nq], this.mW.eG(), 0.0);
         this.nu.add(var4);
         this.bu(var1);
         this.jC = this.nr.iterator();
         return this;
      } else {
         this.jC = Collections.emptyIterator();
         return this;
      }
   }

   private void bz(int var1) {
      while (!this.nt.isEmpty() && (this.nu.isEmpty() || this.nt.peek().bb() <= this.nu.peek().bb())) {
         v var2 = this.nt.poll();
         var2.b(this.b(var2));
         this.nu.add(var2);
      }
   }

   private void bu(int var1) {
      while (!this.nu.isEmpty() || !this.nt.isEmpty()) {
         this.bz(var1);
         v var2 = this.nu.poll();
         Object var3 = var2.ag();
         if (!(var3 instanceof dr)) {
            this.nr.add(var2);
            if (this.nr.size() >= var1) {
               return;
            }
         } else {
            dr var4 = (dr)var3;
            this.nv.b(var4.et());
            if (var4.bG() > 4) {
               double var12 = this.nu.isEmpty() ? Double.POSITIVE_INFINITY : this.nu.peek().bb();
               double[] var7 = new double[this.nq];
               this.fT.a(this.gn, var2.ae(), var4.bM() + 1, var7);
               if (var2.bb() <= 0.0) {
                  ar.a(this.gn, var4.bM(), this.nw);
               } else {
                  this.a(var4, var2.ae(), this.nw);
               }

               while (this.nv.dX()) {
                  ds var8 = this.nv.eI();
                  double var9 = this.a(var8, this.nw, var7);
                  if (var9 <= var12) {
                     v var11 = this.c(var8);
                     this.nu.add(var11);
                     var12 = var12 < var11.bb() ? var12 : var11.bb();
                  } else {
                     this.nt.add(this.b(var8.af(), var8.ag(), var9));
                  }
               }
            } else {
               while (this.nv.dX()) {
                  ds var5 = this.nv.eI();
                  v var6 = this.c(var5);
                  this.nu.add(var6);
               }
            }

            this.ns.add(var2);
         }
      }
   }

   private double b(v<Object> var1) {
      double var2;
      if (var1.ag() instanceof dr) {
         dr var4 = (dr)var1.ag();
         var2 = this.n(var1.ae(), var4.bM() + 1);
      } else {
         var2 = this.fT.a(this.gn, var1.ae());
      }

      return var2;
   }

   private v<Object> c(ds var1) {
      double var2;
      if (var1.ag() instanceof dr) {
         dr var4 = (dr)var1.ag();
         var2 = this.n(var1.af(), var4.bM() + 1);
      } else {
         var2 = this.fT.a(this.gn, var1.af());
      }

      return this.b(var1.af(), var1.ag(), var2);
   }

   private v<Object> b(long[] var1, Object var2, double var3) {
      if (this.ns.isEmpty()) {
         return new v<>(var1, var2, var3);
      } else {
         v var5 = this.ns.remove(this.ns.size() - 1);
         var5.h(var1);
         var5.a(var2, var3);
         return var5;
      }
   }

   private double a(ds var1, long[] var2, double[] var3) {
      int var4 = dq.z(var2, var1.ae());
      return var4 == 0 ? 0.0 : var3[var4 - 1] * 0.999999999;
   }

   private void a(dr var1, long[] var2, long[] var3) {
      long[] var4 = this.gn;
      long var5 = -1L << var1.bM() + 1;
      long var7 = 1L << var1.bM();
      int var9 = dq.l1(this.nq);
      int var10 = 0;

      for (int var11 = 0; var11 < var3.length; var11++) {
         long var12 = 0L;

         for (int var14 = 0; var14 < var9; var14++) {
            var12 <<= 1;
            long var15 = var2[var10] & var5 | var7;
            var12 |= var4[var10] > var15 ? 1L : 0L;
            var10++;
         }

         var3[var11] = var12;
         var9 = 64;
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
