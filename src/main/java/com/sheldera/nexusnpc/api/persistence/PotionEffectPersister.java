package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Bukkit;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class PotionEffectPersister implements Persister<PotionEffect> {
   public PotionEffect n(DataKey var1) {
      return !var1.op()
         ? null
         : new PotionEffect(
            Bukkit.getRegistry(PotionEffectType.class).get(SpigotUtil.U(var1.getString(aHD))),
            var1.getInt(aHE),
            var1.getInt(aHF),
            var1.getBoolean(aHG),
            var1.getBoolean(aHH),
            var1.getBoolean(aHI)
         );
   }

   public void a(PotionEffect var1, DataKey var2) {
      String var3 = var1.getType().getKey() != null ? var1.getType().getKey().toString() : null;
      var2.setString(aHD, var3);
      var2.setInt(aHF, var1.getAmplifier());
      var2.setInt(aHE, var1.getDuration());
      var2.setBoolean(aHH, var1.hasParticles());
      var2.setBoolean(aHG, var1.isAmbient());
      var2.setBoolean(aHI, var1.hasIcon());
   }
}
