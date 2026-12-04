package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.flocking.Flocker;
import com.sheldera.nexusnpc.api.ai.flocking.RadiusNPCFlock;
import com.sheldera.nexusnpc.api.ai.flocking.SeparationBehavior;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lp;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

@TraitName("followtrait")
public class FollowTrait extends Trait {
   private Entity entity;
   private Flocker flock;
   private volatile Location followingLocation;
   @Persist
   private UUID followingUUID;
   private Location lastNavigationTarget;
   @Persist
   private double margin = -1.0;
   @Persist
   private boolean protect;
   private final AtomicBoolean snapshotPending = new AtomicBoolean();
   private int snapshotTicks;

   public FollowTrait() {
      super($e$0);
   }

   private void cancelNavigationIfActive() {
      if (SpigotUtil.oF() && this.npc.jn().isNavigating() && this.followingUUID != null) {
         this.npc.jn().cancelNavigation();
      } else if (this.npc.jn().isNavigating() && this.entity != null && this.npc.jn().iJ() != null && this.entity == this.npc.jn().iJ().getTarget()) {
         this.npc.jn().cancelNavigation();
      }

      this.lastNavigationTarget = null;
   }

   public void follow(Entity var1) {
      this.cancelNavigationIfActive();
      this.followingUUID = var1 == null ? null : var1.getUniqueId();
      this.entity = var1;
      this.followingLocation = null;
      this.snapshotPending.set(false);
      this.snapshotTicks = 0;
   }

   public Entity getFollowing() {
      return this.entity;
   }

   public double getFollowingMargin() {
      return this.margin;
   }

   public UUID getFollowingUUID() {
      return this.followingUUID;
   }

   public boolean isActive() {
      return this.npc.nv() && this.entity != null;
   }

   public boolean isEnabled() {
      return this.followingUUID != null;
   }

   public boolean isProtecting() {
      return this.protect;
   }

   @Override
   public void onDespawn() {
      this.flock = null;
      this.lastNavigationTarget = null;
      this.snapshotPending.set(false);
   }

   @EventHandler
   private void onEntityDamage(EntityDamageByEntityEvent var1) {
      if (this.protect && this.followingUUID != null && var1.getEntity().getUniqueId().equals(this.followingUUID)) {
         Entity var2 = var1.getDamager();
         if (var2 instanceof Projectile var3 && var3.getShooter() instanceof Entity) {
            var2 = (Entity)var3.getShooter();
         }

         Entity var5 = var2;
         Entity var4 = this.npc.jw();
         if (var4 != null) {
            if (SpigotUtil.oF()) {
               NexusCoreAPI.in().a(var5, () -> {
                  Location var3x = var5.getLocation().clone();
                  NexusCoreAPI.in().a(var4, () -> {
                     if (this.npc.nv()) {
                        if (NexusCoreAPI.in().i(var5)) {
                           this.npc.jn().b(var5, true);
                        } else if (this.npc.nr() != null && this.npc.nr().getWorld() == var3x.getWorld()) {
                           this.npc.jn().setTarget(var3x);
                        }
                     }
                  });
               });
            } else {
               NexusCoreAPI.in().a(var4, () -> {
                  if (this.npc.nv()) {
                     this.npc.jn().b(var5, true);
                  }
               });
            }
         }
      }
   }

   @Override
   public void onSpawn() {
      if (!SpigotUtil.oF()) {
         this.flock = new Flocker(this.npc, new RadiusNPCFlock(4.0, 4), new SeparationBehavior(1.0));
      }
   }

   @Override
   public void run() {
      if (SpigotUtil.oF()) {
         this.runRegionSafe();
      } else {
         if (this.entity == null || !this.entity.isValid()) {
            if (this.followingUUID == null) {
               return;
            }

            this.entity = Bukkit.getPlayer(this.followingUUID);
            if (this.entity == null) {
               this.entity = lp.r(this.followingUUID);
            }

            if (this.entity == null) {
               return;
            }
         }

         if (this.isActive()) {
            if (!this.npc.jw().getWorld().equals(this.entity.getWorld())) {
               if (gw.FOLLOW_ACROSS_WORLDS.asBoolean()) {
                  this.npc.a(this.entity.getLocation(), TeleportCause.PLUGIN);
               }
            } else {
               if (!this.npc.jn().isNavigating()) {
                  this.npc.jn().b(this.entity, false);
                  if (this.margin > 0.0) {
                     this.npc.jn().iK().j(this.margin);
                  }
               } else {
                  this.flock.run();
               }
            }
         }
      }
   }

   private void runRegionSafe() {
      if (this.followingUUID != null && this.npc.nv()) {
         if (this.entity == null) {
            this.entity = Bukkit.getPlayer(this.followingUUID);
            if (this.entity == null) {
               this.entity = Bukkit.getEntity(this.followingUUID);
            }
         }

         Entity var1 = this.entity;
         if (var1 != null && var1.isValid() && var1.getUniqueId().equals(this.followingUUID) && NexusCoreAPI.in().i(var1)) {
            this.runSameRegionFollow(var1);
         } else {
            if (var1 != null && (--this.snapshotTicks <= 0 || this.followingLocation == null) && this.snapshotPending.compareAndSet(false, true)) {
               this.snapshotTicks = 4;
               if (NexusCoreAPI.in().b(var1, () -> {
                  try {
                     if (var1.isValid() && var1.getUniqueId().equals(this.followingUUID)) {
                        this.followingLocation = var1.getLocation().clone();
                        return;
                     }

                     this.entity = null;
                     this.followingLocation = null;
                  } finally {
                     this.snapshotPending.set(false);
                  }
               }) == null) {
                  this.snapshotPending.set(false);
                  this.entity = null;
               }
            }

            Location var2 = this.followingLocation;
            if (var2 != null && var2.getWorld() != null) {
               Location var3 = this.npc.nr();
               if (var3 != null && var3.getWorld() != null) {
                  if (var3.getWorld() != var2.getWorld()) {
                     if (gw.FOLLOW_ACROSS_WORLDS.asBoolean()) {
                        this.npc.a(var2, TeleportCause.PLUGIN);
                        this.lastNavigationTarget = null;
                     }
                  } else {
                     double var4 = this.margin > 0.0 ? this.margin : 1.5;
                     if (var3.distanceSquared(var2) <= var4 * var4) {
                        if (this.npc.jn().isNavigating()) {
                           this.npc.jn().cancelNavigation();
                        }

                        this.lastNavigationTarget = null;
                     } else {
                        if (this.lastNavigationTarget == null
                           || this.lastNavigationTarget.getWorld() != var2.getWorld()
                           || this.lastNavigationTarget.distanceSquared(var2) >= 1.0
                           || !this.npc.jn().isNavigating()) {
                           Location var6 = var2.clone();
                           this.npc.jn().setTarget(var6);
                           this.npc.jn().iK().j(var4);
                           this.lastNavigationTarget = var6;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void runSameRegionFollow(Entity var1) {
      Location var2 = var1.getLocation();
      Location var3 = this.npc.nr();
      if (var3 != null && var3.getWorld() != null && var2.getWorld() != null) {
         this.followingLocation = var2.clone();
         this.snapshotPending.set(false);
         this.snapshotTicks = 4;
         if (var3.getWorld() != var2.getWorld()) {
            if (gw.FOLLOW_ACROSS_WORLDS.asBoolean()) {
               this.npc.a(var2, TeleportCause.PLUGIN);
            }

            this.lastNavigationTarget = null;
         } else {
            double var4 = this.margin > 0.0 ? this.margin : 1.5;
            if (var3.distanceSquared(var2) <= var4 * var4) {
               if (this.npc.jn().isNavigating()) {
                  this.npc.jn().cancelNavigation();
               }

               this.lastNavigationTarget = null;
            } else {
               boolean var6 = this.npc.jn().isNavigating() && this.npc.jn().iJ() != null && var1.equals(this.npc.jn().iJ().getTarget());
               if (!var6) {
                  this.npc.jn().b(var1, false);
                  this.npc.jn().iK().j(var4);
               }

               this.lastNavigationTarget = null;
            }
         }
      }
   }

   public void setFollowingMargin(double var1) {
      this.margin = var1;
      this.cancelNavigationIfActive();
   }

   public void setProtect(boolean var1) {
      this.protect = var1;
      this.cancelNavigationIfActive();
   }
}
