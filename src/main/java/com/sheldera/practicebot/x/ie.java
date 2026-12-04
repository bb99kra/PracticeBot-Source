package com.sheldera.practicebot.x;

import com.google.common.base.Throwables;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.Collection;
import java.util.UUID;

class ie implements ProfileLookupCallback {
   ie(id var1, Collection var2) {
      this.bmQ = var2;
   }

   public void a(GameProfile var1, Exception var2) {
      kY var3 = kY.aq(var1);
      this.onProfileLookupFailed(var3.bzt, var2);
   }

   public void onProfileLookupFailed(String var1, Exception var2) {
      if (Messaging.ow()) {
         Messaging.d(bmR + var1 + bmS + id.b(var2));
         Messaging.d(Throwables.getStackTraceAsString(var2));
      }

      ig var3 = id.a(var1, this.bmQ);
      if (var3 != null) {
         if (id.a(var2)) {
            var3.a(null, ic.NOT_FOUND);
         } else if (id.c(var2)) {
            var3.a(null, ic.TOO_MANY_REQUESTS);
         } else {
            var3.a(null, ic.FAILED);
         }
      }
   }

   public void b(GameProfile var1) {
      kY var2 = kY.aq(var1);
      this.onProfileLookupSucceeded(var2.bzt, var2.bzv);
   }

   public void onProfileLookupSucceeded(String var1, UUID var2) {
      Messaging.m(() -> bmV + var2 + bmW + var1);
      ig var3 = id.a(var1, this.bmQ);
      if (var3 != null) {
         try {
            var3.a(lc.fillProfileProperties(new GameProfile(var2, var1), true), ic.SUCCESS);
         } catch (Throwable var5) {
            if (Messaging.ow()) {
               Messaging.d(bmT + var1 + bmS + id.b(var5) + bmU + id.c(var5));
               Messaging.d(Throwables.getStackTraceAsString(var5));
            }

            if (id.c(var5)) {
               var3.a(null, ic.TOO_MANY_REQUESTS);
            } else {
               var3.a(null, ic.FAILED);
            }
         }
      }
   }
}
