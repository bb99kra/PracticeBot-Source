package com.sheldera.nexusnpc.api;

import org.bukkit.Location;
import org.bukkit.entity.EntityType;

public final class NexusNpcCreateRequest {
   private final String aos;
   private final EntityType aot;
   private final Location aou;
   private final boolean aov;
   private final String aow;

   NexusNpcCreateRequest(NexusNpcCreateRequest$Builder var1) {
      this.aow = var1.aoy;
      this.aos = var1.abW;
      this.aot = var1.aox;
      this.aou = var1.location == null ? null : var1.location.clone();
      this.aov = var1.aov;
   }

   public static NexusNpcCreateRequest$Builder a(String var0, EntityType var1) {
      return new NexusNpcCreateRequest$Builder(var0, var1);
   }

   public String iA() {
      return this.aos;
   }

   public EntityType iB() {
      return this.aot;
   }

   public Location getLocation() {
      return this.aou == null ? null : this.aou.clone();
   }

   public String iC() {
      return this.aow;
   }

   public boolean shouldSpawn() {
      return this.aov;
   }
}
