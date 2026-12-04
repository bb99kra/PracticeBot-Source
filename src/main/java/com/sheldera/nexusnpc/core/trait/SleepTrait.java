package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.iD;
import com.sheldera.practicebot.x.lc;
import org.bukkit.Location;
import org.bukkit.block.Bed;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;

@TraitName("sleeptrait")
public class SleepTrait extends Trait {
   @Persist
   private Location at;
   private boolean sleeping;
   private static Boolean SUPPORT_BLOCKDATA = null;

   public SleepTrait() {
      super($e$0);
   }

   public boolean isSleeping() {
      return this.sleeping;
   }

   @Override
   public void onDespawn() {
      this.npc.l(EntityPoseTrait.class).setPose(null);
      this.sleeping = false;
   }

   @Override
   public void run() {
      if (this.npc.nv()) {
         if (this.at == null) {
            if (this.sleeping) {
               this.wakeup();
            }
         } else if (!this.sleeping) {
            if (this.npc.jw() instanceof Player) {
               Player var1 = (Player)this.npc.jw();
               if (SUPPORT_BLOCKDATA) {
                  try {
                     if (!(this.at.getBlock().getBlockData() instanceof Bed) && !(this.at.getBlock().getState() instanceof Bed)) {
                        lc.sleep(var1, true);
                     } else {
                        var1.sleep(this.at, true);
                     }
                  } catch (Throwable var3) {
                     SUPPORT_BLOCKDATA = false;
                     lc.sleep(var1, true);
                  }
               } else {
                  lc.sleep(var1, true);
               }

               this.npc.l(EntityPoseTrait.class).setPose(iD.SLEEPING);
               this.sleeping = true;
            } else if (this.npc.jw() instanceof Villager) {
               this.sleeping = ((Villager)this.npc.jw()).sleep(this.at);
            }
         }
      }
   }

   public void setSleeping(Location var1) {
      this.at = var1 != null ? var1.clone() : null;
      this.wakeup();
   }

   private void wakeup() {
      this.npc.l(EntityPoseTrait.class).setPose(null);
      if (this.npc.jw() instanceof Player) {
         lc.sleep((Player)this.npc.jw(), false);
      } else if (this.npc.jw() instanceof Villager) {
         ((Villager)this.npc.jw()).wakeup();
      }

      this.sleeping = false;
   }

   static {
      try {
         Block.class.getMethod($e$1);
         SUPPORT_BLOCKDATA = true;
      } catch (SecurityException | NoSuchMethodException var1) {
         SUPPORT_BLOCKDATA = false;
      }
   }
}
