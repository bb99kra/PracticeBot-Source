package com.sheldera.practicebot.x;

public class aw<T> implements z0<T, au<T>> {
   private final z0<T, ? extends t<T>> o1;
   protected final f0 p0;
   protected final int p1;
   private final au<T> q0;

   protected aw(z0<T, ? extends t<T>> var1, int var2, f0 var3) {
      this.o1 = var1;
      this.p0 = var3;
      this.p1 = var2;
      this.q0 = new au<>(new double[var2], -1L, null);
   }

   @Override
   public boolean hasNext() {
      return this.o1.hasNext();
   }

   @Override
   public T next() {
      return this.ak();
   }

   public au<T> h0() {
      double[] var1 = new double[this.p1];
      t var2 = this.o1.bi();
      this.p0.a(var2.ae(), var1);
      return new au<>(var1, var2.ae()[this.p1], (T)var2.ag());
   }

   public au<T> h1() {
      t var1 = this.o1.bi();
      this.p0.a(var1.ae(), this.q0.bc());
      this.q0.c((T)var1.ag());
      return this.q0;
   }

   public double[] d0() {
      double[] var1 = new double[this.p1];
      this.p0.a(this.o1.bi().ae(), var1);
      return var1;
   }

   @Override
   public T ak() {
      return this.o1.ak();
   }

   @Override
   public void remove() {
      this.o1.remove();
   }
}
