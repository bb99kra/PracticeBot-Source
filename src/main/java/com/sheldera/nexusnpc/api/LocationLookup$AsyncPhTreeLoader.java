package com.sheldera.nexusnpc.api;

import com.sheldera.practicebot.x.ai;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;

public abstract class LocationLookup$AsyncPhTreeLoader<K, V> implements Runnable {
   private Future<Map<K, ai<V>>> anV;
   protected volatile Map<K, ai<V>> anW = new ConcurrentHashMap<>();

   protected abstract Map<K, Collection<LocationLookup$TreeFactory$Node<V>>> hV();

   public Iterable<V> a(K var1, double var2, double[] var4) {
      ai var5 = this.anW.get(var1);
      return (Iterable<V>)(var5 == null ? Collections.emptyList() : () -> var5.a(var2, var4));
   }

   public Iterable<V> a(K var1, double[] var2, double[] var3) {
      ai var4 = this.anW.get(var1);
      return (Iterable<V>)(var4 == null ? Collections.emptyList() : () -> var4.a(var2, var3));
   }

   @Override
   public void run() {
      if (this.anV != null && this.anV.isDone()) {
         try {
            this.anW = this.anV.get();
         } catch (ExecutionException | InterruptedException var2) {
            var2.printStackTrace();
         }

         this.anV = null;
      }

      if (this.anV == null) {
         this.anV = ForkJoinPool.commonPool().submit(new LocationLookup$TreeFactory<>(this.hV()));
      }
   }
}
