package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import org.bukkit.Color;

public class ColorPersister implements Persister<Color> {
   public Color g(DataKey var1) {
      return var1.A("") ? Color.fromARGB(var1.getInt("")) : null;
   }

   public void a(Color var1, DataKey var2) {
      var2.setInt("", var1.asARGB());
   }
}
