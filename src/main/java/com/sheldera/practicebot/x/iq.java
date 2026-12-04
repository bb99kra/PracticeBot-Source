package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.ItemStorage;
import java.util.ArrayList;

public class iq implements Persister<io> {
   public io v(DataKey var1) {
      ArrayList var2 = new ArrayList();

      for (DataKey var4 : var1.z1(bnA).ok()) {
         var2.add(var4.getString(""));
      }

      ArrayList var6 = new ArrayList();

      for (DataKey var5 : var1.z1(bnB).ok()) {
         var6.add(ItemStorage.u(var5));
      }

      return new io(
         Integer.parseInt(var1.name()),
         var1.getString(bnC),
         im.valueOf(var1.getString(bnD)),
         var1.getBoolean(bnE, false),
         var1.getBoolean(bnF, false),
         var1.getInt(bnG, 0),
         var2,
         var1.getInt(bnH, 0),
         var1.getInt(bnI, 0),
         var1.getInt(bnJ, 0),
         var1.getInt(bnK, 0),
         var1.getDouble(bnL, -1.0),
         var1.getInt(bnM, -1),
         var6,
         var1.getBoolean(bnN, false)
      );
   }

   public void a(io var1, DataKey var2) {
      var2.setString(bnC, var1.bnr);
      var2.setString(bnD, var1.bnv.name());
      if (var1.bnz) {
         var2.setBoolean(bnE, var1.bnz);
      }

      if (var1.bnx) {
         var2.setBoolean(bnN, var1.bnx);
      }

      if (var1.op) {
         var2.setBoolean(bnF, var1.op);
      }

      if (var1.bns > 0) {
         var2.setInt(bnG, var1.bns);
      }

      if (var1.bnt > 0) {
         var2.setInt(bnK, var1.bnt);
      }

      if (var1.aPp > 0) {
         var2.setInt(bnH, var1.aPp);
      }

      if (var1.bnu > 0) {
         var2.setInt(bnI, var1.bnu);
      }

      if (var1.delay > 0) {
         var2.setInt(bnJ, var1.delay);
      }

      if (var1.cost != -1.0) {
         var2.setDouble(bnL, var1.cost);
      }

      if (var1.experienceCost != -1) {
         var2.setInt(bnM, var1.experienceCost);
      }

      var2.B(bnA);

      for (int var3 = 0; var3 < var1.bny.size(); var3++) {
         var2.setString(bnO + var3, var1.bny.get(var3));
      }

      var2.B(bnB);

      for (int var4 = 0; var4 < var1.bnw.size(); var4++) {
         ItemStorage.a(var2.z1(bnP + var4), var1.bnw.get(var4));
      }
   }
}
