package com.sheldera.nexusnpc.api.npc.templates;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;

class YamlReplacementAction$YRAPersister implements Persister<YamlReplacementAction> {
   public YamlReplacementAction$YRAPersister() {
   }

   public YamlReplacementAction e(DataKey var1) {
      return new YamlReplacementAction(var1.getBoolean(aGO), var1.z1(aGP).on());
   }

   public void a(YamlReplacementAction var1, DataKey var2) {
      var2.setBoolean(aGO, var1.aGK);
      var2.g(aGP, var1.aGL);
   }
}
