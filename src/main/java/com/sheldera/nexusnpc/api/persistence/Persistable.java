package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;

public interface Persistable {
   void load(DataKey var1);

   void save(DataKey var1);
}
