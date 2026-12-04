package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import org.bukkit.util.EulerAngle;

public class EulerAnglePersister implements Persister<EulerAngle> {
   public EulerAngle i(DataKey var1) {
      if (!var1.op()) {
         return null;
      } else {
         double var2 = var1.getDouble(aGQ);
         double var4 = var1.getDouble(aGR);
         double var6 = var1.getDouble(aGS);
         return new EulerAngle(var2, var4, var6);
      }
   }

   public void a(EulerAngle var1, DataKey var2) {
      var2.setDouble(aGQ, var1.getX());
      var2.setDouble(aGR, var1.getY());
      var2.setDouble(aGS, var1.getZ());
   }
}
