package com.sheldera.nexusnpc.api;

import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.event.player.PlayerJoinEvent;

public class LocationLookup$PerPlayerMetadata<T> {
   final BiConsumer<LocationLookup$PerPlayerMetadata<T>, PlayerJoinEvent> anX;
   final Map<UUID, Map<String, T>> anY = new ConcurrentHashMap<>();

   public LocationLookup$PerPlayerMetadata(BiConsumer<LocationLookup$PerPlayerMetadata<T>, PlayerJoinEvent> var1) {
      this.anX = var1;
   }

   public T a(UUID var1, String var2) {
      return this.anY.getOrDefault(var1, Collections.emptyMap()).get(var2);
   }

   public boolean b(UUID var1, String var2) {
      return this.anY.getOrDefault(var1, Collections.emptyMap()).containsKey(var2);
   }

   public boolean c(UUID var1, String var2) {
      return this.anY.getOrDefault(var1, Collections.emptyMap()).remove(var2) != null;
   }

   public void bm(String var1) {
      for (Map var3 : this.anY.values()) {
         var3.remove(var1);
      }
   }

   public void a(UUID var1, String var2, T var3) {
      if (!(var3 instanceof Location) && !(var3 instanceof World)) {
         this.anY.computeIfAbsent(var1, var0 -> new ConcurrentHashMap<>()).put(var2, (T)var3);
      } else {
         throw new IllegalArgumentException(anZ);
      }
   }
}
