package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.AttributeTrait;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;

class hf implements Consumer<Runnable> {
   private int timer;

   hf(he var1, Location var2, SpawnReason var3, Consumer var4) {
      this.bgZ = var2;
      this.bha = var3;
      this.bhb = var4;
      this.bhc = var1;
   }

   public void l(Runnable var1) {
      if (this.bhc.jw() != null && (this.bhc.o(PacketNPC.class) || this.bhc.jw().isValid())) {
         Entity var2 = this.bhc.jw();
         NPCSpawnEvent var3 = new NPCSpawnEvent(this.bhc, this.bgZ, this.bha);
         Bukkit.getPluginManager().callEvent(var3);
         if (var3.isCancelled()) {
            Messaging.d(bhg, this.bhc, bhh + this.bha, bhi);
            this.bhc.bgb.remove();
            var1.run();
         } else {
            lc.s(var2);
            this.bhc.mU().c(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS);
            this.bhc.l(Spawned.class).setSpawned(true);
            this.bhc.l(CurrentLocation.class).setLocation(this.bgZ);
            this.bhc.bgf.onSpawn();
            he.a(this.bhc).forEach(var1x -> {
               try {
                  var1x.onSpawn();
               } catch (Throwable var3x) {
                  Messaging.b(bhn, var1x.getName(), this.bhc.mY());
                  var3x.printStackTrace();
               }
            });
            EntityType var4 = var2.getType();
            if (var4.isAlive()) {
               LivingEntity var5 = (LivingEntity)var2;
               var5.setRemoveWhenFarAway(false);
               if ((var4 == EntityType.PLAYER || lp.h(var4))
                  && (
                     he.SUPPORT_ATTRIBUTES && !this.bhc.o(AttributeTrait.class)
                        || !this.bhc.m(AttributeTrait.class).hasAttribute(SpigotUtil.a(Registry.ATTRIBUTE, bhj, bhk))
                  )) {
                  lc.setStepHeight(var2, 1.0F);
               }

               if (var4 == EntityType.PLAYER) {
                  lk.x(var2);
                  if (he.SUPPORT_ATTRIBUTES && SpigotUtil.a(Registry.ATTRIBUTE, bhl) != null) {
                     ((LivingEntity)var2).getAttribute(Attribute.WAYPOINT_TRANSMIT_RANGE).setBaseValue(0.0);
                  }
               }

               var5.setNoDamageTicks(this.bhc.mU().a(NPC$Metadata.SPAWN_NODAMAGE_TICKS, gw.DEFAULT_SPAWN_NODAMAGE_DURATION.asTicks()));
            }

            if (this.bhc.ne() && !this.bhc.o(HologramTrait.class)) {
               this.bhc.k(HologramTrait.class);
            }

            this.bhc.pE();
            this.bhc.pC();
            this.bhc.pD();
            this.bhc.pF();
            Messaging.d(bhm, this.bhc, bhh + this.bha);
            var1.run();
            if (this.bhb != null) {
               this.bhb.accept(var2);
            }
         }
      } else {
         if (this.timer++ > gw.ENTITY_SPAWN_WAIT_DURATION.asTicks()) {
            Messaging.d(bhd, this.bhc, bhe, this.timer, bhf);
            this.bhc.bgb.remove();
            var1.run();
            Bukkit.getPluginManager().callEvent(new gg(this.bhc, this.bgZ));
         }
      }
   }
}
