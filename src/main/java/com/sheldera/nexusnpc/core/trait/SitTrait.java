package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lc;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Sittable;

@TraitName("sittrait")
public class SitTrait extends Trait {
   private Location lastSyncedAt;
   private Entity sittingPassenger;
   @Persist
   private Location sittingAt;
   private final Set<UUID> syncedViewers = new HashSet<>();
   private static boolean SUPPORT_SITTABLE = true;

   public SitTrait() {
      super($e$0);
   }

   public boolean isSitting() {
      return this.sittingAt != null && this.sittingAt.getWorld() != null;
   }

   @Override
   public void onDespawn() {
      Entity var1 = this.npc.jw() != null ? this.npc.jw() : this.sittingPassenger;
      if (var1 instanceof Sittable && SUPPORT_SITTABLE) {
         ((Sittable)var1).setSitting(false);
      } else if (var1 != null) {
         this.removeSittingVehicle(var1);
      }

      this.lastSyncedAt = null;
      this.sittingPassenger = null;
      this.syncedViewers.clear();
   }

   @Override
   public void onRemove() {
      this.onDespawn();
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.isSitting()) {
         this.sittingPassenger = this.npc.jw();
         if (SUPPORT_SITTABLE && this.npc.jw() instanceof Sittable) {
            ((Sittable)this.npc.jw()).setSitting(true);
         } else {
            boolean var1 = this.lastSyncedAt == null
               || this.lastSyncedAt.getWorld() != this.sittingAt.getWorld()
               || this.lastSyncedAt.distanceSquared(this.sittingAt) > 1.0E-8;
            HashSet var2 = new HashSet();

            for (Player var4 : lc.r(this.npc.jw())) {
               UUID var5 = var4.getUniqueId();
               var2.add(var5);
               if (var1 && this.syncedViewers.remove(var5)) {
                  lc.sendSittingPacket(this.npc.jw(), this.sittingAt, var4, false);
               }

               if (this.syncedViewers.add(var5)) {
                  lc.sendSittingPacket(this.npc.jw(), this.sittingAt, var4, true);
               }
            }

            for (UUID var7 : new HashSet<>(this.syncedViewers)) {
               if (!var2.contains(var7)) {
                  Player var8 = Bukkit.getPlayer(var7);
                  if (var8 != null) {
                     lc.sendSittingPacket(this.npc.jw(), this.sittingAt, var8, false);
                  }

                  this.syncedViewers.remove(var7);
               }
            }

            this.lastSyncedAt = this.sittingAt.clone();
         }
      }
   }

   public void setSitting(Location var1) {
      if (var1 != null) {
         this.sittingAt = var1.clone();
      } else {
         if (this.npc.nv()) {
            if (SUPPORT_SITTABLE && this.npc.jw() instanceof Sittable) {
               ((Sittable)this.npc.jw()).setSitting(false);
            } else {
               this.removeSittingVehicle(this.npc.jw());
            }
         }

         this.sittingAt = null;
         this.lastSyncedAt = null;
         this.syncedViewers.clear();
      }
   }

   private void removeSittingVehicle(Entity var1) {
      for (UUID var3 : new HashSet<>(this.syncedViewers)) {
         Player var4 = Bukkit.getPlayer(var3);
         if (var4 != null) {
            lc.sendSittingPacket(var1, this.sittingAt, var4, false);
         }
      }

      lc.destroySittingVehicle(var1);
   }

   static {
      try {
         Class.forName($e$1);
      } catch (ClassNotFoundException var1) {
         SUPPORT_SITTABLE = false;
      }
   }
}
