package com.sheldera.practicebot.x;

import com.google.common.base.Throwables;
import com.google.common.collect.Maps;
import java.lang.reflect.Constructor;
import java.util.Map;
import org.bukkit.entity.EntityType;

public class hc {
   private static final Map<EntityType, Constructor<? extends hb>> bfR = Maps.newEnumMap(EntityType.class);

   public static boolean e(EntityType var0) {
      return bfR.containsKey(var0);
   }

   public static hb f(EntityType var0) {
      Constructor var1 = bfR.get(var0);
      if (var1 == null) {
         throw new IllegalArgumentException(bfS + var0);
      } else {
         try {
            return (hb)var1.newInstance();
         } catch (Throwable var3) {
            Throwables.getRootCause(var3).printStackTrace();
            return null;
         }
      }
   }

   public static void a(EntityType var0, Class<? extends hb> var1) {
      try {
         Constructor var2 = var1.getConstructor();
         var2.setAccessible(true);
         bfR.put(var0, var2);
      } catch (NoSuchMethodException var3) {
         var3.printStackTrace();
      } catch (SecurityException var4) {
         var4.printStackTrace();
      }
   }
}
