package com.sheldera.practicebot.x;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class sT {
   private final Map<UUID, sR> deA = new ConcurrentHashMap<>();

   public sR aq(UUID var1) {
      return this.deA.computeIfAbsent(var1, var0 -> new sR());
   }

   public sR b(UUID var1, Function<UUID, sR> var2) {
      return this.deA.computeIfAbsent(var1, var2);
   }

   public sR ar(UUID var1) {
      return this.deA.get(var1);
   }

   public void ap(UUID var1) {
      this.deA.remove(var1);
   }
}
