package com.sheldera.practicebot.x;

public class am<T> implements z0<T, ak<T>> {
   private final z0<T, ? extends t<T>> bu;
   protected final f0 bv;
   private final int bw;
   private final ak<T> bx;

   protected am(z0<T, ? extends t<T>> var1, int var2, f0 var3) {
      this.bu = var1;
      this.bv = var3;
      this.bw = var2;
      this.bx = new ak<>(new double[var2], null);
   }

   @Override
   public boolean hasNext() {
      return this.bu.hasNext();
   }

   @Override
   public T next() {
      return this.ak();
   }

   public ak<T> c0() {
      double[] var1 = new double[this.bw];
      t var2 = this.bu.bi();
      this.bv.a(var2.ae(), var1);
      return new ak<>(var1, (T)var2.ag());
   }

   public ak<T> c1() {
      t var1 = this.bu.bi();
      this.bv.a(var1.ae(), this.bx.bc());
      this.bx.c((T)var1.ag());
      return this.bx;
   }

   public double[] d0() {
      double[] var1 = new double[this.bw];
      this.bv.a(this.bu.bi().ae(), var1);
      return var1;
   }

   @Override
   public T ak() {
      return this.bu.ak();
   }

   @Override
   public void remove() {
      this.bu.remove();
   }
}
