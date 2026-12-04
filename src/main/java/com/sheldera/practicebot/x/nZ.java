package com.sheldera.practicebot.x;

import com.destroystokyo.paper.event.entity.EntityKnockbackByEntityEvent;
import com.sheldera.practicebot.PracticeBotPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public class nZ implements Listener {
   private final PracticeBotPlugin cqo;

   public nZ(PracticeBotPlugin var1) {
      this.cqo = var1;
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onEntityKnockback(EntityKnockbackByEntityEvent var1) {
      if (this.cqo.Bf()) {
         if (this.cqo.Br()) {
            if (uk.Oa().f(var1.getEntity())) {
               ud var2 = uk.Oa().at(var1.getEntity());
               if (var2 != null && var2.o(nM.class)) {
                  nM var3 = var2.ah(nM.class);
                  if (var3 != null) {
                     if (var3.tL()) {
                        var1.setCancelled(true);
                     } else if (var3.uc()) {
                        var3.wX();
                        var3.cew = false;
                        var3.cev = 0L;
                        var2.NX().cancelNavigation();
                        var1.setCancelled(true);
                     } else if (d(var3)) {
                        long var4 = System.currentTimeMillis();
                        if (var3.tO() && !var3.ut() && !var3.uu() && var3.ceg) {
                           var3.z0(true);
                        }

                        var3.l(var4, var3.us() ? 150L : 500L);
                        var2.NX().cancelNavigation();
                        if (var2.jw() instanceof Player var6) {
                           this.a(var2, var6, var3);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static boolean d(nM var0) {
      return var0 != null && (!var0.uu() || var0.vy());
   }

   private void a(ud var1, Player var2, nM var3) {
      if (var3.wP()) {
         this.b(var1);
         this.cqo.Bv().r(var2, var3.tK());
      } else if (var3.us()) {
         Player var4 = var3.tK();
         var1.NX().cancelNavigation();
         var1.NZ();
         if (var4 != null && this.cqo.Bx() != null) {
            this.cqo.Bx().a(var2, var3, var4);
         }
      } else if (var3.uu()) {
         var1.NX().cancelNavigation();
      } else {
         if (var3.tO()) {
            this.cqo.BF().Db().a(var1, var2, var3.tK());
         }
      }
   }

   private void b(ud var1) {
      if (var1 != null) {
         ub var2 = var1.ah(ub.class);
         if (var2 != null && var2.getFollowing() != null) {
            var2.follow(null);
         }

         var1.NZ();
      }
   }
}
