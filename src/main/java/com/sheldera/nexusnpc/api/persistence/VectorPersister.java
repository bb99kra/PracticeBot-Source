package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import org.bukkit.util.Vector;

public class VectorPersister implements Persister<Vector> {
   public Vector r(DataKey var1) {
      return !var1.op() ? null : new Vector(var1.getDouble(aHQ), var1.getDouble(aHR), var1.getDouble(aHS));
   }

   public void a(Vector var1, DataKey var2) {
      var2.setDouble(aHQ, var1.getX());
      var2.setDouble(aHR, var1.getY());
      var2.setDouble(aHS, var1.getZ());
   }
}
