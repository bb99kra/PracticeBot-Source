package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.UUID;

public class UUIDPersister implements Persister<UUID> {
   public UUID p(DataKey var1) {
      try {
         return UUID.fromString(var1.getString(""));
      } catch (IllegalArgumentException var3) {
         return null;
      }
   }

   public void a(UUID var1, DataKey var2) {
      var2.setString("", var1.toString());
   }
}
