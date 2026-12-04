package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class kz implements kN {
   @Persist(
      required = true
   )
   private List<lh> animations = new ArrayList<>();
   @Persist
   private Location at;

   public kz() {
   }

   public kz(Collection<lh> var1, Location var2) {
      this.animations = Lists.newArrayList(var1);
      this.at = var2;
   }

   @Override
   public String fM() {
      return String.format(bxa, Joiner.on(bxb).join(this.animations));
   }

   @Override
   public void g(NPC var1, Location var2) {
      if (var1.jw() instanceof Player) {
         if (this.at != null) {
            var1.a(this.at, TeleportCause.PLUGIN);
         }

         Player var3 = (Player)var1.jw();

         for (lh var5 : this.animations) {
            var5.play(var3);
         }
      }
   }
}
