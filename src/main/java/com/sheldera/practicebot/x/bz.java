package com.sheldera.practicebot.x;

import java.util.Iterator;

public class bz implements Iterator<by> {
   private final bu bM;
   private final int bN;

   private bz(bw var1, bu var2, int var3) {
      this.bO = var1;
      this.bM = var2;
      this.bN = var3;
   }

   @Override
   public boolean hasNext() {
      return this.bM.B();
   }

   public by D() {
      double[] var1 = new double[this.bN];
      double[] var2 = new double[this.bN];
      bw.a(this.bO).a(this.bM.ai(), var1, var2);
      return new by(var1, var2);
   }

   @Override
   public void remove() {
      this.bM.remove();
   }
}
