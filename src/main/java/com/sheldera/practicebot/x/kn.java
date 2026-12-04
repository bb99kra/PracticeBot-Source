package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCDespawnEvent;
import com.sheldera.nexusnpc.api.event.NPCRemoveEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.conversations.Conversation;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;

class kn extends kw {
   Conversation buX;
   boolean bvG;
   ke<kv> buY;
   private final Player bvH;
   private kv bvI;
   private boolean bvJ;

   kn(kl var1, Player var2) {
      this.bvK = var1;
      this.bvG = true;
      this.bvJ = true;
      this.bvH = var2;
      this.buY = new ke<>();
   }

   private void q(Location var1) {
      kv var2 = new kv(var1);
      int var3 = this.bvK.waypoints.size();
      if (this.bvK.waypoints.indexOf(this.bvI) != -1) {
         var3 = this.bvK.waypoints.indexOf(this.bvI);
         this.bvK.waypoints.add(var3, var2);
      } else {
         this.bvK.waypoints.add(var2);
      }

      if (this.bvJ) {
         this.buY.a(var2, var2.getLocation().clone());
      }

      Messaging.b(this.bvH, bvL, this.r(var1), this.bvK.waypoints.size());
   }

   @Override
   public void pw() {
      Messaging.b(this.bvH, bvM);
      if (this.bvJ) {
         this.rP();
      }
   }

   private void rY() {
      this.bvK.waypoints.clear();
      this.sa();
      this.buY.rM();
      Messaging.b(this.bvH, bvN);
   }

   private void rP() {
      for (int var1 = 0; var1 < this.bvK.waypoints.size(); var1++) {
         this.buY.a(this.bvK.waypoints.get(var1), this.bvK.waypoints.get(var1).getLocation());
      }
   }

   @Override
   public void px() {
      if (this.bvG) {
         this.bvG = false;
         if (this.buX != null) {
            this.buX.abandon();
         }

         Messaging.b(this.bvH, bvO);
         this.buY.rM();
      }
   }

   private String r(Location var1) {
      return String.format(bvP, var1.getBlockX(), var1.getBlockY(), var1.getBlockZ());
   }

   @Override
   public kv rQ() {
      if (this.bvK.waypoints.size() != 0 && this.bvG) {
         return this.bvI == null ? this.bvK.waypoints.get(this.bvK.waypoints.size() - 1) : this.bvI;
      } else {
         return null;
      }
   }

   private Location rZ() {
      return this.bvK.waypoints.size() <= 1 ? null : this.bvK.waypoints.get(this.bvK.waypoints.size() - 1).getLocation();
   }

   @EventHandler
   public void onNPCDespawn(NPCDespawnEvent var1) {
      if (var1.getNPC().equals(this.bvK.npc)) {
         gR.s(this.bvH);
      }
   }

   @EventHandler
   public void onNPCRemove(NPCRemoveEvent var1) {
      if (var1.getNPC().equals(this.bvK.npc)) {
         gR.s(this.bvH);
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerChat(AsyncPlayerChatEvent var1) {
      if (var1.getPlayer().equals(this.bvH)) {
         String var2 = var1.getMessage();
         if (var2.equalsIgnoreCase(bvQ)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().b(var1.getPlayer(), () -> {
               this.buX = kM.a(this.bvH, this);
               this.buX.addConversationAbandonedListener(var1x -> {
                  this.bvK.q(false);
                  this.buX = null;
               });
               this.bvK.q(true);
            });
         } else if (var2.equalsIgnoreCase(bvR)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().b(var1.getPlayer(), this::rY);
         } else if (var2.equalsIgnoreCase(bvS) || var2.equalsIgnoreCase(bvT)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().b(var1.getPlayer(), this::rR);
         } else if (var2.equalsIgnoreCase(bvU)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().b(var1.getPlayer(), () -> {
               this.bvK.cycle = !this.bvK.cycle;
               Messaging.b(var1.getPlayer(), this.bvK.cycle ? bwe : bwf);
            });
         } else if (var2.equalsIgnoreCase(bvV)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().b(var1.getPlayer(), () -> {
               this.bvK.pathfind = !this.bvK.pathfind;
               Messaging.b(var1.getPlayer(), this.bvK.pathfind ? bwc : bwd);
            });
         } else if (var2.equalsIgnoreCase(bvW)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().b(var1.getPlayer(), () -> this.q(this.bvH.getLocation()));
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerInteract(PlayerInteractEvent var1) {
      if (var1.getPlayer().equals(this.bvH)
         && var1.getAction() != Action.PHYSICAL
         && this.bvK.npc.nv()
         && var1.getPlayer().getWorld() == this.bvK.npc.jw().getWorld()
         && !lp.c(var1)) {
         if (var1.getAction() != Action.LEFT_CLICK_BLOCK && var1.getAction() != Action.LEFT_CLICK_AIR) {
            if (this.bvK.waypoints.size() > 0 && !var1.getPlayer().isSneaking()) {
               var1.setCancelled(true);
               kv var8 = this.aM(this.bvK.waypoints.size() - 1);
               if (var8.equals(this.bvI)) {
                  this.bvI = null;
               }

               Messaging.b(this.bvH, bvY, this.bvK.waypoints.size());
            }
         } else {
            if (var1.getClickedBlock() == null) {
               return;
            }

            var1.setCancelled(true);
            Location var2 = var1.getClickedBlock().getLocation().add(0.0, 1.0, 0.0);
            Location var3 = this.rZ();
            if (var3 != null && var3.getWorld() == var2.getWorld()) {
               double var4 = var2.distance(var3);
               double var6 = this.bvK.npc.jn().iI().jf();
               if (var4 > var6) {
                  Messaging.a(this.bvH, bvX, var4, var6, ChatColor.RED);
                  return;
               }
            }

            this.q(var2);
         }

         this.sa();
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerInteractEntity(PlayerInteractEntityEvent var1) {
      if (this.bvH.equals(var1.getPlayer()) && this.bvJ && !lp.a(var1)) {
         int var2 = -1;
         double var3 = Double.MAX_VALUE;

         for (int var5 = 0; var5 < this.bvK.waypoints.size(); var5++) {
            kv var6 = this.bvK.waypoints.get(var5);
            double var7 = var6.getLocation().distanceSquared(var1.getRightClicked().getLocation().add(0.0, -1.0, 0.0));
            if (var3 > var7) {
               var3 = var7;
               var2 = var5;
            }
         }

         if (var2 != -1) {
            if (this.bvI != null && this.bvK.waypoints.get(var2) == this.bvI) {
               this.aM(var2);
               Messaging.b(this.bvH, bvY, this.bvK.waypoints.size());
            } else {
               this.bvI = this.bvK.waypoints.get(var2);
               Messaging.b(this.bvH, bvZ, this.r(this.bvI.getLocation()));
            }
         }
      }
   }

   private void sa() {
      if (this.bvK.bvC != null) {
         this.bvK.bvC.rT();
      }

      if (this.buX != null && this.rQ() != null) {
         this.rQ().q(this.bvH);
      }
   }

   private kv aM(int var1) {
      kv var2 = this.bvK.waypoints.remove(var1);
      if (this.bvJ) {
         this.buY.an(var2);
      }

      if (var2 == this.bvI) {
         this.bvI = null;
      }

      return var2;
   }

   private void rR() {
      this.bvJ = !this.bvJ;
      if (this.bvJ) {
         this.rP();
         Messaging.b(this.bvH, bwa);
      } else {
         this.buY.rM();
         Messaging.b(this.bvH, bwb);
      }
   }
}
