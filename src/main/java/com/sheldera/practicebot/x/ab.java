package com.sheldera.practicebot.x;

public class ab<T> implements ae<T> {
   private final long[] bc;
   private final long[] bd;
   private final ag<T> be;
   private final int bf;
   private final k bg;
   private final z bh;

   public ab(ag<T> var1, ac<T> var2, k var3, z var4) {
      this.bf = var2.bn();
      this.be = var1;
      this.bg = var3;
      this.bh = var4;
      this.bc = new long[this.bf];
      this.bd = new long[this.bf];
   }

   public ab<T> a(double var1, long... var3) {
      this.bh.a(var3, this.bg, var1);
      this.bg.a(var1, var3, this.bc, this.bd);
      this.be.f(this.bc, this.bd);
      return this;
   }

   @Override
   public long[] ai() {
      return this.be.ai();
   }

   @Override
   public T ak() {
      return this.be.ak();
   }

   public t<T> bg() {
      return this.be.bj();
   }

   @Override
   public boolean hasNext() {
      return this.be.hasNext();
   }

   @Override
   public T next() {
      return this.be.next();
   }

   @Override
   public void remove() {
      this.be.remove();
   }

   @Override
   public t<T> bh() {
      return this.be.bh();
   }
}
