package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import java.util.UUID;
import org.bukkit.entity.Entity;

@TraitName("mounttrait")
public class MountTrait extends Trait {
   private UUID currentMount;
   @Persist("mountedon")
   private UUID uuid;

   public MountTrait() {
      super($e$0);
   }

   public void checkMounted() {
      if (this.uuid != null && !this.uuid.equals(this.currentMount)) {
         NPC var1 = NexusCoreAPI.il().o(this.uuid);
         if (var1 != null && var1.nv()) {
            lc.mount(var1.jw(), this.npc.jw());
            this.currentMount = this.uuid;
         }
      }
   }

   public UUID getMountedOn() {
      return this.currentMount;
   }

   @Override
   public void onDespawn() {
      if (this.currentMount != null) {
         this.npc.jw().leaveVehicle();
         this.currentMount = null;
      }
   }

   @Override
   public void onRemove() {
      this.onDespawn();
   }

   @Override
   public void run() {
      if (this.npc.nv()) {
         Entity var1 = lc.getVehicle(this.npc.jw());
         if (var1 == null && this.currentMount != null) {
            this.currentMount = null;
         } else if (var1 instanceof hz) {
            this.setMountedOn(((hz)var1).getNPC().iE());
         }

         this.checkMounted();
      }
   }

   public void setMountedOn(UUID var1) {
      this.uuid = var1;
      if (this.npc.nv()) {
         this.checkMounted();
      }
   }

   public void unmount() {
      if (this.currentMount != null) {
         this.onDespawn();
         this.uuid = null;
      }
   }
}
