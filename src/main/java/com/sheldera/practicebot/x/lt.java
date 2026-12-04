package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class lt {
   private static final Set<UUID> bNY = ConcurrentHashMap.newKeySet();
   private static volatile boolean enabled;

   private lt() {
   }

   public static boolean e1(NPC var0) {
      if (enabled && var0 != null) {
         UUID var1 = var0.iE();
         if (bNY.contains(var1)) {
            return true;
         } else {
            try {
               if (var0.mU().has(bNZ)) {
                  bNY.add(var1);
                  return true;
               }

               for (Trait var3 : var0.nd()) {
                  if (var3 != null && bNZ.equalsIgnoreCase(var3.getName())) {
                     bNY.add(var1);
                     return true;
                  }
               }
            } catch (RuntimeException var4) {
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public static void setEnabled(boolean var0) {
      enabled = var0;
      if (!var0) {
         bNY.clear();
      }
   }
}
