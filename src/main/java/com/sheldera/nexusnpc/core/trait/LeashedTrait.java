package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LeashHitch;
import org.bukkit.entity.LivingEntity;

@TraitName("leashedtrait")
public class LeashedTrait extends Trait {
   @Persist
   private Location leashedLocation;
   @Persist
   private UUID leashedTo;

   public LeashedTrait() {
      super($e$0);
   }

   @Override
   public void onSpawn() {
      if (this.npc.jw().getType().isAlive()) {
         LivingEntity var1 = (LivingEntity)this.npc.jw();
         Entity var2;
         if (this.leashedTo != null && (var2 = Bukkit.getEntity(this.leashedTo)) != null) {
            var1.setLeashHolder(var2);
         }

         if (this.leashedLocation != null) {
            LeashHitch var3 = this.npc.jw().getWorld().spawn(this.leashedLocation, LeashHitch.class);
            if (var3 != null) {
               var1.setLeashHolder(var3);
            }
         }
      }
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.jw().getType().isAlive() && !this.npc.mU().a(NPC$Metadata.LEASH_PROTECTED, this.npc.nt())) {
         LivingEntity var1 = (LivingEntity)this.npc.jw();
         if (var1.isLeashed()) {
            Entity var2 = var1.getLeashHolder();
            if (var2 instanceof LeashHitch) {
               if (this.leashedLocation == null) {
                  this.leashedLocation = var2.getLocation();
               } else if (this.leashedLocation != null
                  && (this.leashedLocation.getWorld() != var2.getLocation().getWorld() || var2.getLocation().distanceSquared(this.leashedLocation) > 1.0)) {
                  this.leashedLocation = var2.getLocation();
               }

               this.leashedTo = null;
            } else {
               this.leashedLocation = null;
               this.leashedTo = var2.getUniqueId();
            }
         }
      }
   }
}
