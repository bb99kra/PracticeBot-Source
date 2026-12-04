package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Mob;

@TraitName("targetable")
public class TargetableTrait extends Trait {
   @Persist
   private Boolean targetable;
   private Set<UUID> targeters;
   private static boolean SUPPORTS_GET_ENTITY = true;

   public TargetableTrait() {
      super($e$0);
   }

   public void addTargeter(UUID var1) {
      if (this.targeters == null) {
         this.targeters = new HashSet<>();
      }

      this.targeters.add(var1);
   }

   public void clearTargeters() {
      if (this.targeters != null) {
         if (SUPPORTS_GET_ENTITY) {
            for (UUID var2 : this.targeters) {
               Entity var3 = Bukkit.getEntity(var2);
               if (var3 instanceof Mob && var3.isValid()) {
                  ((Mob)var3).setTarget(null);
               }
            }
         }

         this.targeters = null;
      }
   }

   public boolean isTargetable() {
      return this.targetable == null ? !this.npc.nt() : this.targetable;
   }

   @Override
   public void onDespawn() {
      this.clearTargeters();
   }

   public void removeTargeter(UUID var1) {
      if (this.targeters != null) {
         this.targeters.remove(var1);
      }
   }

   public void setTargetable(boolean var1) {
      if (!Boolean.valueOf(var1).equals(this.targetable)) {
         this.targetable = var1;
         if (!var1) {
            this.clearTargeters();
         }
      }
   }

   static {
      try {
         Bukkit.class.getMethod($e$1, UUID.class);
      } catch (NoSuchMethodException var1) {
         SUPPORTS_GET_ENTITY = false;
      }
   }
}
