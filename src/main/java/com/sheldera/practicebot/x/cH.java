package com.sheldera.practicebot.x;

public class cH {
   public int kU = 0;
   public int kV = 0;
   public int kW = 0;
   public int kX = 0;
   public int kY = 0;
   public int kZ = 0;

   @Override
   public String toString() {
      return "nNodesI="
         + this.kU
         + ";nNodesL="
         + this.kV
         + ";capacityI="
         + this.kW
         + ";capacityL="
         + this.kX
         + ";nEntriesI="
         + this.kY
         + ";nEntriesL="
         + this.kZ
         + ";fillRatioI="
         + f((double)this.kY / this.kW)
         + ";fillRatioL="
         + f((double)this.kZ / this.kX)
         + ";fillRatio="
         + f((double)(this.kY + this.kZ) / (this.kW + this.kX));
   }

   private static double f(double var0) {
      return (int)(var0 * 100.0 + 0.5) / 100.0;
   }
}
