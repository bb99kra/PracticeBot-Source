package com.sheldera.nexusnpc.api;

import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

public final class NexusNpcCreateRequest$Builder {
   String abW;
   final EntityType aox;
   Location location;
   boolean aov = true;
   final String aoy;

   NexusNpcCreateRequest$Builder(String var1, EntityType var2) {
      this.aoy = Objects.requireNonNull(var1, aoz);
      this.aox = Objects.requireNonNull(var2, aoA);
      this.abW = var1;
   }

   public NexusNpcCreateRequest iD() {
      return new NexusNpcCreateRequest(this);
   }

   public NexusNpcCreateRequest$Builder bq(String var1) {
      this.abW = Objects.requireNonNull(var1, aoB);
      return this;
   }

   public NexusNpcCreateRequest$Builder b(Location var1) {
      this.location = var1 == null ? null : var1.clone();
      return this;
   }

   public NexusNpcCreateRequest$Builder p(boolean var1) {
      this.aov = var1;
      return this;
   }
}
