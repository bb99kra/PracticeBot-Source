package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class kJ implements kN {
   @Persist(
      required = true
   )
   private Location location;

   public kJ() {
   }

   public kJ(Location var1) {
      this.location = var1;
   }

   @Override
   public String fM() {
      return String.format(byb, this.location.getWorld().getName(), this.location.getBlockX(), this.location.getBlockY(), this.location.getBlockZ());
   }

   @Override
   public void g(NPC var1, Location var2) {
      if (this.location != null) {
         var1.a(this.location, TeleportCause.PLUGIN);
      }
   }
}
