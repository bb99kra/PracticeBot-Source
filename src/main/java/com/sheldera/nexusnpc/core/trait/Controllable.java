package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.iA;
import com.sheldera.practicebot.x.iu;
import com.sheldera.practicebot.x.iv;
import com.sheldera.practicebot.x.iw;
import com.sheldera.practicebot.x.iy;
import com.sheldera.practicebot.x.iz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import java.util.List;
import java.util.Locale;
import org.bukkit.Location;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Vehicle;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.util.Vector;

@TraitName("controllable")
public class Controllable extends Trait {
   private iz controller;
   @Persist
   private iu controls;
   @Persist
   private boolean enabled = true;
   @Persist("owner_required")
   private boolean ownerRequired;
   private static boolean SUPPORTS_PLAYER_INPUT_EVENT = true;

   public Controllable() {
      super($e$0);
   }

   private Player getFirstPlayer() {
      return (Player)lc.getPassengers(this.npc.jw()).stream().filter(var0 -> var0 instanceof Player).findFirst().orElse(null);
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean mount(Player var1) {
      List var2 = lc.getPassengers(this.npc.jw());
      boolean var3 = false;

      for (Entity var5 : var2) {
         if (var5 != null && var5 == var1) {
            var3 = true;
            break;
         }
      }

      if (var3) {
         return false;
      } else {
         lc.mount(this.npc.jw(), var1);
         return true;
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   private void onPlayerInteract(PlayerInteractEvent var1) {
      if (this.npc.nv() && this.enabled) {
         Action var2 = var1.getAction();
         if (lc.getPassengers(this.npc.jw()).contains(var1.getPlayer())) {
            switch (var2) {
               case RIGHT_CLICK_BLOCK:
                  if (var1.isCancelled()) {
                     return;
                  }
               case RIGHT_CLICK_AIR:
                  this.controller.b(var1);
                  break;
               case LEFT_CLICK_BLOCK:
                  if (var1.isCancelled()) {
                     return;
                  }
               case LEFT_CLICK_AIR:
                  this.controller.a(var1);
            }
         }
      }
   }

   @TraitEventHandler
   private void onRightClick(NPCRightClickEvent var1) {
      if (this.enabled && this.npc.nv()) {
         if (var1.kY().hasPermission($e$1)
            && var1.kY().hasPermission($e$2 + this.npc.jw().getType().name().toLowerCase(Locale.ROOT))
            && (!this.ownerRequired || this.npc.l(Owner.class).isOwnedBy(var1.kY()))) {
            this.mount(var1.kY());
            this.controller.a(var1);
            var1.y(true);
         }
      }
   }

   @Override
   public void onSpawn() {
      if (this.controls != null) {
         this.controller = this.controls.factory.apply(this.npc);
      } else if (!(this.npc.jw() instanceof LivingEntity) && !(this.npc.jw() instanceof Vehicle)) {
         this.controller = new iy(this.npc);
      } else {
         if (lp.g(this.npc.jw().getType())) {
            this.controller = new iA(this.npc);
         } else {
            this.controller = new iw(this.npc);
         }
      }
   }

   @Override
   public void run() {
      if (this.enabled && this.npc.nv()) {
         if (!this.npc.jn().isNavigating()) {
            Player var1 = this.getFirstPlayer();
            if (var1 != null) {
               iv var2 = new iv();
               if (SUPPORTS_PLAYER_INPUT_EVENT) {
                  var2.boe = var1.getCurrentInput().isForward() ? 1.0 : (var1.getCurrentInput().isBackward() ? -1.0 : 0.0);
                  var2.bof = var1.getCurrentInput().isLeft() ? 1.0 : (var1.getCurrentInput().isRight() ? -1.0 : 0.0);
                  var2.bog = var1.getCurrentInput().isJump();
                  var2.boh = var1.getCurrentInput().isSneak();
                  var2.boi = var1.getCurrentInput().isSprint();
               } else {
                  var2.boe = lc.getForwardBackwardMovement(var1);
                  var2.bof = lc.getXZMovement(var1);
                  var2.bog = lc.shouldJump(var1);
                  var2.boh = lc.isSneaking(var1);
                  var2.boi = var1.isSprinting();
               }

               this.controller.a(var1, var2);
            }
         }
      }
   }

   public void setControls(iu var1) {
      this.controls = var1;
   }

   public boolean setEnabled(boolean var1) {
      this.enabled = var1;
      return var1;
   }

   public void setOwnerRequired(boolean var1) {
      this.ownerRequired = var1;
   }

   public boolean toggle() {
      this.enabled = !this.enabled;
      if (!this.enabled) {
         Player var1 = this.getFirstPlayer();
         if (var1 != null) {
            var1.leaveVehicle();
         }
      }

      return this.enabled;
   }

   public static void setMountedYaw(Entity var0) {
      if (!(var0 instanceof EnderDragon) && gw.USE_BOAT_CONTROLS.asBoolean()) {
         Location var1 = var0.getLocation();
         Vector var2 = var0.getVelocity();
         if (var2.lengthSquared() != 0.0) {
            double var3 = var1.getX() + var2.getX();
            double var5 = var1.getZ() + var2.getZ();
            if (var1.getZ() > var5) {
               var1.setYaw((float)(-Math.toDegrees(Math.atan((var1.getX() - var3) / (var1.getZ() - var5)))) + 180.0F);
            } else if (var1.getZ() < var5) {
               var1.setYaw((float)(-Math.toDegrees(Math.atan((var1.getX() - var3) / (var1.getZ() - var5)))));
            }

            lc.look(var0, var1.getYaw(), var1.getPitch());
         }
      }
   }

   public static double updateSpeed(Entity var0, double var1, iv var3, double var4, float var6, double var7) {
      var1 = Math.toRadians(var1);
      Vector var9 = var0.getVelocity();
      double var10 = Math.sqrt(var9.getX() * var9.getX() + var9.getZ() * var9.getZ());
      if (var3.boe > 0.0) {
         var9 = var9.setX(-Math.sin(var1) * var4 * var6).setZ(Math.cos(var1) * var4 * var6);
      }

      var9.add(
         new Vector(Math.sin(var1 + (Math.PI / 2)), 0.0, -Math.cos(var1 + (Math.PI / 2)))
            .multiply(var6 * gw.CONTROLLABLE_GROUND_DIRECTION_MODIFIER.asDouble() * var3.bof)
      );
      var9.multiply(0.98);
      double var12 = Math.sqrt(var9.getX() * var9.getX() + var9.getZ() * var9.getZ());
      if (var12 > var7) {
         var9 = var9.multiply(new Vector(var7 / var12, 1.0, var7 / var12));
         var12 = var7;
      }

      var0.setVelocity(var9);
      return var12 > var10 && var4 < var7 ? (float)Math.min(var7, var4 + (var7 - var4) / 50.0) : (float)Math.max(0.0, var4 - var4 / 50.0);
   }

   static {
      try {
         Class.forName($e$3);
      } catch (ClassNotFoundException var1) {
         SUPPORTS_PLAYER_INPUT_EVENT = false;
      }
   }
}
