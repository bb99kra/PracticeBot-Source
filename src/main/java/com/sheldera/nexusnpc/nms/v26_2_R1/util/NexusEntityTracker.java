package com.sheldera.nexusnpc.nms.v26_2_R1.util;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCSeenByPlayerEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.nms.v26_2_R1.entity.EntityHumanNPC;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import java.lang.invoke.MethodHandle;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ChunkMap.TrackedEntity;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.world.entity.Entity;
import org.bukkit.Bukkit;

public class NexusEntityTracker extends TrackedEntity {
   private final Set<UUID> caa;
   final Set<ServerPlayerConnection> cab;
   final Entity cac;
   private static volatile Boolean bRH;
   private static final MethodHandle cad = NMSImpl.SERVER_ENTITY_TRACK_DELTA;
   private static final MethodHandle cae = lc.d(TrackedEntity.class, Entity.class);
   private static final MethodHandle caf = lc.d(TrackedEntity.class, ServerEntity.class);
   private static final MethodHandle cag = lc.d(TrackedEntity.class, int.class);
   private static final MethodHandle cah = lc.c(TrackedEntity.class, int.class);
   private static final MethodHandle cai = lc.c(TrackedEntity.class, Set.class);
   private static final MethodHandle caj = NMSImpl.SERVER_ENTITY_UPDATE_INTERVAL;

   public NexusEntityTracker(ChunkMap var1, Entity var2, int var3, int var4, boolean var5) {
      Objects.requireNonNull(var1);
      super(var1, var2, var3, var4, var5);
      this.caa = ConcurrentHashMap.newKeySet();
      this.cab = this.seenBy;
      this.cac = var2;

      try {
         cai.invoke((NexusEntityTracker)this, (NexusEntityTracker$1)(new NexusEntityTracker$1(this)));
      } catch (Throwable var7) {
         var7.printStackTrace();
      }
   }

   public NexusEntityTracker(ChunkMap var1, TrackedEntity var2) {
      this(var1, b(var2), c(var2), d(var2), a(var2));
   }

   private void a(NPC var1, ServerPlayer var2, Consumer<Boolean> var3) {
      NexusCoreAPI.in().a(var2.getBukkitEntity(), () -> var3.accept(this.a(var1, var2)));
   }

   private boolean a(NPC var1, ServerPlayer var2) {
      if (NPCSeenByPlayerEvent.getHandlerList().getRegisteredListeners().length > 0) {
         NPCSeenByPlayerEvent var3 = new NPCSeenByPlayerEvent(var1, var2.getBukkitEntity());

         try {
            Bukkit.getPluginManager().callEvent(var3);
         } catch (IllegalStateException var6) {
            bRH = true;
            throw var6;
         }

         if (var3.isCancelled()) {
            return true;
         }
      }

      Integer var7 = var1.mU().a(NPC$Metadata.TRACKING_RANGE);
      if (cah != null && var7 != null && var1.mU().b(cak, -1) != var7) {
         try {
            cah.invoke((NexusEntityTracker)this, (Integer)var7);
            var1.mU().a(cak, var7);
         } catch (Throwable var5) {
            var5.printStackTrace();
         }
      }

      return false;
   }

   private void c(ServerPlayer var1) {
      UUID var2 = var1.getUUID();
      if (this.caa.add(var2)) {
         NexusCoreAPI.in().a(var1.getBukkitEntity(), () -> {
            try {
               if (this.cac.isRemoved()) {
                  return;
               }

               if (this.seenBy.contains(var1.connection) || !(this.cac instanceof hz) || !this.a(((hz)this.cac).getNPC(), var1)) {
                  super.updatePlayer(var1);
                  return;
               }
            } finally {
               this.caa.remove(var2);
            }
         });
      }
   }

   public void removePlayer(ServerPlayer var1) {
      if (!(var1 instanceof EntityHumanNPC)) {
         if (!SpigotUtil.oF()) {
            super.removePlayer(var1);
         } else {
            NexusCoreAPI.in().a(var1.getBukkitEntity(), () -> a(this, var1));
         }
      }
   }

   public void updatePlayer(ServerPlayer var1) {
      if (!(var1 instanceof EntityHumanNPC)) {
         if (SpigotUtil.oF()) {
            this.c(var1);
         } else if (!this.cac.isRemoved() && !this.seenBy.contains(var1.connection) && this.cac instanceof hz) {
            NPC var2 = ((hz)this.cac).getNPC();
            if (bRH == null) {
               bRH = !Bukkit.isPrimaryThread();
            }

            this.a(var2, var1, var2x -> {
               if (!var2x) {
                  super.updatePlayer(var1);
               }
            });
         } else {
            super.updatePlayer(var1);
         }
      }
   }

   public static Collection<org.bukkit.entity.Entity> getSeenBy(TrackedEntity var0) {
      return var0.seenBy.stream().map(var0x -> var0x.getPlayer().getBukkitEntity()).collect(Collectors.toSet());
   }

   static void a(TrackedEntity var0, NexusEntityTracker var1) {
      var1.cab.addAll(var0.seenBy);
   }

   private static boolean a(TrackedEntity var0) {
      try {
         return (boolean)cad.invoke((Object)(Object)caf.invoke((TrackedEntity)var0));
      } catch (Throwable var2) {
         var2.printStackTrace();
         return false;
      }
   }

   private static Entity b(TrackedEntity var0) {
      try {
         return (Entity)cae.invoke((TrackedEntity)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   private static int c(TrackedEntity var0) {
      try {
         return (Integer)cag.invoke((TrackedEntity)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return 0;
      }
   }

   private static int d(TrackedEntity var0) {
      try {
         return (int)caj.invoke((Object)(Object)caf.invoke((TrackedEntity)var0));
      } catch (Throwable var2) {
         var2.printStackTrace();
         return 0;
      }
   }
}
