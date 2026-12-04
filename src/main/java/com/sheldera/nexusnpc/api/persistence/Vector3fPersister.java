package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class Vector3fPersister implements Persister<Vector3fc> {
   public Vector3fc q(DataKey var1) {
      return !var1.op() ? null : new Vector3f().set(var1.getDouble(aHN), var1.getDouble(aHO), var1.getDouble(aHP));
   }

   public void a(Vector3fc var1, DataKey var2) {
      var2.setDouble(aHN, var1.x());
      var2.setDouble(aHO, var1.y());
      var2.setDouble(aHP, var1.z());
   }
}
