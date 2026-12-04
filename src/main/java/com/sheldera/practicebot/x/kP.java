package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.bukkit.conversations.Prompt;

public class kP implements Persister<kN> {
   private static final Map<String, Class<? extends Prompt>> byJ = new HashMap<>();
   private static final Map<String, Class<? extends kN>> byK = new HashMap<>();

   public kN w(DataKey var1) {
      String var2 = var1.getString(byL);
      Class var3 = byK.get(var2);
      return var3 == null ? null : PersistenceLoader.a(var3, var1);
   }

   public void a(kN var1, DataKey var2) {
      PersistenceLoader.a(var1, var2);

      for (Entry var4 : byK.entrySet()) {
         if (var4.getValue() == var1.getClass()) {
            var2.setString(byL, (String)var4.getKey());
            break;
         }
      }
   }

   public static void a(String var0, Class<? extends kN> var1, Class<? extends kO> var2) {
      byK.put(var0, var1);
      byJ.put(var0, var2);
   }

   public static String sx() {
      return Joiner.on(byM).join(byJ.keySet());
   }

   public static Prompt bH(String var0) {
      Class var1 = byJ.get(var0);
      if (var1 == null) {
         return null;
      } else {
         try {
            return (Prompt)var1.newInstance();
         } catch (Exception var3) {
            return null;
         }
      }
   }

   static {
      a(byN, kz.class, kA.class);
      a(byO, kD.class, kE.class);
      a(byP, kB.class, kC.class);
      a(byQ, kF.class, kG.class);
      a(byR, kJ.class, kK.class);
      a(byS, kH.class, kI.class);
   }
}
