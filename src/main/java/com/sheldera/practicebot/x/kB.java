package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class kB implements kN {
   @Persist(
      required = true
   )
   private List<String> lines;
   @Persist
   private double radius = -1.0;

   public kB() {
   }

   public kB(double var1, Collection<String> var3) {
      this.radius = var1;
      this.lines = Lists.newArrayList(var3);
   }

   @Override
   public String fM() {
      return String.format(bxr, this.radius, Joiner.on(bxs).join(this.lines));
   }

   @Override
   public void g(NPC var1, Location var2) {
      if (var1.nv()) {
         if (this.radius <= 0.0) {
            for (Player var4 : var1.jw().getWorld().getPlayers()) {
               for (String var6 : this.lines) {
                  Messaging.a(var4, var6);
               }
            }
         } else {
            for (Player var8 : NexusCoreAPI.ii().a(var1.jw(), this.radius)) {
               for (String var10 : this.lines) {
                  Messaging.a(var8, var10);
               }
            }
         }
      }
   }
}
