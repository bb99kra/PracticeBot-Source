package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;

public class QuaternionfPersister implements Persister<Quaternionfc> {
   public Quaternionfc o(DataKey var1) {
      return !var1.op() ? null : new Quaternionf(var1.getDouble(aHJ), var1.getDouble(aHK), var1.getDouble(aHL), var1.getDouble(aHM, 1.0));
   }

   public void a(Quaternionfc var1, DataKey var2) {
      var2.setDouble(aHJ, var1.x());
      var2.setDouble(aHK, var1.y());
      var2.setDouble(aHL, var1.z());
      var2.setDouble(aHM, var1.w());
   }
}
