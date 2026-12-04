package com.sheldera.nexusnpc.api;

import java.util.Optional;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;

public final class NexusAPI {
   private NexusAPI() {
   }

   public static NexusNpcAPI hX() {
      return hY().orElseThrow(() -> new IllegalStateException(aog));
   }

   public static Optional<NexusNpcAPI> hY() {
      RegisteredServiceProvider var0 = Bukkit.getServicesManager().getRegistration(NexusNpcAPI.class);
      return var0 == null ? Optional.empty() : Optional.ofNullable((NexusNpcAPI)var0.getProvider());
   }
}
