package com.sheldera.practicebot.x;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.npc.AbstractNPC;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class lk extends SchedulerRunnable {
   private final List<ll> bMi = new ArrayList<>();
   private final Set<UUID> bMj = Sets.newHashSet();
   private static final Queue<Entity> bMk = new ConcurrentLinkedQueue<>();
   private static final Queue<UUID> bMl = new ConcurrentLinkedQueue<>();

   @Override
   public void cancel() {
      super.cancel();

      for (ll var2 : this.bMi) {
         var2.cancel();
      }

      this.bMj.clear();
      this.bMi.clear();
      bMk.clear();
      bMl.clear();
   }

   @Override
   public void run() {
      if (bMl.size() > 0) {
         this.bMi.removeIf(var0 -> {
            if (!bMl.contains(var0.bMn.getUniqueId())) {
               return false;
            } else {
               var0.cancel();
               return true;
            }
         });

         for (UUID var2 : bMl) {
            this.bMj.remove(var2);
         }

         bMl.clear();
      }

      for (Entity var9 : bMk) {
         NPC var3 = ((hz)var9).getNPC();
         if (this.bMj.contains(var9.getUniqueId())) {
            ll var4 = null;
            Iterator var5 = this.bMi.iterator();

            while (var5.hasNext()) {
               ll var6 = (ll)var5.next();
               if (var6.bMn.getUniqueId().equals(var9.getUniqueId())) {
                  var4 = var6;
                  var5.remove();
                  var6.cancel();
                  this.bMj.remove(var6.bMn.getUniqueId());
                  break;
               }
            }

            NPC var11 = ((hz)var4.bMn).getNPC();
            if (var11 != var3) {
               Messaging.f(bMm, var4.bMn.getUniqueId());
            }

            if (var4.bMn instanceof Player) {
               lc.removeFromWorld(var4.bMn);
               lc.remove(var4.bMn);
            } else {
               var4.bMn.remove();
            }
         }

         if (var3.o(PacketNPC.class)) {
            this.bMi.add(new ll(var9, () -> ((AbstractNPC)var3).update()));
         } else {
            this.bMi.add(new ll(var9, lc.af((Player)var9)));
         }

         this.bMj.add(var9.getUniqueId());
      }

      bMk.clear();
      if (!SpigotUtil.oF()) {
         for (ll var10 : this.bMi) {
            var10.run();
         }
      }
   }

   public static void w(Entity var0) {
      bMk.remove(var0);
      bMl.add(var0.getUniqueId());
   }

   public static void x(Entity var0) {
      bMl.remove(var0.getUniqueId());
      bMk.add(var0);
   }
}
