package com.sheldera.nexusnpc.api;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.x.ai;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.function.BiConsumer;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.potion.PotionEffectType;

public class LocationLookup extends SchedulerRunnable {
   private final Map<String, LocationLookup$PerPlayerMetadata<?>> anI = new ConcurrentHashMap<>();
   private final Map<UUID, Entity> anJ = new ConcurrentHashMap<>();
   private final Map<UUID, Entity> anK = new ConcurrentHashMap<>();
   private Future<Map<UUID, ai<NPC>>> anL = null;
   private final Map<UUID, LocationLookup$PositionSnapshot<NPC>> anM = new ConcurrentHashMap<>();
   private volatile Map<UUID, ai<NPC>> anN = new ConcurrentHashMap<>();
   private int anO;
   private Future<Map<UUID, ai<Player>>> anP = null;
   private final Map<UUID, LocationLookup$PositionSnapshot<Player>> anQ = new ConcurrentHashMap<>();
   private final NPCRegistry anR;
   private volatile Map<UUID, ai<Player>> anS = new ConcurrentHashMap<>();
   private static boolean anT = true;

   public LocationLookup() {
      this(NexusCoreAPI.il());
   }

   public LocationLookup(NPCRegistry var1) {
      this.anR = var1;
   }

   private Iterable<Player> a(Entity var1, Iterable<Player> var2) {
      Player var3 = var1 instanceof Player ? (Player)var1 : null;
      return Iterables.filter(
         var2,
         var2x -> {
            boolean var3x = true;
            if (anT) {
               try {
                  var3x = var2x.canSee(var1);
               } catch (NoSuchMethodError var5) {
                  anT = false;
                  if (var3 != null) {
                     var3x = var2x.canSee(var3);
                  }
               }
            } else if (var3 != null) {
               var3x = var2x.canSee(var3);
            }

            return var2x.getWorld() == var1.getWorld()
               && var3x
               && !var2x.hasPotionEffect(PotionEffectType.INVISIBILITY)
               && var2x.getGameMode() != GameMode.SPECTATOR;
         }
      );
   }

   public LocationLookup$PerPlayerMetadata<?> bl(String var1) {
      return this.anI.get(var1);
   }

   public Iterable<NPC> a(Location var1, double var2) {
      ai var4 = this.anN.get(var1.getWorld().getUID());
      return (Iterable<NPC>)(var4 == null ? Collections.emptyList() : () -> var4.a(var2, var1.getX(), var1.getY(), var1.getZ()));
   }

   public Iterable<NPC> x(NPC var1) {
      return this.a(var1.nr(), (double)var1.mU().a(NPC$Metadata.TRACKING_RANGE, 64).intValue());
   }

   public Iterable<NPC> a(World var1, double[] var2, double[] var3) {
      ai var4 = this.anN.get(var1.getUID());
      return (Iterable<NPC>)(var4 == null ? Collections.emptyList() : () -> var4.a(var2, var3));
   }

   public Iterable<Player> b(Location var1, double var2) {
      ai var4 = this.anS.get(var1.getWorld().getUID());
      return (Iterable<Player>)(var4 == null ? Collections.emptyList() : () -> var4.a(var2, var1.getX(), var1.getY(), var1.getZ()));
   }

   public Iterable<Player> y(NPC var1) {
      return this.b(var1.nr(), var1.mU().a(NPC$Metadata.TRACKING_RANGE, 64).intValue());
   }

   public Iterable<Player> b(World var1, double[] var2, double[] var3) {
      ai var4 = this.anS.get(var1.getUID());
      return (Iterable<Player>)(var4 == null ? Collections.emptyList() : () -> var4.a(var2, var3));
   }

   public Iterable<Player> a(Entity var1, double var2) {
      return this.a(var1, var1.getLocation(), var2);
   }

   public Iterable<Player> a(Entity var1, double[] var2, double[] var3) {
      return this.a(var1, this.b(var1.getWorld(), var2, var3));
   }

   public Iterable<Player> a(Entity var1, Location var2, double var3) {
      return this.a(var1, this.b(var2, var3));
   }

   public void onJoin(PlayerJoinEvent var1) {
      NexusCoreAPI.in().a(var1.getPlayer(), () -> {
         if (SpigotUtil.oF()) {
            this.l(var1.getPlayer());
         } else {
            this.a(var1.getPlayer().getWorld());
         }

         for (LocationLookup$PerPlayerMetadata var3 : this.anI.values()) {
            if (var3.anX != null) {
               var3.anX.accept(var3, var1);
            }
         }
      });
   }

   public void onQuit(PlayerQuitEvent var1) {
      NexusCoreAPI.in().a(var1.getPlayer(), () -> {
         UUID var2 = var1.getPlayer().getUniqueId();
         this.anQ.remove(var2);
         this.anK.remove(var2);
         if (!SpigotUtil.oF()) {
            this.a(var1.getPlayer().getWorld());
         }

         for (LocationLookup$PerPlayerMetadata var4 : this.anI.values()) {
            var4.anY.remove(var1.getPlayer().getUniqueId());
         }
      });
   }

   public void onWorldUnload(WorldUnloadEvent var1) {
      UUID var2 = var1.getWorld().getUID();
      ai var3 = this.anS.remove(var2);
      if (var3 != null && !SpigotUtil.oF()) {
         var3.clear();
      }

      ai var4 = this.anN.remove(var2);
      if (var4 != null && !SpigotUtil.oF()) {
         var4.clear();
      }

      this.anQ.entrySet().removeIf(var1x -> var1x.getValue().aoc.equals(var2));
      this.anM.entrySet().removeIf(var1x -> var1x.getValue().aoc.equals(var2));
   }

   public <T> LocationLookup$PerPlayerMetadata<T> a(String var1, BiConsumer<LocationLookup$PerPlayerMetadata<T>, PlayerJoinEvent> var2) {
      return (LocationLookup$PerPlayerMetadata<T>)this.anI.computeIfAbsent(var1, var1x -> new LocationLookup$PerPlayerMetadata(var2));
   }

   @Override
   public void run() {
      this.anO = Math.max(0, this.anO - 5);
      if (this.anL != null && this.anL.isDone()) {
         try {
            this.anN = this.anL.get();
         } catch (ExecutionException | InterruptedException var4) {
            var4.printStackTrace();
         }

         this.anL = null;
      }

      int var1 = SpigotUtil.oF() ? 20 : 5;
      if (this.anL == null && this.anO == 0) {
         Map var2 = SpigotUtil.oF() ? this.hR() : this.hT();
         this.anL = ForkJoinPool.commonPool().submit(new LocationLookup$TreeFactory<>(var2));
         this.anO = var1;
      }

      if (this.anP != null && this.anP.isDone()) {
         try {
            this.anS = this.anP.get();
         } catch (ExecutionException | InterruptedException var3) {
            var3.printStackTrace();
         }

         this.anP = null;
      }

      if (this.anP == null) {
         Map var5 = SpigotUtil.oF() ? this.hS() : this.hU();
         this.anP = ForkJoinPool.commonPool().submit(new LocationLookup$TreeFactory<>(var5));
      }
   }

   private void a(UUID var1, NPC var2, Entity var3) {
      try {
         if (var2.jw() == var3 && var3.isValid()) {
            Location var4 = var3.getLocation();
            this.anM.put(var1, new LocationLookup$PositionSnapshot<>(var4.getWorld().getUID(), var4.getX(), var4.getY(), var4.getZ(), var2));
            return;
         }

         this.anM.remove(var1);
      } finally {
         this.anJ.remove(var1, var3);
      }
   }

   private void l(Player var1) {
      UUID var2 = var1.getUniqueId();
      if (var1.isOnline() && !var1.hasMetadata(anU)) {
         Location var3 = var1.getLocation();
         this.anQ.put(var2, new LocationLookup$PositionSnapshot<>(var3.getWorld().getUID(), var3.getX(), var3.getY(), var3.getZ(), var1));
      } else {
         this.anQ.remove(var2);
      }
   }

   private static <T> Map<UUID, Collection<LocationLookup$TreeFactory$Node<T>>> a(Collection<LocationLookup$PositionSnapshot<T>> var0) {
      HashMap var1 = new HashMap();

      for (LocationLookup$PositionSnapshot var3 : var0) {
         var1.computeIfAbsent(var3.aoc, var0x -> new ArrayList<>()).add(new LocationLookup$TreeFactory$Node(var3.aoa, var3.aob));
      }

      return var1;
   }

   private void b(UUID var1, NPC var2, Entity var3) {
      if (this.anJ.putIfAbsent(var1, var3) == null) {
         if (NexusCoreAPI.in().a(var3, () -> this.a(var1, var2, var3), () -> this.anJ.remove(var1, var3)) == null) {
            this.anJ.remove(var1, var3);
         }
      }
   }

   private void m(Player var1) {
      UUID var2 = var1.getUniqueId();
      if (this.anK.putIfAbsent(var2, var1) == null) {
         if (NexusCoreAPI.in().a(var1, () -> {
            try {
               this.l(var1);
            } finally {
               this.anK.remove(var2, var1);
            }
         }, () -> this.anK.remove(var2, var1)) == null) {
            this.anK.remove(var2, var1);
         }
      }
   }

   private Map<UUID, Collection<LocationLookup$TreeFactory$Node<NPC>>> hR() {
      HashSet var1 = new HashSet();

      for (NPC var3 : this.anR) {
         Entity var4 = var3.jw();
         if (var4 != null) {
            UUID var5 = var3.iE();
            var1.add(var5);
            this.b(var5, var3, var4);
         }
      }

      this.anM.keySet().retainAll(var1);
      return a(this.anM.values());
   }

   private Map<UUID, Collection<LocationLookup$TreeFactory$Node<Player>>> hS() {
      HashSet var1 = new HashSet();

      for (Player var3 : Bukkit.getOnlinePlayers()) {
         var1.add(var3.getUniqueId());
         this.m(var3);
      }

      this.anQ.keySet().retainAll(var1);
      return a(this.anQ.values());
   }

   private Map<UUID, Collection<LocationLookup$TreeFactory$Node<NPC>>> hT() {
      HashMap var1 = new HashMap();
      Location var2 = new Location(null, 0.0, 0.0, 0.0);

      for (NPC var4 : this.anR) {
         Entity var5 = var4.jw();
         if (var5 != null) {
            var5.getLocation(var2);
            var1.computeIfAbsent(var2.getWorld().getUID(), var0 -> new ArrayList<>())
               .add(new LocationLookup$TreeFactory$Node<>(new double[]{var2.getX(), var2.getY(), var2.getZ()}, var4));
         }
      }

      return var1;
   }

   private Map<UUID, Collection<LocationLookup$TreeFactory$Node<Player>>> hU() {
      HashMap var1 = new HashMap();
      Location var2 = new Location(null, 0.0, 0.0, 0.0);

      for (World var4 : Bukkit.getWorlds()) {
         for (Player var6 : var4.getPlayers()) {
            if (!var6.hasMetadata(anU)) {
               var6.getLocation(var2);
               var1.computeIfAbsent(var4.getUID(), var0 -> new ArrayList<>())
                  .add(new LocationLookup$TreeFactory$Node<>(new double[]{var2.getX(), var2.getY(), var2.getZ()}, var6));
            }
         }
      }

      return var1;
   }

   private void a(World var1) {
      ArrayList var2 = new ArrayList();

      for (Player var4 : var1.getPlayers()) {
         if (!var4.hasMetadata(anU)) {
            var2.add(var4);
         }
      }

      if (var2.isEmpty()) {
         this.anS.remove(var1.getUID());
      } else {
         ai var7 = this.anS.computeIfAbsent(var1.getUID(), var0 -> ai.g(3));
         var7.clear();
         Location var8 = new Location(null, 0.0, 0.0, 0.0);

         for (Player var6 : var2) {
            var6.getLocation(var8);
            var7.b(new double[]{var8.getX(), var8.getY(), var8.getZ()}, var6);
         }
      }
   }
}
