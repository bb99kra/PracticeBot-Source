package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class hT {
   final Map<hZ, Void> bmg = Collections.synchronizedMap(new WeakHashMap<>(25));
   final Map<UUID, hX> bmh = new ConcurrentHashMap<>(Math.max(128, Math.min(1024, Bukkit.getMaxPlayers() / 2)));
   final hW bmi = new hW();
   private static final float bmj = 70.0F;
   private static final int bmk = 25;
   static boolean bml = false;

   public hT() {
      this.bmi.a(NexusCoreAPI.im(), 1L, 1L);
      new hV(this).a(NexusCoreAPI.im(), 3L, 7L);
   }

   private boolean a(Player var1, hZ var2, boolean var3) {
      LivingEntity var4 = var2.getBukkitEntity();
      if (var4 != null && var1.canSee(var4) && var1.getWorld().equals(var4.getWorld())) {
         Location var5 = var1.getLocation();
         Location var6 = var4.getLocation();
         if (var5.distance(var6) > var2.getNPC().mU().a(NPC$Metadata.TRACKING_RANGE, gw.NPC_SKIN_VIEW_DISTANCE.asInt()).intValue()) {
            return false;
         } else if (var3) {
            double var7 = var6.getX() - var5.getX();
            double var9 = var6.getZ() - var5.getZ();
            double var11 = Math.atan2(var7, var9);
            float var13 = lp.o(-((float)Math.toDegrees(var11)));
            float var14 = lp.o(var5.getYaw());
            float var15 = lp.o(var14 + 70.0F);
            float var16 = lp.o(var14 - 70.0F);
            if (var15 == -180.0 && var14 > 0.0F) {
               var15 = 0.0F;
            }

            boolean var17;
            if (!(var14 - 90.0F < -180.0F) && !(var14 + 90.0F > 180.0F)) {
               var17 = var13 < var16 || var13 > var15;
            } else {
               var17 = var13 > var16 && var13 < var15;
            }

            return var17;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private Iterable<NPC> oT() {
      return Iterables.filter(Iterables.concat(NexusCoreAPI.ik()), Objects::nonNull);
   }

   List<hZ> a(Player var1, boolean var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      hX var5 = this.a(var1, var2);

      for (NPC var7 : this.oT()) {
         hZ var8 = this.bq(var7);
         if (var8 != null && (!var3 || !var5.bmB.contains(var8)) && this.a(var1, var8, var3)) {
            var4.add(var8);
         }
      }

      return var4;
   }

   void a(Player var1, Collection<hZ> var2) {
      hX var3 = this.a(var1, false);
      ArrayList var4;
      synchronized (this.bmg) {
         var4 = new ArrayList<>(this.bmg.keySet());
      }

      for (hZ var6 : var4) {
         if (!var3.bmB.contains(var6) && this.a(var1, var6, true)) {
            var2.add(var6);
         }
      }
   }

   @Nullable
   private hZ bq(NPC var1) {
      Entity var2 = var1.getCosmeticEntity();
      if (var2 != null && !var2.getType().name().equals(bmm)) {
         return var2 instanceof hZ ? (hZ)var2 : null;
      } else {
         return null;
      }
   }

   hX a(Player var1, boolean var2) {
      hX var3 = this.bmh.computeIfAbsent(var1.getUniqueId(), var1x -> new hX(var1));
      if (var2) {
         var3.y(var1);
      }

      return var3;
   }

   public void br(NPC var1) {
      Objects.requireNonNull(var1);
      this.bmh.remove(var1.iE());
      hZ var2 = this.bq(var1);
      if (var2 != null) {
         this.bmg.remove(var2);

         for (hX var4 : this.bmh.values()) {
            var4.bmB.remove(var2);
         }
      }
   }

   public void bs(NPC var1) {
      Objects.requireNonNull(var1);
      hZ var2 = this.bq(var1);
      if (var2 != null) {
         this.bmg.put(var2, null);
      }
   }

   public void bt(NPC var1) {
      Objects.requireNonNull(var1);
      hZ var2 = this.bq(var1);
      if (var2 != null) {
         this.bmg.remove(var2);
      }
   }

   public void bu(NPC var1) {
      hZ var2 = this.bq(var1);
      if (var2 != null) {
         this.e(var2);
      }
   }

   public void x(Player var1) {
      hX var2 = this.bmh.get(var1.getUniqueId());
      if (var2 != null && var2.aa(var1)) {
         this.a(var1, 10L, false);
      }
   }

   public void removePlayer(UUID var1) {
      Objects.requireNonNull(var1);
      this.bmh.remove(var1);
   }

   public void reset() {
      this.bmg.clear();
      this.bmh.clear();
   }

   private void e(hZ var1) {
      LivingEntity var2 = var1.getBukkitEntity();
      if (var2 != null && var2.isValid()) {
         double var3 = var1.getNPC().mU().a(NPC$Metadata.TRACKING_RANGE, gw.NPC_SKIN_VIEW_DISTANCE.asInt()).intValue();
         Location var5 = var2.getLocation();

         for (Player var8 : var2.getWorld().getPlayers()) {
            if (!var8.hasMetadata(bmn)) {
               Location var9 = var8.getLocation();
               if (var9.getWorld() == var5.getWorld() && !(var9.distance(var5) > var3)) {
                  hX var10 = this.bmh.get(var8.getUniqueId());
                  if (var10 != null) {
                     var10.y(var8);
                  }
               }
            }
         }
      }
   }

   public void a(Player var1, long var2, boolean var4) {
      if (!var1.hasMetadata(bmn)) {
         new hU(this, var1, var4, var2).a(NexusCoreAPI.im(), var1, null, var2);
      }
   }

   static {
      try {
         Location.class.getMethod(bmo);
         bml = true;
      } catch (SecurityException | NoSuchMethodException var1) {
      }
   }
}
