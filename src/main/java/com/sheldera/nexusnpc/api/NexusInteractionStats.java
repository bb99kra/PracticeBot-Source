package com.sheldera.nexusnpc.api;

import java.util.UUID;

public final class NexusInteractionStats {
   private final long aok;
   private final long aol;
   private final UUID aom;
   private final long aon;
   private final long aoo;
   private final long aop;
   private final long aoq;

   public NexusInteractionStats(UUID var1, long var2, long var4, long var6, long var8, long var10, long var12) {
      this.aom = var1;
      this.aoq = var2;
      this.aol = var4;
      this.aon = var6;
      this.aok = var8;
      this.aoo = var10;
      this.aop = var12;
   }

   public long is() {
      return this.aok;
   }

   public double it() {
      return this.aoo <= 0L ? 0.0 : this.aop * 100.0 / this.aoo;
   }

   public long iu() {
      return this.aol;
   }

   public UUID iv() {
      return this.aom;
   }

   public long iw() {
      return this.aon;
   }

   public long ix() {
      return this.aoo;
   }

   public long iy() {
      return this.aop;
   }

   public long iz() {
      return this.aoq;
   }
}
