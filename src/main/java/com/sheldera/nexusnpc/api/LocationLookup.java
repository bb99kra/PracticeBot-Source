/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  org.bukkit.Bukkit
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.event.world.WorldUnloadEvent
 *  org.bukkit.potion.PotionEffectType
 */
package com.sheldera.nexusnpc.api;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.LocationLookup$PerPlayerMetadata;
import com.sheldera.nexusnpc.api.LocationLookup$PositionSnapshot;
import com.sheldera.nexusnpc.api.LocationLookup$TreeFactory;
import com.sheldera.nexusnpc.api.LocationLookup$TreeFactory$Node;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.x.ai;
import com.sheldera.practicebot.x.nL;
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

public class LocationLookup
extends SchedulerRunnable {
    private final Map<String, LocationLookup$PerPlayerMetadata<?>> anI = new ConcurrentHashMap();
    private final Map<UUID, Entity> anJ = new ConcurrentHashMap<UUID, Entity>();
    private final Map<UUID, Entity> anK = new ConcurrentHashMap<UUID, Entity>();
    private Future<Map<UUID, ai<NPC>>> anL = null;
    private final Map<UUID, LocationLookup$PositionSnapshot<NPC>> anM = new ConcurrentHashMap<UUID, LocationLookup$PositionSnapshot<NPC>>();
    private volatile Map<UUID, ai<NPC>> anN = new ConcurrentHashMap<UUID, ai<NPC>>();
    private int anO;
    private Future<Map<UUID, ai<Player>>> anP = null;
    private final Map<UUID, LocationLookup$PositionSnapshot<Player>> anQ = new ConcurrentHashMap<UUID, LocationLookup$PositionSnapshot<Player>>();
    private final NPCRegistry anR;
    private volatile Map<UUID, ai<Player>> anS = new ConcurrentHashMap<UUID, ai<Player>>();
    private static boolean anT;
    private static final /* synthetic */ String anU;

    public LocationLookup() {
        this(NexusCoreAPI.il());
    }

    public LocationLookup(NPCRegistry nPCRegistry) {
        this.anR = nPCRegistry;
    }

    private Iterable<Player> a(Entity entity, Iterable<Player> iterable) {
        Player player = entity instanceof Player ? (Player)entity : null;
        return Iterables.filter(iterable, player2 -> {
            boolean bl2 = true;
            if (anT) {
                try {
                    bl2 = player2.canSee(entity);
                }
                catch (NoSuchMethodError noSuchMethodError) {
                    anT = false;
                    if (player != null) {
                        bl2 = player2.canSee(player);
                    }
                }
            } else if (player != null) {
                bl2 = player2.canSee(player);
            }
            return player2.getWorld() == entity.getWorld() && bl2 && !player2.hasPotionEffect(PotionEffectType.INVISIBILITY) && player2.getGameMode() != GameMode.SPECTATOR;
        });
    }

    public LocationLookup$PerPlayerMetadata<?> bl(String string) {
        return this.anI.get(string);
    }

    public Iterable<NPC> a(Location location, double d2) {
        ai<NPC> ai2 = this.anN.get(location.getWorld().getUID());
        if (ai2 == null) {
            return Collections.emptyList();
        }
        return () -> ai2.a(d2, location.getX(), location.getY(), location.getZ());
    }

    public Iterable<NPC> x(NPC nPC) {
        return this.a(nPC.nr(), (double)nPC.mU().a(NPC$Metadata.TRACKING_RANGE, 64).intValue());
    }

    public Iterable<NPC> a(World world, double[] dArray, double[] dArray2) {
        ai<NPC> ai2 = this.anN.get(world.getUID());
        if (ai2 == null) {
            return Collections.emptyList();
        }
        return () -> ai2.a(dArray, dArray2);
    }

    public Iterable<Player> b(Location location, double d2) {
        ai<Player> ai2 = this.anS.get(location.getWorld().getUID());
        if (ai2 == null) {
            return Collections.emptyList();
        }
        return () -> ai2.a(d2, location.getX(), location.getY(), location.getZ());
    }

    public Iterable<Player> y(NPC nPC) {
        return this.b(nPC.nr(), (double)nPC.mU().a(NPC$Metadata.TRACKING_RANGE, 64).intValue());
    }

    public Iterable<Player> b(World world, double[] dArray, double[] dArray2) {
        ai<Player> ai2 = this.anS.get(world.getUID());
        if (ai2 == null) {
            return Collections.emptyList();
        }
        return () -> ai2.a(dArray, dArray2);
    }

    public Iterable<Player> a(Entity entity, double d2) {
        return this.a(entity, entity.getLocation(), d2);
    }

    public Iterable<Player> a(Entity entity, double[] dArray, double[] dArray2) {
        return this.a(entity, this.b(entity.getWorld(), dArray, dArray2));
    }

    public Iterable<Player> a(Entity entity, Location location, double d2) {
        return this.a(entity, this.b(location, d2));
    }

    public void onJoin(PlayerJoinEvent playerJoinEvent) {
        NexusCoreAPI.in().a((Entity)playerJoinEvent.getPlayer(), () -> {
            if (SpigotUtil.oF()) {
                this.l(playerJoinEvent.getPlayer());
            } else {
                this.a(playerJoinEvent.getPlayer().getWorld());
            }
            for (LocationLookup$PerPlayerMetadata<?> locationLookup$PerPlayerMetadata : this.anI.values()) {
                if (locationLookup$PerPlayerMetadata.anX == null) continue;
                locationLookup$PerPlayerMetadata.anX.accept(locationLookup$PerPlayerMetadata, playerJoinEvent);
            }
        });
    }

    public void onQuit(PlayerQuitEvent playerQuitEvent) {
        NexusCoreAPI.in().a((Entity)playerQuitEvent.getPlayer(), () -> {
            UUID uUID = playerQuitEvent.getPlayer().getUniqueId();
            this.anQ.remove(uUID);
            this.anK.remove(uUID);
            if (!SpigotUtil.oF()) {
                this.a(playerQuitEvent.getPlayer().getWorld());
            }
            for (LocationLookup$PerPlayerMetadata<?> locationLookup$PerPlayerMetadata : this.anI.values()) {
                locationLookup$PerPlayerMetadata.anY.remove(playerQuitEvent.getPlayer().getUniqueId());
            }
        });
    }

    public void onWorldUnload(WorldUnloadEvent worldUnloadEvent) {
        ai<NPC> ai2;
        UUID uUID = worldUnloadEvent.getWorld().getUID();
        ai<Player> ai3 = this.anS.remove(uUID);
        if (ai3 != null && !SpigotUtil.oF()) {
            ai3.clear();
        }
        if ((ai2 = this.anN.remove(uUID)) != null && !SpigotUtil.oF()) {
            ai2.clear();
        }
        this.anQ.entrySet().removeIf(entry -> ((LocationLookup$PositionSnapshot)entry.getValue()).aoc.equals(uUID));
        this.anM.entrySet().removeIf(entry -> ((LocationLookup$PositionSnapshot)entry.getValue()).aoc.equals(uUID));
    }

    public <T> LocationLookup$PerPlayerMetadata<T> a(String string2, BiConsumer<LocationLookup$PerPlayerMetadata<T>, PlayerJoinEvent> biConsumer) {
        return this.anI.computeIfAbsent(string2, string -> new LocationLookup$PerPlayerMetadata(biConsumer));
    }

    @Override
    public void run() {
        Map<UUID, Collection<LocationLookup$TreeFactory$Node<NPC>>> map;
        int n2;
        this.anO = Math.max(0, this.anO - 5);
        if (this.anL != null && this.anL.isDone()) {
            try {
                this.anN = this.anL.get();
            }
            catch (InterruptedException | ExecutionException exception) {
                exception.printStackTrace();
            }
            this.anL = null;
        }
        int n3 = n2 = SpigotUtil.oF() ? 20 : 5;
        if (this.anL == null && this.anO == 0) {
            map = SpigotUtil.oF() ? this.hR() : this.hT();
            this.anL = ForkJoinPool.commonPool().submit(new LocationLookup$TreeFactory<UUID, NPC>(map));
            this.anO = n2;
        }
        if (this.anP != null && this.anP.isDone()) {
            try {
                this.anS = this.anP.get();
            }
            catch (InterruptedException | ExecutionException exception) {
                exception.printStackTrace();
            }
            this.anP = null;
        }
        if (this.anP == null) {
            map = SpigotUtil.oF() ? this.hS() : this.hU();
            this.anP = ForkJoinPool.commonPool().submit(new LocationLookup$TreeFactory<UUID, NPC>(map));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(UUID uUID, NPC nPC, Entity entity) {
        try {
            if (nPC.jw() != entity || !entity.isValid()) {
                this.anM.remove(uUID);
                return;
            }
            Location location = entity.getLocation();
            this.anM.put(uUID, new LocationLookup$PositionSnapshot<NPC>(location.getWorld().getUID(), location.getX(), location.getY(), location.getZ(), nPC));
        }
        finally {
            this.anJ.remove(uUID, entity);
        }
    }

    private void l(Player player) {
        UUID uUID = player.getUniqueId();
        if (!player.isOnline() || player.hasMetadata(anU)) {
            this.anQ.remove(uUID);
            return;
        }
        Location location = player.getLocation();
        this.anQ.put(uUID, new LocationLookup$PositionSnapshot<Player>(location.getWorld().getUID(), location.getX(), location.getY(), location.getZ(), player));
    }

    private static <T> Map<UUID, Collection<LocationLookup$TreeFactory$Node<T>>> a(Collection<LocationLookup$PositionSnapshot<T>> collection) {
        HashMap<UUID, Collection<LocationLookup$TreeFactory$Node<T>>> hashMap = new HashMap<UUID, Collection<LocationLookup$TreeFactory$Node<T>>>();
        for (LocationLookup$PositionSnapshot<T> locationLookup$PositionSnapshot : collection) {
            hashMap.computeIfAbsent(locationLookup$PositionSnapshot.aoc, uUID -> new ArrayList()).add(new LocationLookup$TreeFactory$Node(locationLookup$PositionSnapshot.aoa, locationLookup$PositionSnapshot.aob));
        }
        return hashMap;
    }

    private void b(UUID uUID, NPC nPC, Entity entity) {
        if (this.anJ.putIfAbsent(uUID, entity) != null) {
            return;
        }
        if (NexusCoreAPI.in().a(entity, () -> this.a(uUID, nPC, entity), () -> this.anJ.remove(uUID, entity)) == null) {
            this.anJ.remove(uUID, entity);
        }
    }

    private void m(Player player) {
        UUID uUID = player.getUniqueId();
        if (this.anK.putIfAbsent(uUID, (Entity)player) != null) {
            return;
        }
        if (NexusCoreAPI.in().a((Entity)player, () -> {
            try {
                this.l(player);
            }
            finally {
                this.anK.remove(uUID, player);
            }
        }, () -> this.anK.remove(uUID, player)) == null) {
            this.anK.remove(uUID, player);
        }
    }

    private Map<UUID, Collection<LocationLookup$TreeFactory$Node<NPC>>> hR() {
        HashSet<UUID> hashSet = new HashSet<UUID>();
        for (NPC nPC : this.anR) {
            Entity entity = nPC.jw();
            if (entity == null) continue;
            UUID uUID = nPC.iE();
            hashSet.add(uUID);
            this.b(uUID, nPC, entity);
        }
        this.anM.keySet().retainAll(hashSet);
        return LocationLookup.a(this.anM.values());
    }

    private Map<UUID, Collection<LocationLookup$TreeFactory$Node<Player>>> hS() {
        HashSet<UUID> hashSet = new HashSet<UUID>();
        for (Player player : Bukkit.getOnlinePlayers()) {
            hashSet.add(player.getUniqueId());
            this.m(player);
        }
        this.anQ.keySet().retainAll(hashSet);
        return LocationLookup.a(this.anQ.values());
    }

    private Map<UUID, Collection<LocationLookup$TreeFactory$Node<NPC>>> hT() {
        HashMap<UUID, Collection<LocationLookup$TreeFactory$Node<NPC>>> hashMap = new HashMap<UUID, Collection<LocationLookup$TreeFactory$Node<NPC>>>();
        Location location = new Location(null, 0.0, 0.0, 0.0);
        for (NPC nPC : this.anR) {
            Entity entity = nPC.jw();
            if (entity == null) continue;
            entity.getLocation(location);
            hashMap.computeIfAbsent(location.getWorld().getUID(), uUID -> new ArrayList()).add(new LocationLookup$TreeFactory$Node<NPC>(new double[]{location.getX(), location.getY(), location.getZ()}, nPC));
        }
        return hashMap;
    }

    private Map<UUID, Collection<LocationLookup$TreeFactory$Node<Player>>> hU() {
        HashMap<UUID, Collection<LocationLookup$TreeFactory$Node<Player>>> hashMap = new HashMap<UUID, Collection<LocationLookup$TreeFactory$Node<Player>>>();
        Location location = new Location(null, 0.0, 0.0, 0.0);
        for (World world : Bukkit.getWorlds()) {
            for (Player player : world.getPlayers()) {
                if (player.hasMetadata(anU)) continue;
                player.getLocation(location);
                hashMap.computeIfAbsent(world.getUID(), uUID -> new ArrayList()).add(new LocationLookup$TreeFactory$Node<Player>(new double[]{location.getX(), location.getY(), location.getZ()}, player));
            }
        }
        return hashMap;
    }

    private void a(World world) {
        Player player2;
        ArrayList<Player> arrayList = new ArrayList<Player>();
        for (Player player2 : world.getPlayers()) {
            if (player2.hasMetadata(anU)) continue;
            arrayList.add(player2);
        }
        if (arrayList.isEmpty()) {
            this.anS.remove(world.getUID());
            return;
        }
        ai ai2 = this.anS.computeIfAbsent(world.getUID(), uUID -> ai.g(3));
        ai2.clear();
        player2 = new Location(null, 0.0, 0.0, 0.0);
        for (Player player3 : arrayList) {
            player3.getLocation((Location)player2);
            ai2.b(new double[]{player2.getX(), player2.getY(), player2.getZ()}, player3);
        }
    }

    static {
        anU = nL.h("mg5S", 613602877);
        anT = true;
    }
}

