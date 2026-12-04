package com.sheldera.nexusnpc.nms.v1_21_R7.util;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCSeenByPlayerEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.nms.v1_21_R7.entity.EntityHumanNPC;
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
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.server.level.PlayerChunkMap;
import net.minecraft.server.level.PlayerChunkMap.EntityTracker;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.world.entity.Entity;
import org.bukkit.Bukkit;

public class NexusEntityTracker extends EntityTracker {
   private final Set<UUID> bRE;
   final Set<ServerPlayerConnection> bRF;
   final Entity bRG;
   private static volatile Boolean bRH;
   private static final MethodHandle bRI = NMSImpl.SERVER_ENTITY_TRACK_DELTA;
   private static final MethodHandle bRJ = lc.d(EntityTracker.class, Entity.class);
   private static final MethodHandle bRK = lc.d(EntityTracker.class, EntityTrackerEntry.class);
   private static final MethodHandle bRL = lc.d(EntityTracker.class, int.class);
   private static final MethodHandle bRM = lc.c(EntityTracker.class, int.class);
   private static final MethodHandle bRN = lc.c(EntityTracker.class, Set.class);
   private static final MethodHandle bRO = NMSImpl.SERVER_ENTITY_UPDATE_INTERVAL;

   public NexusEntityTracker(PlayerChunkMap var1, Entity var2, int var3, int var4, boolean var5) {
      Objects.requireNonNull(var1);
      super(var1, var2, var3, var4, var5);
      this.bRE = ConcurrentHashMap.newKeySet();
      this.bRF = this.f;
      this.bRG = var2;

      try {
         bRN.invoke((NexusEntityTracker)this, (NexusEntityTracker$1)(new NexusEntityTracker$1(this)));
      } catch (Throwable var7) {
         var7.printStackTrace();
      }
   }

   public NexusEntityTracker(PlayerChunkMap var1, EntityTracker var2) {
      this(var1, b(var2), c(var2), d(var2), a(var2));
   }

   private void a(NPC var1, EntityPlayer var2, Consumer<Boolean> var3) {
      NexusCoreAPI.in().a(var2.getBukkitEntity(), () -> var3.accept(this.a(var1, var2)));
   }

   private boolean a(NPC var1, EntityPlayer var2) {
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
      if (bRM != null && var7 != null && var1.mU().b(bRP, -1) != var7) {
         try {
            bRM.invoke((NexusEntityTracker)this, (Integer)var7);
            var1.mU().a(bRP, var7);
         } catch (Throwable var5) {
            var5.printStackTrace();
         }
      }

      return false;
   }

   private void d(EntityPlayer var1) {
      UUID var2 = var1.cY();
      if (this.bRE.add(var2)) {
         NexusCoreAPI.in().a(var1.getBukkitEntity(), () -> {
            try {
               if (this.bRG.eh()) {
                  return;
               }

               if (this.f.contains(var1.g) || !(this.bRG instanceof hz) || !this.a(((hz)this.bRG).getNPC(), var1)) {
                  super.b(var1);
                  return;
               }
            } finally {
               this.bRE.remove(var2);
            }
         });
      }
   }

   public void a(EntityPlayer var1) {
      if (!(var1 instanceof EntityHumanNPC)) {
         if (!SpigotUtil.oF()) {
            super.a(var1);
         } else {
            NexusCoreAPI.in().a(var1.getBukkitEntity(), () -> a(this, var1));
         }
      }
   }

   public void b(EntityPlayer var1) {
      if (!(var1 instanceof EntityHumanNPC)) {
         if (SpigotUtil.oF()) {
            this.d(var1);
         } else if (!this.bRG.eh() && !this.f.contains(var1.g) && this.bRG instanceof hz) {
            NPC var2 = ((hz)this.bRG).getNPC();
            if (bRH == null) {
               bRH = !Bukkit.isPrimaryThread();
            }

            this.a(var2, var1, var2x -> {
               if (!var2x) {
                  super.b(var1);
               }
            });
         } else {
            super.b(var1);
         }
      }
   }

   public static Collection<org.bukkit.entity.Entity> getSeenBy(EntityTracker var0) {
      return var0.f.stream().map(var0x -> var0x.p().getBukkitEntity()).collect(Collectors.toSet());
   }

   static void a(EntityTracker var0, NexusEntityTracker var1) {
      var1.bRF.addAll(var0.f);
   }

   private static boolean a(EntityTracker var0) {
      try {
         return (boolean)bRI.invoke((Object)(Object)bRK.invoke((EntityTracker)var0));
      } catch (Throwable var2) {
         var2.printStackTrace();
         return false;
      }
   }

   private static Entity b(EntityTracker var0) {
      try {
         return (Entity)bRJ.invoke((EntityTracker)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   private static int c(EntityTracker var0) {
      try {
         return (Integer)bRL.invoke((EntityTracker)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return 0;
      }
   }

   private static int d(EntityTracker var0) {
      try {
         return (int)bRO.invoke((Object)(Object)bRK.invoke((EntityTracker)var0));
      } catch (Throwable var2) {
         var2.printStackTrace();
         return 0;
      }
   }
}
