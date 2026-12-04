package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class gQ extends gR {
   private final String bfd;
   private final NPC bfe;
   private final Player bff;

   public gQ(Player var1, NPC var2) {
      this.bff = var1;
      this.bfe = var2;
      this.bfd = var2.nc();
   }

   @Override
   public void pw() {
      Messaging.b(this.bff, bfg);
   }

   @Override
   public void px() {
      Messaging.b(this.bff, bfh);
   }

   @EventHandler
   public void onBlockClick(PlayerInteractEvent var1) {
      if (var1.getClickedBlock() != null && var1.getPlayer().equals(this.bff)) {
         NPC var2 = this.bfe.mS();
         if (!var2.nc().equals(this.bfd)) {
            var2.s0(this.bfd);
         }

         if (var2.nv() && this.bff.isOnline()) {
            Location var3 = var1.getClickedBlock().getLocation();
            var3.setYaw(this.bff.getLocation().getYaw());
            var3.setPitch(this.bff.getLocation().getPitch());
            var3.getChunk().load();
            var2.a(var3, TeleportCause.PLUGIN);
            var2.l(CurrentLocation.class).setLocation(var3);
         }

         Messaging.b(this.bff, bfi, this.bfe.jx());
         var1.setCancelled(true);
      }
   }
}
