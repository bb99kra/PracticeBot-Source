package com.sheldera.nexusnpc.api.ai;

public enum PathfinderType {
   NEXUS,
   NEXUS_ASYNC,
   MINECRAFT,
   PLUGIN;

   public boolean isNexus() {
      return this == NEXUS;
   }
}
