package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.lang.invoke.MethodHandle;
import java.util.Collection;

public class ln {
   public final String bMz;
   public final String bMA;
   public final String bMB;
   private static MethodHandle bzz = null;
   private static MethodHandle bMC = null;
   private static MethodHandle bMD = null;
   private static MethodHandle bzA = null;

   public ln(String var1, String var2, String var3) {
      this.bMz = var1;
      this.bMB = var2;
      this.bMA = var3;
   }

   public GameProfile ap(Object var1) {
      kY var2 = kY.aq(var1);
      var2.bzu.removeAll(bME);
      var2.bzu.put(bME, this);
      return var2.ap(var1);
   }

   public static ln av(Object var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            return new ln((String)bzz.invoke((Object)var0), (String)bMD.invoke((Object)var0), (String)bMC.invoke((Object)var0));
         } catch (Throwable var2) {
            var2.printStackTrace();
            return null;
         }
      }
   }

   public static ln aw(Object var0) {
      if (var0 == null) {
         return null;
      } else {
         kY var1 = kY.aq(var0);
         Collection var2 = var1.bzu.get(bME);
         return var2.size() == 0 ? null : (ln)var1.bzu.get(bME).iterator().next();
      }
   }

   static {
      bzA = lc.a(GameProfile.class, ln.bMF, false);
      if (bzA == null) {
         bzA = lc.a(GameProfile.class, bMG, false);
      }

      bzz = lc.a(Property.class, bMH, false);
      if (bzz == null) {
         bzz = lc.a(Property.class, bMI, false);
      }

      bMC = lc.a(Property.class, bMJ, false);
      if (bMC == null) {
         bMC = lc.a(Property.class, bMK, false);
      }

      bMD = lc.a(Property.class, bML, false);
      if (bMD == null) {
         bMD = lc.a(Property.class, bMM, false);
      }
   }
}
