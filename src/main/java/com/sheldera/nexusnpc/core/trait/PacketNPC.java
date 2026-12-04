package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.LocationLookup$PerPlayerMetadata;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.RemoveReason;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.hb;
import com.sheldera.practicebot.x.iS;
import com.sheldera.practicebot.x.kV;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ls;
import org.bukkit.entity.Player;

@TraitName("packet")
public class PacketNPC extends Trait {
   public kV packetTracker;
   public boolean spawned = false;

   public PacketNPC() {
      super($e$0);
   }

   public kV getPacketTracker() {
      return this.packetTracker;
   }

   @Override
   public void onRemove(RemoveReason var1) {
      if (var1 == RemoveReason.REMOVAL) {
         this.npc.a(DespawnReason.PENDING_RESPAWN);
         NexusCoreAPI.in().b(this.npc.nr(), () -> {
            if (this.npc.nr() != null) {
               this.npc.a(this.npc.nr(), SpawnReason.RESPAWN);
            }
         });
      }
   }

   @Override
   public void onSpawn() {
      this.packetTracker = lc.o(this.npc.jw());
      this.spawned = true;
   }

   @Override
   public void run() {
      if (this.spawned) {
         if (ls.c1(this.npc)) {
            LocationLookup$PerPlayerMetadata var1 = NexusCoreAPI.ii().a($e$1, null);

            for (Player var3 : NexusCoreAPI.ii().y(this.npc)) {
               if (!var1.b(var3.getUniqueId(), this.npc.iE().toString())) {
                  this.packetTracker.link(var3);
                  var1.a(var3.getUniqueId(), this.npc.iE().toString(), true);
               }
            }

            this.packetTracker.run();
         }
      }
   }

   public hb wrap(hb var1) {
      return (hb)(!(var1 instanceof iS) ? new iS(this, var1) : var1);
   }
}
