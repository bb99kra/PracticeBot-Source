package com.sheldera.practicebot.x;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class sQ {
   private final Map<UUID, float[]> cZt = new ConcurrentHashMap<>();

   public float[] a(UUID var1, float var2, float var3) {
      return this.cZt.computeIfAbsent(var1, var2x -> new float[]{var2, var3});
   }

   public float[] a(UUID var1, Function<UUID, float[]> var2) {
      return this.cZt.computeIfAbsent(var1, var2);
   }

   public float[] ao(UUID var1) {
      return this.cZt.get(var1);
   }

   public void ap(UUID var1) {
      this.cZt.remove(var1);
   }
}
