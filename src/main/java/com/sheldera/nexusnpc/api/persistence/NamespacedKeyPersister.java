package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.NamespacedKey;

public class NamespacedKeyPersister implements Persister<NamespacedKey> {
   public NamespacedKey l(DataKey var1) {
      String var2 = var1.getString("");
      return var2 != null && !var2.isEmpty() && !var2.equals(aHc) ? SpigotUtil.U(var1.getString("")) : null;
   }

   public void a(NamespacedKey var1, DataKey var2) {
      var2.setString("", var1.getNamespace() + aHd + var1.getKey());
   }
}
