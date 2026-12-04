package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.Iterator;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Conversation;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;

class kg extends kw {
   private Conversation buX;
   private final ke<kv> buY;
   private kv buZ;
   private boolean bva;

   kg(kf var1, Player var2, CommandSender var3) {
      this.bvb = var2;
      this.bvc = var3;
      this.bvd = var1;
      this.buY = new ke<>();
      this.bva = true;
   }

   @Override
   public void pw() {
      Messaging.b(this.bvb, bve);
      if (this.bva) {
         this.rP();
      }
   }

   private void c(kv var1) {
      NPC var2 = this.d(var1);
      if (var2 != null) {
         var2.mU().b(NPC$Metadata.GLOWING, true);
      }
   }

   private NPC d(kv var1) {
      Entity var2 = this.buY.a(var1, var1.getLocation().clone().add(0.0, 1.0, 0.0));
      if (var2 == null) {
         return null;
      } else {
         NPC var3 = NexusCoreAPI.il().e(var2);
         var3.mU().f(bvf, var1.hashCode());
         return var3;
      }
   }

   private void rP() {
      for (kv var2 : this.bvd.buN) {
         this.d(var2);
      }

      for (kv var4 : this.bvd.buL) {
         this.c(var4);
      }
   }

   @Override
   public void px() {
      Messaging.b(this.bvb, bvg);
      this.buY.rM();
      if (this.buX != null) {
         this.buX.abandon();
         this.buX = null;
      }

      this.buZ = null;
   }

   @Override
   public kv rQ() {
      return this.buZ;
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerChat(AsyncPlayerChatEvent var1) {
      if (var1.getPlayer().equals(this.bvc)) {
         if (var1.getMessage().equalsIgnoreCase(bvh)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().b(this.bvb, () -> {
               this.buX = kM.a(var1x, this);
               this.buX.addConversationAbandonedListener(var1xx -> {
                  this.bvd.q(false);
                  this.buX = null;
               });
               this.bvd.q(true);
            });
         } else if (var1.getMessage().equalsIgnoreCase(bvi)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().i(this::rR);
         } else if (var1.getMessage().equalsIgnoreCase(bvj)) {
            var1.setCancelled(true);
            NexusCoreAPI.in().i(() -> {
               this.bvd.buL.clear();
               this.bvd.buN.clear();
               if (this.bva) {
                  this.buY.rM();
               }
            });
         } else if (var1.getMessage().startsWith(bvk)) {
            var1.setCancelled(true);
            double var2 = Double.parseDouble(var1.getMessage().replace(bvk, "").trim());
            if (var2 <= 0.0) {
               return;
            }

            NexusCoreAPI.in().i(() -> {
               this.bvd.buM = (float)var2;
               Messaging.b(var3, bvr, var2);
            });
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerInteract(PlayerInteractEvent var1) {
      if (var1.getPlayer().equals(this.bvb)
         && var1.getAction() != Action.PHYSICAL
         && var1.getAction() != Action.RIGHT_CLICK_AIR
         && var1.getAction() != Action.RIGHT_CLICK_BLOCK
         && var1.getClickedBlock() != null
         && !lp.c(var1)) {
         if (var1.getPlayer().getWorld() == this.bvd.npc.jw().getWorld()) {
            var1.setCancelled(true);

            for (kv var3 : this.bvd.rO()) {
               if (var3.getLocation().getBlock().equals(var1.getClickedBlock())) {
                  Messaging.b(this.bvb, bvl);
                  return;
               }
            }

            kv var4 = new kv(var1.getClickedBlock().getLocation());
            if (this.bvb.isSneaking()) {
               this.bvd.buL.add(var4);
               Messaging.b(this.bvb, bvm);
            } else {
               this.bvd.buN.add(var4);
               Messaging.b(this.bvb, bvn);
            }

            if (this.bva) {
               if (this.bvb.isSneaking()) {
                  this.c(var4);
               } else {
                  this.d(var4);
               }
            }

            this.buZ = var4;
            this.bvd.rN();
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerInteractEntity(PlayerInteractEntityEvent var1) {
      NPC var2 = NexusCoreAPI.il().e(var1.getRightClicked());
      if (var2 != null && !lp.a(var1)) {
         Integer var3 = var2.mU().l1(bvf);
         if (var3 != null) {
            Iterator var4 = this.bvd.rO().iterator();

            while (var4.hasNext()) {
               kv var5 = (kv)var4.next();
               if (var5.hashCode() == var3) {
                  if (this.buZ != var5) {
                     this.buZ = var5;
                     Messaging.b(this.bvb, bvo, this.buZ.getLocation());
                     return;
                  }

                  this.buY.an(var5);
                  var4.remove();
                  break;
               }
            }
         }
      }
   }

   private void rR() {
      this.bva = !this.bva;
      if (this.bva) {
         this.rP();
         Messaging.b(this.bvb, bvp);
      } else {
         this.buY.rM();
         Messaging.b(this.bvb, bvq);
      }
   }
}
