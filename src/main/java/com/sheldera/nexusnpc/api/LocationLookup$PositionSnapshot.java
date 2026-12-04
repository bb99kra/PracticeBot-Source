package com.sheldera.nexusnpc.api;

import java.util.UUID;

final class LocationLookup$PositionSnapshot<T> {
   final double[] aoa;
   final T aob;
   final UUID aoc;

   LocationLookup$PositionSnapshot(UUID var1, double var2, double var4, double var6, T var8) {
      this.aoc = var1;
      this.aoa = new double[]{var2, var4, var6};
      this.aob = (T)var8;
   }
}
