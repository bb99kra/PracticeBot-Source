package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.iU;
import com.sheldera.practicebot.x.iV;
import com.sheldera.practicebot.x.iX;
import com.sheldera.practicebot.x.iY;
import com.sheldera.practicebot.x.lc;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

@TraitName("rotationtrait")
public class RotationTrait extends Trait {
   @Persist(
      nG = true
   )
   private final iX globalParameters = new iX();
   private final iY globalSession = new iY(this, this.globalParameters);
   private List<iV> packetSessions = Lists.newCopyOnWriteArrayList();
   private final Map<UUID, iV> packetSessionsByUUID = Maps.newConcurrentMap();

   public RotationTrait() {
      super($e$0);
   }

   public void clearPacketSessions() {
      this.packetSessions.clear();
      this.packetSessionsByUUID.clear();
   }

   public iV createPacketSession(iX var1) {
      if (var1.filter == null) {
         throw new IllegalStateException();
      } else {
         iY var2 = new iY(this, var1);
         iV var3 = new iV(var2);
         if (var1.bpp != null) {
            for (UUID var5 : var1.bpp) {
               this.packetSessionsByUUID.put(var5, var3);
            }
         } else {
            this.packetSessions.add(var3);
         }

         return var3;
      }
   }

   public Location getEyeLocation() {
      return this.npc.jw() instanceof LivingEntity ? ((LivingEntity)this.npc.jw()).getEyeLocation() : this.npc.jw().getLocation();
   }

   public iX getGlobalParameters() {
      return this.globalParameters;
   }

   public iV getPacketSession(Player var1) {
      iV var2 = this.packetSessionsByUUID.get(var1.getUniqueId());
      if (var2 != null && var2.bpk != null) {
         return var2;
      } else {
         for (iV var4 : this.packetSessions) {
            if (var4.ab(var1) && var4.bpk != null) {
               return var4;
            }
         }

         return null;
      }
   }

   public iY getPhysicalSession() {
      return this.globalSession;
   }

   public void resetPlayerToPhysicalSession(UUID var1) {
      iV var2 = this.packetSessionsByUUID.remove(var1);
      if (var2 != null && this.npc.nv()) {
         var2.px();
         Player var3 = Bukkit.getPlayer(var1);
         if (var3 != null) {
            lc.b(this.npc.jw(), ImmutableList.of(var3));
            Messaging.d($e$1, var1);
         }
      }
   }

   @Override
   public void run() {
      if (this.npc.nv()) {
         if (this.npc.mU().a(NPC$Metadata.RESET_PITCH_ON_TICK, false)) {
            lc.setPitch(this.npc.jw(), 0.0F);
         }

         HashSet var1 = Sets.newHashSet();

         for (iV var3 : Iterables.concat(this.packetSessions, this.packetSessionsByUUID.values())) {
            if (!var1.contains(var3)) {
               var1.add(var3);
               var3.k(this.npc.jw());
            }
         }

         this.packetSessions = this.packetSessions.stream().filter(var0 -> var0.isActive()).collect(Collectors.toCollection(CopyOnWriteArrayList::new));
         this.packetSessionsByUUID.values().removeIf(var0 -> !var0.isActive());
         if (!this.npc.jn().isNavigating()) {
            this.globalSession.a(new iU(this.npc.jw()));
         }
      }
   }

   public static float clamp(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }
}
