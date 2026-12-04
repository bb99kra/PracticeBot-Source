package com.sheldera.nexusnpc.api;

import java.util.Objects;
import java.util.UUID;
import org.bukkit.entity.EntityType;

public final class NexusNpcDescriptor {
   private final String aoC;
   private final String aoD;
   private final EntityType aoE;
   private final UUID aoF;

   public NexusNpcDescriptor(UUID var1, String var2, String var3, EntityType var4) {
      this.aoF = Objects.requireNonNull(var1, aoG);
      this.aoD = Objects.requireNonNull(var2, aoH);
      this.aoC = Objects.requireNonNull(var3, aoI);
      this.aoE = Objects.requireNonNull(var4, aoJ);
   }

   public String iA() {
      return this.aoC;
   }

   public String iC() {
      return this.aoD;
   }

   public EntityType getType() {
      return this.aoE;
   }

   public UUID iE() {
      return this.aoF;
   }
}
