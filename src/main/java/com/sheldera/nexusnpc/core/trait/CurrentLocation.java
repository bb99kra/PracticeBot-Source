package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.LocationPersister$LazilyLoadedLocation;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.kS;
import com.sheldera.practicebot.x.lc;
import java.util.UUID;
import org.bukkit.Location;

@TraitName("location")
public class CurrentLocation extends Trait {
   @Persist
   private float bodyYaw = Float.NaN;
   @Persist(
      value = "",
      required = true
   )
   private Location location = new Location(null, 0.0, 0.0, 0.0);

   public CurrentLocation() {
      super($e$0);
   }

   public float getBodyYaw() {
      return this.bodyYaw;
   }

   public kS getChunkCoord() {
      return new kS(this.getWorldUUID(), this.location.getBlockX() >> 4, this.location.getBlockZ() >> 4);
   }

   public Location getLocation() {
      return this.location.getWorld() == null ? null : this.location.clone();
   }

   public UUID getWorldUUID() {
      if (this.location.getWorld() == null) {
         return this.location instanceof LocationPersister$LazilyLoadedLocation ? ((LocationPersister$LazilyLoadedLocation)this.location).getWorldUUID() : null;
      } else {
         return this.location.getWorld().getUID();
      }
   }

   @Override
   public void load(DataKey var1) {
      var1.B($e$1);
   }

   @Override
   public void onSpawn() {
      if (!Float.isNaN(this.bodyYaw)) {
         lc.setBodyYaw(this.npc.jw(), this.bodyYaw);
      }
   }

   @Override
   public void run() {
      if (this.npc.nv()) {
         this.location = this.npc.jw().getLocation(this.location);
         this.bodyYaw = lc.getYaw(this.npc.jw());
      }
   }

   public void setLocation(Location var1) {
      this.location = var1.clone();
   }

   @Override
   public String toString() {
      return $e$2 + this.location + $e$3;
   }
}
