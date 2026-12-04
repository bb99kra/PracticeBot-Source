package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class eY implements Listener {
   private static final String Qh = nL.h("QSL59QojZieZk5FQffgp8YXRBAkpSVrKT9Kc/+s=", 930508347);
   private static final String Qi = nL.h("eIXAQG2GVYrvBcabQZ9UKvqBB5M7ccA=", 1848845866);
   private static final Decoder Qj = Base64.getUrlDecoder();
   private static final Encoder Qk = Base64.getUrlEncoder().withoutPadding();
   private final Map<String, Long> Ql = new ConcurrentHashMap<>();
   private final fA Qm;

   eY(fA var1) {
      this.Qm = var1;
   }

   void d(NPC var1) {
      var1.mU().n0(Qn);
      this.e(var1);
   }

   void e(NPC var1) {
      String var2 = var1.iE().toString() + Qo;
      this.Ql.keySet().removeIf(var1x -> var1x.startsWith(var2));
   }

   void fQ() {
      this.Ql.clear();
   }

   long b(NPC var1) {
      Number var2 = var1.mU().b(Qp, 1000L);
      return Math.max(0L, var2.longValue());
   }

   List<String> f(NPC var1) {
      String var2 = var1.mU().b(Qn, "");
      ArrayList var3 = new ArrayList();
      if (var2.isEmpty()) {
         return var3;
      } else {
         for (String var7 : var2.split(Qq, -1)) {
            if (!var7.isEmpty()) {
               try {
                  var3.add(new String(Qj.decode(var7), StandardCharsets.UTF_8));
               } catch (IllegalArgumentException var9) {
               }
            }
         }

         return var3;
      }
   }

   @EventHandler(
      priority = EventPriority.NORMAL,
      ignoreCancelled = true
   )
   public void onRightClick(NPCRightClickEvent var1) {
      NPC var2 = var1.getNPC();
      List var3 = this.f(var2);
      if (!var3.isEmpty()) {
         Player var4 = var1.kY();
         String var5 = var2.iE() + Qo + var4.getUniqueId();
         long var6 = System.currentTimeMillis();
         Long var8 = this.Ql.get(var5);
         if (var8 == null || var8 <= var6) {
            int var9 = this.Qm.a(var4.getUniqueId(), var2, Qr, 0);
            String var10 = (String)var3.get(Math.floorMod(var9, var3.size()));
            this.Qm.b(var4.getUniqueId(), var2, Qr, Integer.toString((var9 + 1) % var3.size()));
            long var11 = this.b(var2);
            if (var11 > 0L) {
               this.Ql.put(var5, var6 + var11);
            }

            Messaging.a(var4, this.a(var10, var2, var4));
         }
      }
   }

   void a(NPC var1, long var2) {
      var1.mU().f(Qp, Math.max(0L, var2));
   }

   void a(NPC var1, List<String> var2) {
      if (var2 != null && !var2.isEmpty()) {
         StringBuilder var3 = new StringBuilder();

         for (String var5 : var2) {
            if (var3.length() > 0) {
               var3.append('\n');
            }

            var3.append(Qk.encodeToString((var5 == null ? "" : var5).getBytes(StandardCharsets.UTF_8)));
         }

         var1.mU().f(Qn, var3.toString());
         this.e(var1);
      } else {
         this.d(var1);
      }
   }

   private String a(String var1, NPC var2, Player var3) {
      return this.Qm.a(var1, var3, var2).replace(Qs, var3.getName()).replace(Qt, fI.s(var2)).replace(Qu, String.valueOf(var2.mY()));
   }
}
