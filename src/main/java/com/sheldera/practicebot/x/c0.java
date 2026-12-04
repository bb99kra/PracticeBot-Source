package com.sheldera.practicebot.x;

import java.util.Iterator;

public class c0 implements Iterator<by> {
   private final Iterator<long[]> bP;
   private final int bQ;

   private c0(Iterator<long[]> var1, int var2, int var3) {
      this.bR = var1;
      this.bP = var2;
      this.bQ = var3;
   }

   @Override
   public boolean hasNext() {
      return this.bP.hasNext();
   }

   public by D() {
      double[] var1 = new double[this.bQ];
      double[] var2 = new double[this.bQ];
      bw.a(this.bR).a(this.bP.next(), var1, var2);
      return new by(var1, var2);
   }

   @Override
   public void remove() {
      this.bP.remove();
   }
}
