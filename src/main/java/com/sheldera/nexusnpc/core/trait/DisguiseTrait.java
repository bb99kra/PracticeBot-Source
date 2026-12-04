package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.hb;
import com.sheldera.practicebot.x.hc;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

@TraitName("disguise")
public class DisguiseTrait extends Trait {
   private hb synthetic;
   @Persist
   private EntityType type;

   public DisguiseTrait() {
      super($e$0);
   }

   public void disguiseAsType(EntityType var1) {
      this.type = var1;
      if (this.npc.nv()) {
         this.npc.a(DespawnReason.PENDING_RESPAWN);
         this.npc.i(this.npc.nr());
      }
   }

   public Entity getCosmeticEntity() {
      return this.type != null && this.synthetic != null ? this.synthetic.getBukkitEntity() : null;
   }

   public EntityType getDisguiseType() {
      return this.type;
   }

   @Override
   public void onDespawn() {
      this.synthetic = null;
   }

   @Override
   public void onSpawn() {
      if (this.type != null) {
         this.synthetic = hc.f(this.type);
         this.synthetic.create(this.npc.jw().getLocation(), this.npc);
      }
   }
}
