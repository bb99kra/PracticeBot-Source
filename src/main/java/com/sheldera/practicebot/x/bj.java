package com.sheldera.practicebot.x;

public class bj<T> implements z0<T, bi<T>> {
   private final ae<T> W;
   private final int X;
   protected final g1 Y;
   private final bi<T> Z;

   private bj(ae<T> var1, int var2, g1 var3) {
      this.W = var1;
      this.X = var2;
      this.Y = var3;
      this.Z = new bi<>(new long[var2], new long[var2], null);
   }

   @Override
   public boolean hasNext() {
      return this.W.hasNext();
   }

   @Override
   public T next() {
      return this.ak();
   }

   @Override
   public T ak() {
      return this.W.ak();
   }

   public bi<T> s0() {
      long[] var1 = new long[this.X];
      long[] var2 = new long[this.X];
      t var3 = this.W.bh();
      this.Y.c(var3.ae(), var1, var2);
      return new bi<>(var1, var2, (T)var3.ag());
   }

   public bi<T> s1() {
      t var1 = this.W.bh();
      this.Y.c(var1.ae(), bi.f(this.Z), bi.g(this.Z));
      this.Z.c((T)var1.ag());
      return this.Z;
   }

   @Override
   public void remove() {
      this.W.remove();
   }
}
