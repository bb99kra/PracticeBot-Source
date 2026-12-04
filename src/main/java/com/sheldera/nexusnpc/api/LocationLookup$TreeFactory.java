package com.sheldera.nexusnpc.api;

import com.sheldera.practicebot.x.ai;
import java.util.Collection;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

final class LocationLookup$TreeFactory<K, V> implements Callable<Map<K, ai<V>>> {
   private final Map<K, Collection<LocationLookup$TreeFactory$Node<V>>> aod;

   public LocationLookup$TreeFactory(Map<K, Collection<LocationLookup$TreeFactory$Node<V>>> var1) {
      this.aod = var1;
   }

   public Map<K, ai<V>> hW() {
      ConcurrentHashMap var1 = new ConcurrentHashMap();

      for (Entry var3 : this.aod.entrySet()) {
         ai var4 = ai.g(3);

         for (LocationLookup$TreeFactory$Node var6 : (Collection)var3.getValue()) {
            var4.b(var6.aoe, var6.aof);
         }

         var1.put(var3.getKey(), var4);
      }

      return var1;
   }
}
