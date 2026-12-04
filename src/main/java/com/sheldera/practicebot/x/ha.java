package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.metadata.FixedMetadataValue;

public abstract class ha implements hb {
   private Entity bfM;

   @Override
   public void create(Location var1, NPC var2) {
      this.bfM = this.createEntity(var1, var2);
      if (var2 != null) {
         this.bfM.setMetadata(bfN, new FixedMetadataValue(NexusCoreAPI.im(), true));
         this.bfM.setMetadata(bfO, new FixedMetadataValue(NexusCoreAPI.im(), var2.mY()));
         this.bfM.setMetadata(bfP, new FixedMetadataValue(NexusCoreAPI.im(), var2.mX()));
      }
   }

   protected abstract Entity createEntity(Location var1, NPC var2);

   @Override
   public void die() {
      if (this.bfM != null) {
         this.bfM.removeMetadata(bfN, NexusCoreAPI.im());
         this.bfM.removeMetadata(bfO, NexusCoreAPI.im());
         this.bfM.removeMetadata(bfP, NexusCoreAPI.im());
         this.bfM = null;
      }
   }

   @Override
   public Entity getBukkitEntity() {
      return this.bfM;
   }

   @Override
   public void remove() {
      if (this.bfM != null) {
         Entity var1 = this.bfM;

         try {
            if (var1 instanceof Player) {
               try {
                  lc.removeFromWorld(var1);
               } catch (IllegalStateException var8) {
                  if (!this.a(var8)) {
                     throw var8;
                  }
               }

               try {
                  lc.remove(var1);
               } catch (IllegalStateException var7) {
                  if (!this.a(var7)) {
                     throw var7;
                  }
               }
            } else {
               var1.remove();
            }
         } finally {
            var1.removeMetadata(bfN, NexusCoreAPI.im());
            var1.removeMetadata(bfO, NexusCoreAPI.im());
            var1.removeMetadata(bfP, NexusCoreAPI.im());
            this.bfM = null;
         }
      }
   }

   private boolean a(IllegalStateException var1) {
      String var2 = var1.getMessage();
      return var2 != null && var2.contains(bfQ);
   }

   @Override
   public void spawn(Location var1, Consumer<Boolean> var2) {
      lc.addEntityToWorld(this.bfM, SpawnReason.CUSTOM, var2);
   }
}
