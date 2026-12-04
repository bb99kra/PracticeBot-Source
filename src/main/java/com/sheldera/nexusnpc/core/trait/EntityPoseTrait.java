package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.NPCTeleportEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.iD;
import com.sheldera.practicebot.x.kb;
import com.sheldera.practicebot.x.lc;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Camel;
import org.bukkit.entity.Cat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Fox;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Panda;
import org.bukkit.entity.Player;
import org.bukkit.entity.Sittable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.util.Vector;

@TraitName("entitypose")
public class EntityPoseTrait extends Trait {
   private Entity delayedPoseEntity;
   private int delayedPoseTicks;
   private Entity lastAppliedEntity;
   private String lastAppliedPose;
   private Location movementAnchor;
   private Entity movementLockEntity;
   private Boolean movementLockHadAi;
   private Boolean movementLockHadGravity;
   private Boolean movementLockNavigatorPaused;
   private Cat poseSoundCat;
   private Boolean poseSoundCatWasSilent;
   @Persist
   private String namedPose;
   @Persist
   private iD pose;
   private final Set<UUID> syncedViewers = new HashSet<>();

   public EntityPoseTrait() {
      super($e$0);
   }

   public iD getPose() {
      return this.pose;
   }

   public String getPoseName() {
      if (this.namedPose != null && !this.namedPose.isEmpty()) {
         return this.namedPose;
      } else {
         return this.pose == null ? null : this.pose.name().toLowerCase(Locale.ROOT);
      }
   }

   @Override
   public void onDespawn() {
      this.restorePoseSounds();
      this.releaseMovementLock();
      this.clearDelayedPose();
      this.lastAppliedEntity = null;
      this.lastAppliedPose = null;
      this.syncedViewers.clear();
   }

   @Override
   public void onRemove() {
      if (this.npc.nv()) {
         this.resetPose(this.npc.jw());
      }

      this.onDespawn();
   }

   @Override
   public void onSpawn() {
      this.clearDelayedPose();
      this.lastAppliedEntity = null;
      this.lastAppliedPose = null;
      this.syncedViewers.clear();
      this.apply();
   }

   @Override
   public void run() {
      if (this.delayedPoseTicks > 0) {
         if (this.npc.nv() && this.npc.jw() == this.delayedPoseEntity) {
            if (--this.delayedPoseTicks > 0) {
               return;
            }

            this.delayedPoseEntity = null;
         } else {
            this.clearDelayedPose();
         }
      }

      this.apply();
   }

   public void setPose(iD var1) {
      this.setPoseName(var1 == null ? null : var1.name());
   }

   public void setPoseName(String var1) {
      String var2 = this.normalize(var1);
      if (this.equals(var2, this.getPoseName())) {
         if (this.delayedPoseTicks <= 0) {
            this.apply();
         }
      } else {
         Entity var3 = this.npc.nv() ? this.npc.jw() : null;
         boolean var4 = var3 instanceof Player && ($e$1.equals(this.getPoseName()) || this.delayedPoseTicks > 0 && this.delayedPoseEntity == var3);
         if (this.npc.nv()) {
            this.resetPose(var3);
         }

         this.namedPose = var2;
         this.pose = this.toVanillaPose(var2);
         this.lastAppliedEntity = null;
         this.lastAppliedPose = null;
         this.syncedViewers.clear();
         if (var4 && var2 != null && this.npc.nv() && this.npc.jw() == var3) {
            this.delayedPoseEntity = var3;
            this.delayedPoseTicks = 2;
            this.lockMovement(var3, $e$2);
         } else {
            this.clearDelayedPose();
            this.apply();
         }
      }
   }

   private void clearDelayedPose() {
      this.delayedPoseEntity = null;
      this.delayedPoseTicks = 0;
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onTeleport(NPCTeleportEvent var1) {
      if (var1.getNPC() == this.npc && this.isMovementLocked() && var1.lu() != null) {
         this.movementAnchor = var1.lu().clone();
         if ($e$3.equals(this.getPoseName())) {
            SitTrait var2 = this.npc.n(SitTrait.class);
            if (var2 != null && var2.isSitting()) {
               var2.setSitting(var1.lu());
            }
         }
      }
   }

   public boolean isMovementLocked() {
      return this.getPoseName() != null;
   }

   private void apply() {
      if (this.npc.nv()) {
         Entity var1 = this.npc.jw();
         String var2 = this.getPoseName();
         if (var1 != this.lastAppliedEntity || !this.equals(var2, this.lastAppliedPose)) {
            if (this.lastAppliedEntity != null && this.lastAppliedEntity.isValid()) {
               this.resetPose(this.lastAppliedEntity);
            }

            this.lastAppliedEntity = var1;
            this.lastAppliedPose = var2;
            this.syncedViewers.clear();
         }

         if (var2 != null) {
            this.applyPose(var1, var2);
            this.lockMovement(var1, var2);
            this.syncPlayerPose(var1, var2);
         }
      }
   }

   private void applyPose(Entity var1, String var2) {
      if (var1 instanceof Player) {
         this.applyPlayerPose((Player)var1, var2);
      } else if (var1 instanceof Cat var7) {
         boolean var4 = $e$4.equals(var2);
         if (var4) {
            this.silencePoseSounds(var7);
         } else {
            this.restorePoseSounds();
         }

         var7.setSitting($e$3.equals(var2));
         lc.setLyingDown(var7, var4);
      } else if (var1 instanceof Fox var6) {
         var6.setSitting($e$3.equals(var2));
         var6.setSleeping($e$4.equals(var2));
         var6.setCrouching($e$5.equals(var2));
      } else if (var1 instanceof Panda var5) {
         lc.setPandaSitting(var5, $e$3.equals(var2));
         var5.setRolling($e$6.equals(var2));
         var5.setOnBack($e$7.equals(var2));
         var5.setSneezing($e$8.equals(var2));
      } else if (!(var1 instanceof Camel) || !$e$3.equals(var2) && !$e$2.equals(var2)) {
         if (var1 instanceof Sittable && $e$3.equals(var2)) {
            ((Sittable)var1).setSitting(true);
         } else {
            iD var3 = this.toVanillaPose(var2);
            if (var3 != null) {
               lc.setPose(var1, var3);
            }
         }
      } else {
         lc.setCamelPose(var1, $e$3.equals(var2) ? kb.SITTING : kb.STANDING);
      }
   }

   private void applyPlayerPose(Player var1, String var2) {
      SitTrait var3 = this.npc.n(SitTrait.class);
      if ($e$3.equals(var2)) {
         var3 = this.npc.l(SitTrait.class);
         if (!var3.isSitting()) {
            var3.setSitting(var1.getLocation());
         }
      } else if (var3 != null && var3.isSitting()) {
         var3.setSitting(null);
      }

      iD var4 = this.toVanillaPose(var2);
      if (var4 != null) {
         lc.setPose(var1, var4);
      }
   }

   private boolean equals(String var1, String var2) {
      return var1 == null ? var2 == null : var1.equals(var2);
   }

   private String normalize(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.trim().toLowerCase(Locale.ROOT).replace('-', '_');
         if (var2.isEmpty() || $e$9.equals(var2)) {
            return null;
         } else {
            return $e$a.equals(var2) ? $e$b : var2;
         }
      }
   }

   private void lockMovement(Entity var1, String var2) {
      if (this.movementLockEntity != var1) {
         this.releaseMovementLock();
         this.movementLockEntity = var1;
         this.movementAnchor = var1.getLocation().clone();
         this.movementLockHadGravity = var1.hasGravity();
         this.movementLockNavigatorPaused = this.npc.jn().iH();
         if (var1 instanceof LivingEntity var3) {
            this.movementLockHadAi = var3.hasAI();
         }
      }

      this.npc.jn().q(true);
      lc.setNoGravity(var1, true);
      var1.setVelocity(new Vector());
      if (var1 instanceof LivingEntity) {
         ((LivingEntity)var1).setAI(false);
      }

      if (!$e$3.equals(var2) && this.movementAnchor != null && this.movementAnchor.getWorld() == var1.getWorld()) {
         Location var11 = var1.getLocation();
         double var4 = var11.getX() - this.movementAnchor.getX();
         double var6 = var11.getY() - this.movementAnchor.getY();
         double var8 = var11.getZ() - this.movementAnchor.getZ();
         if (!(var4 * var4 + var6 * var6 + var8 * var8 <= 1.0E-8)) {
            Location var10 = this.movementAnchor.clone();
            var10.setYaw(var11.getYaw());
            var10.setPitch(var11.getPitch());
            lc.setLocationDirectly(var1, var10);
         }
      }
   }

   private void releaseMovementLock() {
      Entity var1 = this.movementLockEntity;
      if (this.movementLockNavigatorPaused != null) {
         this.npc.jn().q(this.movementLockNavigatorPaused);
      }

      if (var1 != null && var1.isValid()) {
         boolean var2 = this.movementLockHadGravity == null || this.movementLockHadGravity;
         Gravity var3 = this.npc.n(Gravity.class);
         if (var3 != null) {
            var2 = var3.hasGravity();
         }

         lc.setNoGravity(var1, !var2);
         if (var1 instanceof LivingEntity && this.movementLockHadAi != null) {
            ((LivingEntity)var1).setAI(this.movementLockHadAi);
         }

         var1.setVelocity(new Vector());
         if (this.movementAnchor != null && this.movementAnchor.getWorld() == var1.getWorld()) {
            Location var4 = var1.getLocation();
            Location var5 = this.movementAnchor.clone();
            var5.setYaw(var4.getYaw());
            var5.setPitch(var4.getPitch());
            lc.setLocationDirectly(var1, var5);
         }
      }

      this.movementAnchor = null;
      this.movementLockEntity = null;
      this.movementLockHadAi = null;
      this.movementLockHadGravity = null;
      this.movementLockNavigatorPaused = null;
   }

   private void resetPose(Entity var1) {
      if (var1 != null) {
         boolean var2 = var1 instanceof Player && $e$1.equals(this.getPoseName());
         if (var1 instanceof Player) {
            SitTrait var3 = this.npc.n(SitTrait.class);
            if (var3 != null && var3.isSitting()) {
               var3.setSitting(null);
            }
         }

         if (var1 instanceof Cat) {
            this.restorePoseSounds();
            ((Cat)var1).setSitting(false);
            lc.setLyingDown(var1, false);
         } else if (var1 instanceof Fox var5) {
            var5.setSitting(false);
            var5.setSleeping(false);
            var5.setCrouching(false);
         } else if (var1 instanceof Panda var6) {
            lc.setPandaSitting(var6, false);
            var6.setRolling(false);
            var6.setOnBack(false);
            var6.setSneezing(false);
         } else if (var1 instanceof Camel) {
            lc.setCamelPose(var1, kb.STANDING);
         } else if (var1 instanceof Sittable) {
            ((Sittable)var1).setSitting(false);
         }

         this.releaseMovementLock();
         lc.setPose(var1, iD.STANDING);
         if (var1 instanceof Player) {
            for (Player var4 : new HashSet<>(lc.r(var1))) {
               lc.sendEntityPose(var1, iD.STANDING, var4);
               if (var2) {
                  lc.refreshEntityForPlayer(var1, var4);
               }
            }
         }

         this.syncedViewers.clear();
      }
   }

   private void restorePoseSounds() {
      Cat var1 = this.poseSoundCat;
      Boolean var2 = this.poseSoundCatWasSilent;
      this.poseSoundCat = null;
      this.poseSoundCatWasSilent = null;
      if (var1 != null && var1.isValid() && var2 != null) {
         var1.setSilent(var2);
      }
   }

   private void silencePoseSounds(Cat var1) {
      if (this.poseSoundCat != var1) {
         this.restorePoseSounds();
         this.poseSoundCat = var1;
         this.poseSoundCatWasSilent = var1.isSilent();
      }

      if (!var1.isSilent()) {
         var1.setSilent(true);
      }
   }

   private void syncPlayerPose(Entity var1, String var2) {
      if (!(var1 instanceof Player)) {
         this.syncedViewers.clear();
      } else {
         iD var3 = this.toVanillaPose(var2);
         if (var3 != null) {
            HashSet var4 = new HashSet();

            for (Player var6 : lc.r(var1)) {
               UUID var7 = var6.getUniqueId();
               var4.add(var7);
               if (this.syncedViewers.add(var7)) {
                  lc.sendEntityPose(var1, var3, var6);
               }
            }

            this.syncedViewers.retainAll(var4);
         }
      }
   }

   private iD toVanillaPose(String var1) {
      if (var1 != null && !$e$6.equals(var1) && !$e$7.equals(var1) && !$e$8.equals(var1)) {
         try {
            return iD.valueOf(var1.toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var3) {
            return null;
         }
      } else {
         return null;
      }
   }
}
