package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;

class PersistenceLoader$PersistenceLoaderPersister implements Persister<Object> {
   private final Class<?> aHy;

   PersistenceLoader$PersistenceLoaderPersister(Class<?> var1) {
      this.aHy = var1;
   }

   @Override
   public Object f(DataKey var1) {
      return PersistenceLoader.a(this.aHy, var1);
   }

   @Override
   public void a(Object var1, DataKey var2) {
      PersistenceLoader.a(var1, var2);
   }
}
