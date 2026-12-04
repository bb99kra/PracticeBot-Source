package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.LocationLookup$PerPlayerMetadata;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class iS implements hb {
   private final hb bpe;

   public iS(PacketNPC var1, hb var2) {
      this.bpf = var1;
      this.bpe = var2;
   }

   @Override
   public void create(Location var1, NPC var2) {
      this.bpe.create(var1, var2);
   }

   @Override
   public void die() {
      this.bpe.die();
      if (this.bpf.spawned) {
         lk.w(this.getBukkitEntity());
         LocationLookup$PerPlayerMetadata var1 = NexusCoreAPI.ii().a(bpg, null);
         this.bpf.packetTracker.unlinkAll(var2 -> var1.c(var2.getUniqueId(), PacketNPC.access$000(this.bpf).iE().toString()));
         this.bpf.spawned = false;
      }
   }

   @Override
   public Entity getBukkitEntity() {
      return this.bpe.getBukkitEntity();
   }

   @Override
   public void remove() {
      if (this.bpf.spawned) {
         lk.w(this.getBukkitEntity());
         LocationLookup$PerPlayerMetadata var1 = NexusCoreAPI.ii().a(bpg, null);
         this.bpf.packetTracker.unlinkAll(var2 -> var1.c(var2.getUniqueId(), PacketNPC.access$100(this.bpf).iE().toString()));
         this.bpe.remove();
         this.bpf.spawned = false;
      }
   }

   @Override
   public void spawn(Location var1, Consumer<Boolean> var2) {
      lc.setLocationDirectly(this.bpe.getBukkitEntity(), var1);
      lk.x(this.getBukkitEntity());
      var2.accept(true);
   }
}
