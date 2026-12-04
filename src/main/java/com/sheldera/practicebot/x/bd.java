package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class bd<T> implements z0<T, w<T>> {
   private final f0 D;
   private final af<Object> E;
   private final w<T> F;
   private final ArrayList<T> G = new ArrayList<>();
   private v<Object> H;
   private ArrayList<T> A;
   private int C = Integer.MAX_VALUE;

   protected bd(af<Object> var1, int var2, f0 var3) {
      this.E = var1;
      this.D = var3;
      this.F = new w<>(new double[var2], null, Double.NaN);
      this.G.add(null);
      this.m0();
   }

   private void o1() {
      if (this.C >= this.A.size()) {
         this.m0();
      }
   }

   private void m0() {
      if (this.E.hasNext()) {
         this.H = this.E.bi();
         this.C = 0;
         if (this.H.ag() instanceof ArrayList) {
            this.A = (ArrayList<T>)this.H.ag();
         } else {
            this.G.set(0, (T)this.H.ag());
            this.A = this.G;
         }
      } else {
         this.C = Integer.MAX_VALUE;
      }
   }

   private T m1() {
      return this.A.get(this.C++);
   }

   @Override
   public boolean hasNext() {
      return this.C < Integer.MAX_VALUE;
   }

   @Override
   public T next() {
      return this.ak();
   }

   public w<T> p0() {
      this.q0();
      this.D.a(this.H.ae(), this.F.bc());
      this.F.b(this.H.bb());
      this.F.c(this.m1());
      w var1 = new w((double[])this.F.bc().clone(), this.F.ag(), this.F.bb());
      this.o1();
      return var1;
   }

   public w<T> p1() {
      this.q0();
      this.D.a(this.H.ae(), this.F.bc());
      this.F.b(this.H.bb());
      this.F.c(this.m1());
      this.o1();
      return this.F;
   }

   @Override
   public T ak() {
      this.q0();
      Object var1 = this.m1();
      this.o1();
      return (T)var1;
   }

   private void q0() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      }
   }

   public bd<T> f(int var1, k var2, double[] var3) {
      this.C = Integer.MAX_VALUE;
      long[] var4 = new long[var3.length];
      this.D.a(var3, var4);
      this.E.a(var1, var2, var4);
      this.m0();
      return this;
   }
}
