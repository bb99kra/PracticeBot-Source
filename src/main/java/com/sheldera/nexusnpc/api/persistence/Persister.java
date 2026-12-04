package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;

public interface Persister<T> {
   T f(DataKey var1);

   void a(T var1, DataKey var2);
}
