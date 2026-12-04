package com.sheldera.practicebot.x;

public class bp<T> implements z0<T, bo<T>> {
   protected final z0<T, ? extends t<T>> aO;
   private final int aP;
   protected final h1 aQ;
   private final bo<T> aR;

   protected bp(z0<T, ? extends t<T>> var1, int var2, h1 var3) {
      this.aO = var1;
      this.aP = var2;
      this.aQ = var3;
      this.aR = new bo<>(new double[var2], new double[var2], null);
   }

   @Override
   public boolean hasNext() {
      return this.aO.hasNext();
   }

   @Override
   public T next() {
      return this.ak();
   }

   @Override
   public T ak() {
      return this.aO.ak();
   }

   public bo<T> v1() {
      double[] var1 = new double[this.aP];
      double[] var2 = new double[this.aP];
      t var3 = this.aO.bi();
      this.aQ.a(var3.ae(), var1, var2);
      return new bo<>(var1, var2, (T)var3.ag());
   }

   public bo<T> w0() {
      t var1 = this.aO.bi();
      this.aQ.a(var1.ae(), bo.f(this.aR), bo.g(this.aR));
      this.aR.c((T)var1.ag());
      return this.aR;
   }

   @Override
   public void remove() {
      this.aO.remove();
   }
}
