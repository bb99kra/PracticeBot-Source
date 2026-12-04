package com.sheldera.nexusnpc.api.persistence;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class PersisterRegistry<T> implements Persister<T> {
   private final Map<String, WeakReference<Class<? extends T>>> aHz = new HashMap<>();

   PersisterRegistry() {
   }

   @Override
   public T f(DataKey var1) {
      String var2 = var1.getString(aHA);
      WeakReference var3 = this.aHz.get(var2);
      if (var3 == null) {
         throw new IllegalStateException(aHB + var2);
      } else {
         return PersistenceLoader.a((Class<? extends T>)var3.get(), var1);
      }
   }

   public void a(String var1, Class<? extends T> var2) {
      this.aHz.put(var1, new WeakReference<>(var2));
   }

   public Iterable<Class<? extends T>> nM() {
      return Iterables.transform(this.aHz.values(), Reference::get);
   }

   @Override
   public void a(T var1, DataKey var2) {
      PersistenceLoader.a(var1, var2);
      Class var3 = var1.getClass();

      for (Entry var5 : this.aHz.entrySet()) {
         if (var3 == ((WeakReference)var5.getValue()).get()) {
            var2.setString(aHA, (String)var5.getKey());
            return;
         }
      }

      throw new IllegalStateException(aHC + var1);
   }
}
