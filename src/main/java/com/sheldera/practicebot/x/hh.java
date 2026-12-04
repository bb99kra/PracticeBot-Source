package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.NexusPlugin;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCCreateEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.npc.RemoveReason;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

public class hh implements NPCRegistry {
   private final String bhp;
   final Map<Integer, NPC> bhq = new ConcurrentHashMap<>();
   private final NexusPlugin bhr;
   private final NPCDataStore bhs;
   final Map<UUID, NPC> bht = Maps.newConcurrentMap();

   public hh(NPCDataStore var1, NexusPlugin var2) {
      this(var1, var2, "");
   }

   public hh(NPCDataStore var1, NexusPlugin var2, String var3) {
      this.bhs = var1;
      this.bhr = var2;
      this.bhp = var3;
   }

   @Override
   public NPC a(EntityType var1, String var2) {
      return this.a(var1, UUID.randomUUID(), this.pH(), var2);
   }

   @Override
   public NPC a(EntityType var1, String var2, Location var3) {
      NPC var4 = this.a(var1, var2);
      var4.a(var3, SpawnReason.PLUGIN);
      return var4;
   }

   @Override
   public NPC a(EntityType var1, UUID var2, int var3, String var4) {
      Objects.requireNonNull(var4, bhu);
      Objects.requireNonNull(var1, bhv);
      he var5 = new he(var2, var3, var4, hc.f(var1), this, this.bhr);
      var5.l(MobType.class).setType(var1);
      this.bhq.put(var3, var5);
      this.bht.put(var5.iE(), var5);
      Bukkit.getPluginManager().callEvent(new NPCCreateEvent(var5));
      if (var1 == EntityType.ARMOR_STAND && !var5.o(ArmorStandTrait.class)) {
         var5.k(ArmorStandTrait.class);
      }

      if (gw.DEFAULT_LOOK_CLOSE.asBoolean()) {
         var5.k(LookClose.class);
      }

      return var5;
   }

   @Override
   public NPC a(EntityType var1, String var2, ItemStack var3) {
      NPC var4 = this.a(var1, var2);
      if (!var1.name().equals(bhw)
         && !var1.name().equals(bhx)
         && !var1.name().contains(bhy)
         && !var1.name().equals(bhz)
         && var1 != EntityType.FALLING_BLOCK
         && var1 != EntityType.ITEM_FRAME
         && !var1.name().equals(bhA)
         && !var1.name().equals(bhB)
         && !var1.name().equals(bhC)) {
         throw new UnsupportedOperationException(bhD);
      } else {
         var4.mU().b(NPC$Metadata.ITEM_AMOUNT, var3.getAmount());
         var4.mU().b(NPC$Metadata.ITEM_ID, var3.getType().name());
         var4.mU().b(NPC$Metadata.ITEM_DATA, var3.getData().getData());
         var4.k(() -> var3.clone());
         return var4;
      }
   }

   @Override
   public void aj(NPC var1) {
      var1.a(DespawnReason.REMOVAL);
      this.bhq.remove(var1.mY());
      this.bht.remove(var1.iE());
      if (this.bhs != null) {
         this.bhs.ah(var1);
      }
   }

   @Override
   public void nz() {
      Iterator var1 = this.iterator();

      while (var1.hasNext()) {
         NPC var2 = (NPC)var1.next();
         var2.a(DespawnReason.REMOVAL);

         for (Trait var4 : var2.nd()) {
            HandlerList.unregisterAll(var4);
            var4.onRemove(RemoveReason.REMOVAL);
         }

         var1.remove();
         if (this.bhs != null) {
            this.bhs.ah(var2);
         }
      }
   }

   @Override
   public void b(DespawnReason var1) {
      for (Iterator var2 = this.iterator(); var2.hasNext(); var2.remove()) {
         NPC var3 = (NPC)var2.next();

         try {
            var3.a(var1);
         } catch (Throwable var5) {
            var5.printStackTrace();
         }
      }
   }

   private int pH() {
      return this.bhs.a(this);
   }

   @Override
   public NPC N(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException(bhE);
      } else {
         return this.bhq.get(var1);
      }
   }

   @Override
   public NPC h(UUID var1) {
      if (var1.version() == 2) {
         long var2 = var1.getMostSignificantBits();
         var2 &= -8193L;
         var2 |= 16384L;
         var1 = new UUID(var2, var1.getLeastSignificantBits());
      }

      return this.bht.get(var1);
   }

   @Override
   public NPC o(UUID var1) {
      if (var1.version() == 2) {
         long var2 = var1.getMostSignificantBits();
         var2 &= -8193L;
         var2 |= 16384L;
         var1 = new UUID(var2, var1.getLeastSignificantBits());
      }

      NPC var8 = this.h(var1);
      if (var8 != null) {
         return var8;
      } else {
         for (NPCRegistry var4 : NexusCoreAPI.ik()) {
            if (var4 != this) {
               NPC var5 = var4.h(var1);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   @Override
   public String jx() {
      return this.bhp;
   }

   @Override
   public NPC e(Entity var1) {
      return var1 instanceof hz ? ((hz)var1).getNPC() : null;
   }

   @Override
   public boolean f(Entity var1) {
      return this.e(var1) != null;
   }

   @Override
   public Iterator<NPC> iterator() {
      return new hi(this);
   }

   @Override
   public void nA() {
      this.bhs.c(this);
      this.bhs.nn();
   }

   @Override
   public Iterable<NPC> nB() {
      ArrayList var1 = new ArrayList<>(this.bhq.values());
      var1.sort(Comparator.comparing(NPC::mY));
      return var1;
   }
}
