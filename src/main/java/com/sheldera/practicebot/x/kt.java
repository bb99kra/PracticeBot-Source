package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.metadata.FixedMetadataValue;

class kt extends kw {
   boolean bws;
   ke<Location> buY;

   kt(ks var1, CommandSender var2) {
      this.bwt = var2;
      this.bwu = var1;
      this.bws = false;
      this.buY = new ke<>();
   }

   @Override
   public void pw() {
      Messaging.b(this.bwt, bwv, this.bwu.pathfind ? bww : bwx);
      this.bwu.q(true);
   }

   @Override
   public void px() {
      Messaging.b(this.bwt, bwy);
      this.bws = false;
      this.bwu.q(false);
      this.buY.rM();
   }

   private String r(Location var1) {
      return String.format(bwz, var1.getBlockX(), var1.getBlockY(), var1.getBlockZ());
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerChat(AsyncPlayerChatEvent var1) {
      if (var1.getPlayer().equals(this.bwt)) {
         String var2 = var1.getMessage().toLowerCase();
         if (var2.startsWith(bwA) || var2.startsWith(bwB)) {
            var1.setCancelled(true);
            int var3 = 0;

            try {
               var3 = Integer.parseInt(var2.split(bwC, 2)[1]);
               if (var3 <= 0) {
                  var3 = 0;
               }

               if (var2.startsWith(bwA)) {
                  this.bwu.s(var3, this.bwu.yrange);
               } else {
                  this.bwu.s(this.bwu.xrange, var3);
               }

               this.bwu.sq();
            } catch (NumberFormatException var5) {
            }

            NexusCoreAPI.in().i(() -> Messaging.b(var1x, bwP, this.bwu.xrange, this.bwu.yrange));
         } else if (var2.startsWith(bwD)) {
            var1.setCancelled(true);
            this.bws = !this.bws;
            NexusCoreAPI.in().i(() -> {
               if (this.bws) {
                  for (Location var3x : this.bwu.regionCentres) {
                     NexusCoreAPI.in().b(var3x, () -> {
                        Entity var2x = this.buY.a(var3x, var3x);
                        var2x.setMetadata(bwH, new FixedMetadataValue(NexusCoreAPI.im(), var3x));
                     });
                  }

                  Messaging.b(var1x, bwN);
               } else {
                  this.buY.rM();
                  Messaging.b(var1x, bwO);
               }
            });
         } else if (var2.startsWith(bwE)) {
            var1.setCancelled(true);
            this.bwu.setDelay(SpigotUtil.d1(var2.split(bwC)[1]));
            NexusCoreAPI.in().i(() -> Messaging.b(var1x, bwM, this.bwu.delay));
         } else if (var2.startsWith(bwF)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().i(() -> {
               ProtectedRegion var3x = null;
               String var4 = var2.replace(bwF, "").trim();
               if (var4.isEmpty()) {
                  this.bwu.bG(null);
                  Messaging.b(var2x, bwK, "");
               } else {
                  try {
                     RegionManager var5x = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(this.bwu.npc.nr().getWorld()));
                     var3x = var5x.getRegion(var4);
                  } catch (Exception var6x) {
                     var6x.printStackTrace();
                  }

                  if (var3x == null) {
                     Messaging.a(var2x, bwL);
                  } else {
                     this.bwu.bG(var4);
                     Messaging.b(var2x, bwK, var4);
                  }
               }
            });
         } else if (var2.startsWith(bwG)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().i(() -> {
               this.bwu.pathfind = !this.bwu.pathfind;
               if (this.bwu.bwp != null) {
                  this.bwu.bwp.v(this.bwu.pathfind);
               }

               this.pw();
            });
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerInteract(PlayerInteractEvent var1) {
      if (var1.getPlayer().equals(this.bwt)
         && var1.getAction() != Action.PHYSICAL
         && this.bwu.npc.nv()
         && this.bws
         && var1.getPlayer().getWorld() == this.bwu.npc.jw().getWorld()
         && !lp.c(var1)) {
         if (var1.getAction() == Action.LEFT_CLICK_BLOCK || var1.getAction() == Action.LEFT_CLICK_AIR) {
            if (var1.getClickedBlock() == null) {
               return;
            }

            var1.setCancelled(true);
            Location var2 = var1.getClickedBlock().getLocation().add(0.0, 1.0, 0.0);
            if (!this.bwu.regionCentres.contains(var2)) {
               this.bwu.regionCentres.add(var2);
               Entity var3 = this.buY.a(var2, var2);
               var3.setMetadata(bwH, new FixedMetadataValue(NexusCoreAPI.im(), var2));
               Messaging.b(this.bwt, bwI, this.r(var2), this.bwu.regionCentres.size());
               this.bwu.sq();
            }
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerInteractEntity(PlayerInteractEntityEvent var1) {
      if (this.bwt.equals(var1.getPlayer()) && this.bws && !lp.a(var1) && var1.getRightClicked().hasMetadata(bwH)) {
         this.bwu.regionCentres.remove(var1.getRightClicked().getMetadata(bwH).get(0).value());
         this.buY.an((Location)var1.getRightClicked().getMetadata(bwH).get(0).value());
         Messaging.b(this.bwt, bwJ, this.r((Location)var1.getRightClicked().getMetadata(bwH).get(0).value()), this.bwu.regionCentres.size());
         this.bwu.sq();
      }
   }
}
