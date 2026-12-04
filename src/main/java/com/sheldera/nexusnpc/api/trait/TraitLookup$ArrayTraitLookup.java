package com.sheldera.nexusnpc.api.trait;

import java.util.ArrayList;
import java.util.function.Consumer;

public class TraitLookup$ArrayTraitLookup implements TraitLookup {
   private final long[] aHZ;
   private final Trait[] aIa;

   public TraitLookup$ArrayTraitLookup(int var1) {
      int var2 = this.R(var1);
      this.aIa = new Trait[var2];
      this.aHZ = new long[var2 + 63 >>> 6];
   }

   @Override
   public void a(int var1, Trait var2) {
      this.aIa[var1] = var2;
      this.aHZ[var1 >>> 6] = this.aHZ[var1 >>> 6] | 1L << (var1 & 63);
   }

   @Override
   public void clear() {
      for (int var1 = 0; var1 < this.aIa.length; var1++) {
         this.aIa[var1] = null;
      }

      for (int var2 = 0; var2 < this.aHZ.length; var2++) {
         this.aHZ[var2] = 0L;
      }
   }

   @Override
   public void forEach(Consumer<Trait> var1) {
      for (int var2 = 0; var2 < this.aHZ.length; var2++) {
         for (long var3 = this.aHZ[var2]; var3 != 0L; var3 &= var3 - 1L) {
            int var5 = Long.numberOfTrailingZeros(var3);
            int var6 = (var2 << 6) + var5;
            var1.accept(this.aIa[var6]);
         }
      }
   }

   @Override
   public Trait O(int var1) {
      return this.aIa[var1];
   }

   @Override
   public boolean P(int var1) {
      return (this.aHZ[var1 >>> 6] & 1L << (var1 & 63)) != 0L;
   }

   @Override
   public Iterable<Trait> nY() {
      ArrayList var1 = new ArrayList();
      this.forEach(var1::add);
      return var1;
   }

   @Override
   public Trait Q(int var1) {
      Trait var2 = this.aIa[var1];
      this.aHZ[var1 >>> 6] = this.aHZ[var1 >>> 6] & ~(1L << (var1 & 63));
      return var2;
   }

   private int R(int var1) {
      byte var2 = 1;

      while (var2 < var1) {
         var2 <<= 1;
      }

      return var2;
   }
}
