package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class bc<T> implements z0<T, x<T>> {
   protected final f0 x1;
   private final z0<Object, ? extends t<Object>> y0;
   private final x<T> y1;
   private final ArrayList<T> z0 = new ArrayList<>();
   private t<Object> z1;
   private ArrayList<T> A;
   private int C = Integer.MAX_VALUE;

   protected bc(z0<Object, ? extends t<Object>> var1, int var2, f0 var3) {
      this.y0 = var1;
      this.x1 = var3;
      this.y1 = new x<>(new double[var2], null);
      this.z0.add(null);
      this.m0();
   }

   private void l1() {
      if (this.C >= this.A.size()) {
         this.m0();
      }
   }

   private void m0() {
      if (this.y0.hasNext()) {
         this.z1 = (t<Object>)this.y0.bi();
         this.C = 0;
         if (this.z1.ag() instanceof ArrayList) {
            this.A = (ArrayList<T>)this.z1.ag();
         } else {
            this.z0.set(0, (T)this.z1.ag());
            this.A = this.z0;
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

   public x<T> n0() {
      this.o0();
      this.x1.a(this.z1.ae(), this.y1.bc());
      this.y1.c(this.m1());
      x var1 = new x((double[])this.y1.bc().clone(), this.y1.ag());
      this.l1();
      return var1;
   }

   public x<T> n1() {
      this.o0();
      this.x1.a(this.z1.ae(), this.y1.bc());
      this.y1.c(this.m1());
      this.l1();
      return this.y1;
   }

   @Override
   public T ak() {
      this.o0();
      Object var1 = this.m1();
      this.l1();
      return (T)var1;
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   protected bc<T> l0() {
      this.C = Integer.MAX_VALUE;
      this.m0();
      return this;
   }

   private void o0() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      }
   }
}
