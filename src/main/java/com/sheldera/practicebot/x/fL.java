/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.ArrayListMultimap
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.ListMultimap
 *  com.google.common.collect.Lists
 *  org.bukkit.Bukkit
 *  org.bukkit.Chunk
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.entity.Ageable
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.FishHook
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Minecart
 *  org.bukkit.entity.Mob
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Snowman
 *  org.bukkit.entity.Vehicle
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.Event
 *  org.bukkit.event.Event$Result
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.EntityBlockFormEvent
 *  org.bukkit.event.entity.CreatureSpawnEvent
 *  org.bukkit.event.entity.EntityCombustByBlockEvent
 *  org.bukkit.event.entity.EntityCombustByEntityEvent
 *  org.bukkit.event.entity.EntityCombustEvent
 *  org.bukkit.event.entity.EntityDamageByBlockEvent
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.EntityDamageEvent
 *  org.bukkit.event.entity.EntityDeathEvent
 *  org.bukkit.event.entity.EntityPortalEvent
 *  org.bukkit.event.entity.EntityTameEvent
 *  org.bukkit.event.entity.EntityTargetEvent
 *  org.bukkit.event.entity.ItemDespawnEvent
 *  org.bukkit.event.entity.PlayerDeathEvent
 *  org.bukkit.event.entity.PlayerLeashEntityEvent
 *  org.bukkit.event.entity.PotionSplashEvent
 *  org.bukkit.event.entity.ProjectileHitEvent
 *  org.bukkit.event.player.PlayerChangedWorldEvent
 *  org.bukkit.event.player.PlayerFishEvent
 *  org.bukkit.event.player.PlayerInteractEntityEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerMoveEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.event.player.PlayerRespawnEvent
 *  org.bukkit.event.player.PlayerShearEntityEvent
 *  org.bukkit.event.player.PlayerTeleportEvent
 *  org.bukkit.event.server.PluginDisableEvent
 *  org.bukkit.event.vehicle.VehicleDamageEvent
 *  org.bukkit.event.vehicle.VehicleDestroyEvent
 *  org.bukkit.event.vehicle.VehicleEnterEvent
 *  org.bukkit.event.world.ChunkEvent
 *  org.bukkit.event.world.ChunkLoadEvent
 *  org.bukkit.event.world.ChunkUnloadEvent
 *  org.bukkit.event.world.WorldUnloadEvent
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.PluginDescriptionFile
 *  org.bukkit.plugin.RegisteredListener
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.event.NavigationBeginEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigationCompleteEvent;
import com.sheldera.nexusnpc.api.event.CommandSenderCreateNPCEvent;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.EntityTargetNPCEvent;
import com.sheldera.nexusnpc.api.event.NPCCombustByBlockEvent;
import com.sheldera.nexusnpc.api.event.NPCCombustByEntityEvent;
import com.sheldera.nexusnpc.api.event.NPCCombustEvent;
import com.sheldera.nexusnpc.api.event.NPCDamageByBlockEvent;
import com.sheldera.nexusnpc.api.event.NPCDamageByEntityEvent;
import com.sheldera.nexusnpc.api.event.NPCDamageEntityEvent;
import com.sheldera.nexusnpc.api.event.NPCDamageEvent;
import com.sheldera.nexusnpc.api.event.NPCDeathEvent;
import com.sheldera.nexusnpc.api.event.NPCDespawnEvent;
import com.sheldera.nexusnpc.api.event.NPCKnockbackEvent;
import com.sheldera.nexusnpc.api.event.NPCLeftClickEvent;
import com.sheldera.nexusnpc.api.event.NPCLinkToPlayerEvent;
import com.sheldera.nexusnpc.api.event.NPCMoveEvent;
import com.sheldera.nexusnpc.api.event.NPCPushEvent;
import com.sheldera.nexusnpc.api.event.NPCRemoveEvent;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.event.NPCSeenByPlayerEvent;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.event.NPCVehicleDamageEvent;
import com.sheldera.nexusnpc.api.event.NexusPreReloadEvent;
import com.sheldera.nexusnpc.api.event.PlayerCreateNPCEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ClickRedirectTrait;
import com.sheldera.nexusnpc.core.trait.CommandTrait;
import com.sheldera.nexusnpc.core.trait.Controllable;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.HomeTrait;
import com.sheldera.nexusnpc.core.trait.TargetableTrait;
import com.sheldera.nexusnpc.core.trait.versioned.SnowmanTrait;
import com.sheldera.practicebot.x.fM;
import com.sheldera.practicebot.x.fN;
import com.sheldera.practicebot.x.fO;
import com.sheldera.practicebot.x.fP;
import com.sheldera.practicebot.x.fQ;
import com.sheldera.practicebot.x.fR;
import com.sheldera.practicebot.x.fS;
import com.sheldera.practicebot.x.fT;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.gg;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hQ;
import com.sheldera.practicebot.x.hT;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.im;
import com.sheldera.practicebot.x.kS;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Minecart;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowman;
import org.bukkit.entity.Vehicle;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.block.EntityBlockFormEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityCombustByBlockEvent;
import org.bukkit.event.entity.EntityCombustByEntityEvent;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityPortalEvent;
import org.bukkit.event.entity.EntityTameEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.entity.ItemDespawnEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.PlayerLeashEntityEvent;
import org.bukkit.event.entity.PotionSplashEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerShearEntityEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.vehicle.VehicleDamageEvent;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.event.world.ChunkEvent;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.RegisteredListener;
import org.bukkit.util.Vector;

public class fL
implements Listener {
    private Listener aOi;
    gh aOj;
    private final hT aOk;
    private final ListMultimap<kS, NPC> aOl = ArrayListMultimap.create((int)64, (int)4);
    private static final MethodHandle aOm;
    private static final /* synthetic */ String aOn;
    private static final /* synthetic */ String aOo;
    private static final /* synthetic */ String aOp;
    private static final /* synthetic */ String aOq;
    private static final /* synthetic */ String aOr;
    private static final /* synthetic */ String aOs;
    private static final /* synthetic */ String aOt;
    private static final /* synthetic */ String aOu;
    private static final /* synthetic */ String aOv;
    private static final /* synthetic */ String aOw;
    private static final /* synthetic */ String aOx;
    private static final /* synthetic */ String aOy;
    private static final /* synthetic */ String aOz;
    private static final /* synthetic */ String aOA;
    private static final /* synthetic */ String aOB;
    private static final /* synthetic */ String aOC;
    private static final /* synthetic */ String aOD;
    private static final /* synthetic */ String aOE;
    private static final /* synthetic */ String aOF;
    private static final /* synthetic */ String aOG;
    private static final /* synthetic */ String aOH;
    private static final /* synthetic */ String aOI;
    private static final /* synthetic */ String aOJ;
    private static final /* synthetic */ String aOK;
    private static final /* synthetic */ String aOL;
    private static final /* synthetic */ String aOM;
    private static final /* synthetic */ String aON;
    private static final /* synthetic */ String aOO;
    private static final /* synthetic */ String aOP;
    private static final /* synthetic */ String aOQ;
    private static final /* synthetic */ String aOR;
    private static final /* synthetic */ String aOS;
    private static final /* synthetic */ String aOT;
    private static final /* synthetic */ String aOU;
    private static final /* synthetic */ String aOV;
    private static final /* synthetic */ String aOW;
    private static final /* synthetic */ String aOX;
    private static final /* synthetic */ String aOY;
    private static final /* synthetic */ String aOZ;
    private static final /* synthetic */ String aPa;
    private static final /* synthetic */ String aPb;
    private static final /* synthetic */ String aPc;
    private static final /* synthetic */ String aPd;
    private static final /* synthetic */ String aPe;
    private static final /* synthetic */ String aPf;
    private static final /* synthetic */ String aPg;
    private static final /* synthetic */ String aPh;
    private static final /* synthetic */ String aPi;
    private static final /* synthetic */ String aPj;
    private static final /* synthetic */ String aPk;
    private static final /* synthetic */ String aPl;

    fL(gh gh2) {
        this.aOj = gh2;
        this.aOk = new hT();
        try {
            Class.forName(aOn);
            Bukkit.getPluginManager().registerEvents((Listener)new fM(this), (Plugin)gh2);
        }
        catch (Throwable throwable) {
            Bukkit.getPluginManager().registerEvents((Listener)new fN(this), (Plugin)gh2);
        }
        try {
            Class.forName(aOo);
            Bukkit.getPluginManager().registerEvents((Listener)new fO(this, gh2), (Plugin)gh2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Class.forName(aOp);
            Bukkit.getPluginManager().registerEvents((Listener)new fP(this, gh2), (Plugin)gh2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        Class<?> clazz = null;
        try {
            clazz = Class.forName(aOq);
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        if (clazz != null) {
            this.aa(clazz);
        }
        Class<?> clazz2 = null;
        try {
            clazz2 = Class.forName(aOr);
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        if (clazz2 != null) {
            this.ac(clazz2);
        }
        Class<?> clazz3 = null;
        try {
            clazz3 = Class.forName(aOs);
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        if (clazz3 != null) {
            this.ab(clazz3);
        }
    }

    private void a(CommandSenderCreateNPCEvent commandSenderCreateNPCEvent) {
        int n2;
        int n3;
        if (commandSenderCreateNPCEvent.kW().hasPermission(aOt)) {
            return;
        }
        int n4 = gw.DEFAULT_NPC_LIMIT.asInt();
        for (n3 = n2 = gw.MAX_NPC_LIMIT_CHECKS.asInt(); n3 >= 0; --n3) {
            if (!commandSenderCreateNPCEvent.kW().hasPermission(aOu + n3)) continue;
            n4 = n3;
            break;
        }
        if (n4 < 0) {
            return;
        }
        n3 = 0;
        for (NPC nPC : this.aOj.il()) {
            if (commandSenderCreateNPCEvent.getNPC().equals(nPC) || !nPC.o(Owner.class) || !nPC.n(Owner.class).isOwnedBy(commandSenderCreateNPCEvent.kW())) continue;
            ++n3;
        }
        int n5 = n3 + 1;
        if (n5 > n4) {
            commandSenderCreateNPCEvent.setCancelled(true);
            commandSenderCreateNPCEvent.h1(Messaging.c(aOv, n4));
        }
    }

    private Iterable<NPC> oT() {
        return Iterables.filter((Iterable)Iterables.concat(this.aOj.ik()), Objects::nonNull);
    }

    void a(ChunkEvent chunkEvent) {
        kS kS2 = new kS(chunkEvent.getChunk());
        Runnable runnable = () -> this.a(kS2, (Event)chunkEvent);
        if (chunkEvent instanceof Cancellable) {
            runnable.run();
        } else {
            Chunk chunk = chunkEvent.getChunk();
            NexusCoreAPI.in().a(chunk.getWorld(), chunk.getX(), chunk.getZ(), runnable);
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onChunkLoad(ChunkLoadEvent chunkLoadEvent) {
        if (this.aOi != null) {
            return;
        }
        this.a((ChunkEvent)chunkLoadEvent);
    }

    @EventHandler(priority=EventPriority.HIGHEST, ignoreCancelled=true)
    public void onChunkUnload(ChunkUnloadEvent chunkUnloadEvent) {
        if (this.aOi != null) {
            return;
        }
        ArrayList arrayList = Lists.newArrayList(this.aOj.ii().a(chunkUnloadEvent.getWorld(), new double[]{(double)(chunkUnloadEvent.getChunk().getX() << 4) - 0.5, 0.0, (double)(chunkUnloadEvent.getChunk().getZ() << 4) - 0.5}, new double[]{(double)(chunkUnloadEvent.getChunk().getX() + 1 << 4) + 0.5, 256.0, (double)(chunkUnloadEvent.getChunk().getZ() + 1 << 4) + 0.5}));
        if (SpigotUtil.oE()[1] < 21) {
            for (Entity entity : chunkUnloadEvent.getChunk().getEntities()) {
                NPC nPC = this.aOj.il().e(entity);
                if (nPC == null || nPC.jw() == null || arrayList.contains(nPC)) continue;
                arrayList.add(nPC);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.a((ChunkEvent)chunkUnloadEvent, arrayList);
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onNexusReload(NexusPreReloadEvent nexusPreReloadEvent) {
        this.aOk.reset();
        this.aOl.clear();
    }

    @EventHandler(ignoreCancelled=true)
    public void onCommandSenderCreateNPC(CommandSenderCreateNPCEvent commandSenderCreateNPCEvent) {
        this.a(commandSenderCreateNPCEvent);
    }

    @EventHandler
    public void onEntityBlockForm(EntityBlockFormEvent entityBlockFormEvent) {
        NPC nPC = this.aOj.il().e(entityBlockFormEvent.getEntity());
        if (nPC == null) {
            return;
        }
        if (nPC.jw() instanceof Snowman) {
            boolean bl2 = nPC.o(SnowmanTrait.class) ? nPC.n(SnowmanTrait.class).shouldFormSnow() : nPC.ny();
            entityBlockFormEvent.setCancelled(!bl2);
        }
    }

    @EventHandler
    public void onEntityCombust(EntityCombustEvent entityCombustEvent) {
        NPC nPC = this.aOj.il().e(entityCombustEvent.getEntity());
        if (nPC == null) {
            return;
        }
        NPCCombustEvent nPCCombustEvent = entityCombustEvent instanceof EntityCombustByEntityEvent ? new NPCCombustByEntityEvent((EntityCombustByEntityEvent)entityCombustEvent, nPC) : (entityCombustEvent instanceof EntityCombustByBlockEvent ? new NPCCombustByBlockEvent((EntityCombustByBlockEvent)entityCombustEvent, nPC) : new NPCCombustEvent(entityCombustEvent, nPC));
        if (nPC.nt()) {
            nPCCombustEvent.setCancelled(true);
        }
        Bukkit.getPluginManager().callEvent((Event)nPCCombustEvent);
        if (nPCCombustEvent.isCancelled()) {
            entityCombustEvent.setCancelled(true);
        }
    }

    @EventHandler(priority=EventPriority.LOWEST)
    public void onEntityDamage(EntityDamageEvent entityDamageEvent) {
        NPC nPC = this.aOj.il().e(entityDamageEvent.getEntity());
        if (nPC == null) {
            if (entityDamageEvent instanceof EntityDamageByEntityEvent) {
                nPC = this.aOj.il().e(((EntityDamageByEntityEvent)entityDamageEvent).getDamager());
                if (nPC == null) {
                    return;
                }
                entityDamageEvent.setCancelled(nPC.mU().a(NPC$Metadata.DAMAGE_OTHERS, true) == false);
                NPCDamageEntityEvent nPCDamageEntityEvent = new NPCDamageEntityEvent(nPC, (EntityDamageByEntityEvent)entityDamageEvent);
                Bukkit.getPluginManager().callEvent((Event)nPCDamageEntityEvent);
                if (nPCDamageEntityEvent.isCancelled()) {
                    entityDamageEvent.setCancelled(true);
                }
            }
            return;
        }
        if (nPC.nt()) {
            entityDamageEvent.setCancelled(true);
        }
        if (entityDamageEvent instanceof EntityDamageByEntityEvent) {
            NPCDamageByEntityEvent nPCDamageByEntityEvent = new NPCDamageByEntityEvent(nPC, (EntityDamageByEntityEvent)entityDamageEvent);
            Bukkit.getPluginManager().callEvent((Event)nPCDamageByEntityEvent);
            if (!nPCDamageByEntityEvent.isCancelled() || !(nPCDamageByEntityEvent.lg() instanceof Player)) {
                return;
            }
            Player player = (Player)nPCDamageByEntityEvent.lg();
            if (nPC.o(ClickRedirectTrait.class) && (nPC = nPC.n(ClickRedirectTrait.class).getRedirectToNPC()) == null) {
                return;
            }
            NPCLeftClickEvent nPCLeftClickEvent = new NPCLeftClickEvent(nPC, player);
            Bukkit.getPluginManager().callEvent((Event)nPCLeftClickEvent);
            if (nPCLeftClickEvent.isCancelled()) {
                return;
            }
            if (nPC.o(CommandTrait.class)) {
                nPC.n(CommandTrait.class).dispatch(player, im.LEFT);
            }
        } else {
            NPCDamageEvent nPCDamageEvent = entityDamageEvent instanceof EntityDamageByBlockEvent ? new NPCDamageByBlockEvent(nPC, (EntityDamageByBlockEvent)entityDamageEvent) : new NPCDamageEvent(nPC, entityDamageEvent);
            Bukkit.getPluginManager().callEvent((Event)nPCDamageEvent);
            if (nPCDamageEvent.isCancelled()) {
                entityDamageEvent.setCancelled(true);
            }
        }
    }

    @EventHandler(ignoreCancelled=true, priority=EventPriority.LOW)
    public void onEntityDeath(EntityDeathEvent entityDeathEvent) {
        NPC nPC = this.aOj.il().e((Entity)entityDeathEvent.getEntity());
        if (nPC == null) {
            return;
        }
        if (!nPC.mU().a(NPC$Metadata.DROPS_ITEMS, false).booleanValue()) {
            entityDeathEvent.getDrops().clear();
        }
        Location location = nPC.nr();
        Bukkit.getPluginManager().callEvent((Event)new NPCDeathEvent(nPC, entityDeathEvent));
        nPC.a(DespawnReason.DEATH);
        int n2 = nPC.mU().a(NPC$Metadata.RESPAWN_DELAY, -1);
        if (n2 < 0) {
            return;
        }
        int n3 = entityDeathEvent.getEntity() instanceof LivingEntity ? 20 : 2;
        NexusCoreAPI.in().a(location, () -> {
            if (!nPC.nv() && nPC.nb().h(nPC.iE()) == nPC) {
                Location location2 = location;
                if (nPC.o(HomeTrait.class) && nPC.l(HomeTrait.class).getHomeLocation() != null) {
                    location2 = nPC.l(HomeTrait.class).getHomeLocation();
                }
                nPC.a(location2, SpawnReason.TIMED_RESPAWN);
            }
        }, (long)(n2 + n3));
    }

    @EventHandler
    public void onEntityPortal(EntityPortalEvent entityPortalEvent) {
        NPC nPC = this.aOj.il().e(entityPortalEvent.getEntity());
        if (nPC == null || nPC.jw().getType() != EntityType.PLAYER) {
            return;
        }
        entityPortalEvent.setCancelled(true);
        nPC.a(DespawnReason.PENDING_RESPAWN);
        entityPortalEvent.getTo().getChunk();
        nPC.a(entityPortalEvent.getTo(), SpawnReason.RESPAWN);
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onEntitySpawn(CreatureSpawnEvent creatureSpawnEvent) {
        if (creatureSpawnEvent.isCancelled() && this.aOj.il().f((Entity)creatureSpawnEvent.getEntity())) {
            creatureSpawnEvent.setCancelled(false);
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onEntityTame(EntityTameEvent entityTameEvent) {
        NPC nPC = this.aOj.il().e((Entity)entityTameEvent.getEntity());
        if (nPC == null || !nPC.nt()) {
            return;
        }
        entityTameEvent.setCancelled(true);
    }

    @EventHandler(priority=EventPriority.LOWEST)
    public void onEntityTarget(EntityTargetEvent entityTargetEvent) {
        Entity entity = entityTargetEvent.getTarget();
        NPC nPC = this.aOj.il().e(entity);
        Entity entity2 = entityTargetEvent.getEntity();
        if (nPC != null) {
            EntityTargetNPCEvent entityTargetNPCEvent = new EntityTargetNPCEvent(entityTargetEvent, nPC);
            entityTargetNPCEvent.setCancelled(!nPC.l(TargetableTrait.class).isTargetable());
            Bukkit.getPluginManager().callEvent((Event)entityTargetNPCEvent);
            if (entityTargetNPCEvent.isCancelled()) {
                entityTargetEvent.setCancelled(true);
                return;
            }
            if (entityTargetEvent.isCancelled() || !(entity2 instanceof Mob)) {
                return;
            }
            nPC.l(TargetableTrait.class).addTargeter(entity2.getUniqueId());
        } else if (entity2 instanceof Mob) {
            NPC nPC2 = this.aOj.il().e((Entity)((Mob)entity2).getTarget());
            if (nPC2 == null) {
                return;
            }
            nPC2.l(TargetableTrait.class).removeTargeter(entity2.getUniqueId());
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onItemDespawn(ItemDespawnEvent itemDespawnEvent) {
        NPC nPC = this.aOj.il().e((Entity)itemDespawnEvent.getEntity());
        if (nPC == null) {
            return;
        }
        itemDespawnEvent.setCancelled(true);
    }

    @EventHandler
    public void onNavigationBegin(NavigationBeginEvent navigationBeginEvent) {
        this.aOk.bs(navigationBeginEvent.getNPC());
    }

    @EventHandler
    public void onNavigationComplete(NavigationCompleteEvent navigationCompleteEvent) {
        this.aOk.bt(navigationCompleteEvent.getNPC());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onNPCDespawn(NPCDespawnEvent nPCDespawnEvent) {
        if (nPCDespawnEvent.lo() == DespawnReason.PLUGIN || nPCDespawnEvent.lo() == DespawnReason.REMOVAL || nPCDespawnEvent.lo() == DespawnReason.RELOAD) {
            Messaging.m(() -> Joiner.on((char)' ').join((Object)aPj, (Object)nPCDespawnEvent.getNPC(), new Object[]{aPk + (Object)((Object)nPCDespawnEvent.lo())}));
            ArrayList arrayList = Lists.newArrayList((Iterable)this.aOl.keySet());
            for (kS kS2 : arrayList) {
                this.aOl.remove((Object)kS2, (Object)nPCDespawnEvent.getNPC());
            }
        } else {
            Messaging.m(() -> Joiner.on((char)' ').join((Object)aPh, (Object)nPCDespawnEvent.getNPC(), new Object[]{aPi + nPCDespawnEvent.lo().name()}));
        }
        this.aOk.br(nPCDespawnEvent.getNPC());
    }

    @EventHandler
    public void onNPCKnockback(NPCKnockbackEvent nPCKnockbackEvent) {
        nPCKnockbackEvent.setCancelled(nPCKnockbackEvent.getNPC().nt());
        if (nPCKnockbackEvent.getNPC().mU().b(NPC$Metadata.KNOCKBACK)) {
            nPCKnockbackEvent.setCancelled(nPCKnockbackEvent.getNPC().mU().a(NPC$Metadata.KNOCKBACK, true) == false);
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onNPCLinkToPlayer(NPCLinkToPlayerEvent nPCLinkToPlayerEvent) {
        Object object;
        NPC nPC = nPCLinkToPlayerEvent.getNPC();
        if (nPC.nv()) {
            lc.markPoseDirty(nPC.jw());
        }
        if (nPC.jw() instanceof hZ) {
            object = (hZ)nPC.jw();
            if (hQ.aK(object.getSkinName())) {
                hQ.c((hZ)object).a((hZ)object);
            }
            if (nPC.jw() instanceof Player) {
                this.a(nPCLinkToPlayerEvent);
            }
        }
        if (nPC.mU().b(NPC$Metadata.HOLOGRAM_RENDERER)) {
            object = (iI)nPC.mU().a(NPC$Metadata.HOLOGRAM_RENDERER);
            NexusCoreAPI.in().a((Entity)nPCLinkToPlayerEvent.le(), () -> fL.a((iI)object, nPC, nPCLinkToPlayerEvent), 2L);
        }
    }

    @EventHandler
    public void onNPCNeedsRespawn(gg gg2) {
        kS kS2 = gg2.oX();
        if (this.aOl.containsEntry((Object)kS2, (Object)gg2.getNPC())) {
            return;
        }
        Messaging.d(aOw, gg2.getNPC(), aOx);
        this.aOl.put((Object)kS2, (Object)gg2.getNPC());
    }

    private void a(NPCLinkToPlayerEvent nPCLinkToPlayerEvent) {
        Entity entity = nPCLinkToPlayerEvent.getNPC().jw();
        boolean bl2 = nPCLinkToPlayerEvent.getNPC().mU().a(NPC$Metadata.RESET_YAW_ON_SPAWN, gw.RESET_YAW_ON_SPAWN.asBoolean());
        boolean bl3 = lc.sendTabListAdd(nPCLinkToPlayerEvent.le(), (Player)entity);
        if (!bl3 || !nPCLinkToPlayerEvent.getNPC().nx()) {
            lc.a(entity, (Iterable<Player>)ImmutableList.of((Object)nPCLinkToPlayerEvent.le()), null, null, Float.valueOf(lc.getHeadYaw(entity)));
            if (bl2) {
                NexusCoreAPI.in().a(entity, () -> lh.ARM_SWING.play((Player)entity, nPCLinkToPlayerEvent.le()));
            }
            return;
        }
        NexusCoreAPI.in().a(entity.getLocation(), () -> {
            if (!entity.isValid() || !nPCLinkToPlayerEvent.le().isValid()) {
                return;
            }
            lc.a(nPCLinkToPlayerEvent.le(), (Player)entity);
            lc.a(entity, (Iterable<Player>)ImmutableList.of((Object)nPCLinkToPlayerEvent.le()), null, null, Float.valueOf(lc.getHeadYaw(entity)));
            if (bl2) {
                lh.ARM_SWING.play((Player)entity, nPCLinkToPlayerEvent.le());
            }
        }, (long)gw.TABLIST_REMOVE_PACKET_DELAY.asTicks());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onNPCRemove(NPCRemoveEvent nPCRemoveEvent) {
        ArrayList arrayList = Lists.newArrayList((Iterable)this.aOl.keySet());
        for (kS kS2 : arrayList) {
            this.aOl.remove((Object)kS2, (Object)nPCRemoveEvent.getNPC());
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onNPCSeenByPlayer(NPCSeenByPlayerEvent nPCSeenByPlayerEvent) {
        ClickRedirectTrait clickRedirectTrait;
        NPC nPC = nPCSeenByPlayerEvent.getNPC();
        PlayerFilter playerFilter = nPC.n(PlayerFilter.class);
        if (playerFilter != null) {
            nPCSeenByPlayerEvent.setCancelled(playerFilter.onSeenByPlayer(nPCSeenByPlayerEvent.le()));
        }
        if ((clickRedirectTrait = nPC.n(ClickRedirectTrait.class)) != null) {
            if (nPC.mU().b(NPC$Metadata.HOLOGRAM_RENDERER) && !clickRedirectTrait.getRedirectToNPC().l(HologramTrait.class).onSeenByPlayer(nPCSeenByPlayerEvent.le())) {
                nPCSeenByPlayerEvent.setCancelled(true);
                return;
            }
            nPC = clickRedirectTrait.getRedirectToNPC();
        }
        if ((playerFilter = nPC.n(PlayerFilter.class)) != null) {
            nPCSeenByPlayerEvent.setCancelled(playerFilter.onSeenByPlayer(nPCSeenByPlayerEvent.le()));
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onNPCSpawn(NPCSpawnEvent nPCSpawnEvent) {
        this.aOk.bu(nPCSpawnEvent.getNPC());
        Messaging.m(() -> Joiner.on((char)' ').join((Object)aPf, (Object)nPCSpawnEvent.getNPC(), new Object[]{aPg + (Object)((Object)nPCSpawnEvent.lE())}));
        ArrayList arrayList = Lists.newArrayList((Iterable)this.aOl.keySet());
        for (kS kS2 : arrayList) {
            this.aOl.remove((Object)kS2, (Object)nPCSpawnEvent.getNPC());
        }
    }

    @EventHandler
    public void onPlayerChangedWorld(PlayerChangedWorldEvent playerChangedWorldEvent) {
        this.aOk.removePlayer(playerChangedWorldEvent.getPlayer().getUniqueId());
        this.aOk.a(playerChangedWorldEvent.getPlayer(), 20L, true);
        if (this.aOj.il().e((Entity)playerChangedWorldEvent.getPlayer()) == null) {
            return;
        }
        NexusCoreAPI.in().a((Entity)playerChangedWorldEvent.getPlayer(), () -> {
            lc.s((Entity)playerChangedWorldEvent.getPlayer());
            lc.removeFromServerPlayerList(playerChangedWorldEvent.getPlayer());
        }, 1L);
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerCreateNPC(PlayerCreateNPCEvent playerCreateNPCEvent) {
        this.a(playerCreateNPCEvent);
    }

    @EventHandler(ignoreCancelled=true, priority=EventPriority.LOW)
    public void onPlayerDeath(PlayerDeathEvent playerDeathEvent) {
        NPC nPC = this.aOj.il().e((Entity)playerDeathEvent.getEntity());
        if (nPC == null) {
            return;
        }
        if (nPC.ne() && playerDeathEvent.getDeathMessage() != null) {
            playerDeathEvent.setDeathMessage(playerDeathEvent.getDeathMessage().replace(playerDeathEvent.getEntity().getName(), nPC.mX()));
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerFish(PlayerFishEvent playerFishEvent) {
        if (this.aOj.il().f(playerFishEvent.getCaught()) && this.aOj.il().e(playerFishEvent.getCaught()).nt()) {
            playerFishEvent.setCancelled(true);
        }
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onPlayerInteract(PlayerInteractEvent playerInteractEvent) {
        if (aOm == null) {
            return;
        }
        AttributeInstance attributeInstance = playerInteractEvent.getPlayer().getAttribute(Attribute.ENTITY_INTERACTION_RANGE);
        Entity entity = null;
        try {
            entity = aOm.invoke(playerInteractEvent.getPlayer(), attributeInstance == null ? 3 : (int)Math.ceil(attributeInstance.getValue()));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        NPC nPC = this.aOj.il().e(entity);
        if (nPC != null && nPC.o(CommandTrait.class)) {
            playerInteractEvent.setUseItemInHand(Event.Result.DENY);
        }
    }

    @EventHandler(ignoreCancelled=true, priority=EventPriority.HIGHEST)
    public void onPlayerInteractEntity(PlayerInteractEntityEvent playerInteractEntityEvent) {
        NPC nPC = this.aOj.il().e(playerInteractEntityEvent.getRightClicked());
        if (nPC == null || lp.a(playerInteractEntityEvent)) {
            return;
        }
        ClickRedirectTrait clickRedirectTrait = nPC.n(ClickRedirectTrait.class);
        if (clickRedirectTrait != null && (nPC = clickRedirectTrait.getRedirectToNPC()) == null) {
            return;
        }
        Player player = playerInteractEntityEvent.getPlayer();
        NPCRightClickEvent nPCRightClickEvent = new NPCRightClickEvent(nPC, player);
        if (playerInteractEntityEvent.getPlayer().getItemInHand().getType() == Material.NAME_TAG) {
            nPCRightClickEvent.y(nPC.nt());
        }
        if (nPC.jw() instanceof Ageable && playerInteractEntityEvent.getPlayer().getItemInHand().getType().name().equalsIgnoreCase(aOy)) {
            nPCRightClickEvent.y(nPC.nt());
        }
        Bukkit.getPluginManager().callEvent((Event)nPCRightClickEvent);
        if (nPCRightClickEvent.isCancelled()) {
            playerInteractEntityEvent.setCancelled(true);
            return;
        }
        if (nPC.o(CommandTrait.class)) {
            nPC.n(CommandTrait.class).dispatch(player, im.RIGHT);
            nPCRightClickEvent.y(true);
        }
        if (nPCRightClickEvent.lC()) {
            playerInteractEntityEvent.setCancelled(true);
        }
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onPlayerJoin(PlayerJoinEvent playerJoinEvent) {
        this.aOk.a(playerJoinEvent.getPlayer(), gw.INITIAL_PLAYER_JOIN_SKIN_PACKET_DELAY.asTicks(), true);
        this.aOj.ii().onJoin(playerJoinEvent);
        this.aOj.pc().addPlayer(playerJoinEvent.getPlayer());
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerLeashEntity(PlayerLeashEntityEvent playerLeashEntityEvent) {
        NPC nPC = this.aOj.il().e(playerLeashEntityEvent.getEntity());
        if (nPC == null) {
            return;
        }
        if (nPC.mU().a(NPC$Metadata.LEASH_PROTECTED, nPC.nt()).booleanValue()) {
            playerLeashEntityEvent.setCancelled(true);
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onPlayerMove(PlayerMoveEvent playerMoveEvent) {
        this.aOk.x(playerMoveEvent.getPlayer());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onPlayerQuit(PlayerQuitEvent playerQuitEvent) {
        NPC nPC;
        gR.s(playerQuitEvent.getPlayer());
        if (playerQuitEvent.getPlayer().isInsideVehicle() && (nPC = this.aOj.il().e(playerQuitEvent.getPlayer().getVehicle())) != null) {
            playerQuitEvent.getPlayer().leaveVehicle();
        }
        this.aOk.removePlayer(playerQuitEvent.getPlayer().getUniqueId());
        this.aOj.ii().onQuit(playerQuitEvent);
        this.aOj.pc().removePlayer(playerQuitEvent.getPlayer());
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onPlayerRespawn(PlayerRespawnEvent playerRespawnEvent) {
        this.aOk.a(playerRespawnEvent.getPlayer(), 15L, true);
    }

    @EventHandler
    public void onPlayerShearEntityEvent(PlayerShearEntityEvent playerShearEntityEvent) {
        NPC nPC = this.aOj.il().e(playerShearEntityEvent.getEntity());
        if (nPC == null) {
            return;
        }
        if (nPC.nt()) {
            playerShearEntityEvent.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerTeleport(PlayerTeleportEvent playerTeleportEvent) {
        this.aOk.a(playerTeleportEvent.getPlayer(), 15L, true);
    }

    @EventHandler
    public void onPluginDisable(PluginDisableEvent pluginDisableEvent) {
        PluginDescriptionFile pluginDescriptionFile = pluginDisableEvent.getPlugin().getDescription();
        for (String string : Iterables.concat((Iterable)pluginDescriptionFile.getDepend(), (Iterable)pluginDescriptionFile.getSoftDepend())) {
            if (!string.equalsIgnoreCase(aOz) || !this.aOj.isEnabled()) continue;
            this.aOj.ph();
            break;
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onPotionSplashEvent(PotionSplashEvent potionSplashEvent) {
        for (LivingEntity livingEntity : potionSplashEvent.getAffectedEntities()) {
            NPC nPC = this.aOj.il().e((Entity)livingEntity);
            if (nPC == null || !nPC.nt()) continue;
            potionSplashEvent.setIntensity(livingEntity, 0.0);
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onProjectileHit(ProjectileHitEvent projectileHitEvent) {
        NPC nPC = NexusCoreAPI.il().e(projectileHitEvent.getHitEntity());
        if (nPC != null && nPC.nt() && projectileHitEvent.getEntityType().name().contains(aOA)) {
            projectileHitEvent.setCancelled(true);
            return;
        }
        if (!(projectileHitEvent.getEntity() instanceof FishHook)) {
            return;
        }
        lc.removeHookIfNecessary((FishHook)projectileHitEvent.getEntity());
        new fQ(this, projectileHitEvent).a((Plugin)this.aOj, (Entity)projectileHitEvent.getEntity(), null, 0L, 1L);
    }

    @EventHandler
    public void onVehicleDamage(VehicleDamageEvent vehicleDamageEvent) {
        NPC nPC = this.aOj.il().e((Entity)vehicleDamageEvent.getVehicle());
        if (nPC == null) {
            return;
        }
        vehicleDamageEvent.setCancelled(nPC.nt());
        NPCVehicleDamageEvent nPCVehicleDamageEvent = new NPCVehicleDamageEvent(nPC, vehicleDamageEvent);
        Bukkit.getPluginManager().callEvent((Event)nPCVehicleDamageEvent);
        if (!nPCVehicleDamageEvent.isCancelled() || !(nPCVehicleDamageEvent.lg() instanceof Player)) {
            return;
        }
        Player player = (Player)nPCVehicleDamageEvent.lg();
        NPCLeftClickEvent nPCLeftClickEvent = new NPCLeftClickEvent(nPC, player);
        Bukkit.getPluginManager().callEvent((Event)nPCLeftClickEvent);
        if (nPC.o(CommandTrait.class)) {
            nPC.n(CommandTrait.class).dispatch(player, im.LEFT);
        }
    }

    @EventHandler
    public void onVehicleDestroy(VehicleDestroyEvent vehicleDestroyEvent) {
        NPC nPC = this.aOj.il().e((Entity)vehicleDestroyEvent.getVehicle());
        if (nPC == null) {
            return;
        }
        vehicleDestroyEvent.setCancelled(nPC.nt());
    }

    @EventHandler(ignoreCancelled=true)
    public void onVehicleEnter(VehicleEnterEvent vehicleEnterEvent) {
        NPC nPC = this.aOj.il().e((Entity)vehicleEnterEvent.getVehicle());
        NPC nPC2 = this.aOj.il().e(vehicleEnterEvent.getEntered());
        if (nPC == null) {
            if (nPC2 != null && nPC2.nt() && (vehicleEnterEvent.getVehicle().getType().name().contains(aOB) || vehicleEnterEvent.getVehicle() instanceof Minecart)) {
                vehicleEnterEvent.setCancelled(true);
            }
            return;
        }
        if (nPC2 != null || !(nPC.jw() instanceof Vehicle)) {
            return;
        }
        if (!nPC.o(Controllable.class) || !nPC.n(Controllable.class).isEnabled()) {
            vehicleEnterEvent.setCancelled(true);
        }
    }

    @EventHandler(priority=EventPriority.HIGHEST, ignoreCancelled=true)
    public void onWorldUnload(WorldUnloadEvent worldUnloadEvent) {
        for (NPC nPC : this.oT()) {
            boolean bl2;
            if (nPC == null || !nPC.nv() || !nPC.jw().getWorld().equals((Object)worldUnloadEvent.getWorld())) continue;
            if (SpigotUtil.oF()) {
                NexusCoreAPI.in().a(nPC.jw(), () -> nPC.a(DespawnReason.WORLD_UNLOAD));
                bl2 = true;
            } else {
                bl2 = nPC.a(DespawnReason.WORLD_UNLOAD);
            }
            if (!bl2) {
                for (kS kS2 : Lists.newArrayList((Iterable)this.aOl.keySet())) {
                    if (!worldUnloadEvent.getWorld().getUID().equals(kS2.bzg)) continue;
                    this.a(kS2, (Event)worldUnloadEvent);
                }
                worldUnloadEvent.setCancelled(true);
                return;
            }
            if (!nPC.nv()) continue;
            this.aOl.put((Object)new kS(nPC.jw().getLocation()), (Object)nPC);
            Messaging.d(aOC, nPC, aOD, worldUnloadEvent.getWorld().getName());
        }
        this.aOj.ii().onWorldUnload(worldUnloadEvent);
    }

    private void aa(Class<?> clazz) {
        try {
            HandlerList handlerList = (HandlerList)clazz.getMethod(aOE, new Class[0]).invoke(null, new Object[0]);
            Method method = clazz.getMethod(aOF, new Class[0]);
            Method method2 = clazz.getMethod(aOG, new Class[0]);
            Method method3 = clazz.getMethod(aOH, new Class[0]);
            Method method4 = clazz.getMethod(aOI, new Class[0]);
            handlerList.register(new RegisteredListener((Listener)new fR(this), (listener, event) -> {
                try {
                    if (event.getClass() != clazz) {
                        return;
                    }
                    Entity entity = (Entity)method.invoke((Object)event, new Object[0]);
                    if (!(entity instanceof hz)) {
                        return;
                    }
                    NPC nPC = ((hz)entity).getNPC();
                    Entity entity2 = (Entity)method2.invoke((Object)event, new Object[0]);
                    float f2 = ((Float)method3.invoke((Object)event, new Object[0])).floatValue();
                    Vector vector = (Vector)method4.invoke((Object)event, new Object[0]);
                    NPCKnockbackEvent nPCKnockbackEvent = new NPCKnockbackEvent(nPC, f2, vector, entity2);
                    Bukkit.getPluginManager().callEvent((Event)nPCKnockbackEvent);
                    ((Cancellable)event).setCancelled(nPCKnockbackEvent.isCancelled());
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }, EventPriority.NORMAL, (Plugin)this.aOj, true));
        }
        catch (Throwable throwable) {
            Messaging.f(aOJ);
            throwable.printStackTrace();
        }
    }

    private void ab(Class<?> clazz) {
        try {
            HandlerList handlerList = (HandlerList)clazz.getMethod(aOE, new Class[0]).invoke(null, new Object[0]);
            Method method = clazz.getMethod(aOF, new Class[0]);
            Method method2 = clazz.getMethod(aOK, new Class[0]);
            Method method3 = clazz.getMethod(aOL, new Class[0]);
            handlerList.register(new RegisteredListener((Listener)new fS(this), (listener, event) -> {
                if (NPCMoveEvent.getHandlerList().getRegisteredListeners().length == 0 || event.getClass() != clazz) {
                    return;
                }
                try {
                    Entity entity = (Entity)method.invoke((Object)event, new Object[0]);
                    if (!(entity instanceof hz)) {
                        return;
                    }
                    NPC nPC = ((hz)entity).getNPC();
                    Location location = (Location)method2.invoke((Object)event, new Object[0]);
                    Location location2 = ((Location)method3.invoke((Object)event, new Object[0])).clone();
                    NPCMoveEvent nPCMoveEvent = new NPCMoveEvent(nPC, location, location2);
                    Bukkit.getPluginManager().callEvent((Event)nPCMoveEvent);
                    if (nPCMoveEvent.isCancelled()) {
                        Location location3 = nPCMoveEvent.lt();
                        NexusCoreAPI.in().a(entity, () -> SpigotUtil.a(entity, location3), 1L);
                        return;
                    }
                    Location location4 = nPCMoveEvent.lu();
                    if (location4.getWorld() != location2.getWorld() || location4.distance(location2) > 0.001) {
                        NexusCoreAPI.in().a(entity, () -> SpigotUtil.a(entity, location4), 1L);
                    }
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }, EventPriority.NORMAL, (Plugin)this.aOj, true));
        }
        catch (Throwable throwable) {
            Messaging.f(aOM);
            throwable.printStackTrace();
        }
    }

    private void ac(Class<?> clazz) {
        try {
            HandlerList handlerList = (HandlerList)clazz.getMethod(aOE, new Class[0]).invoke(null, new Object[0]);
            Method method = clazz.getMethod(aOF, new Class[0]);
            Method method2 = clazz.getMethod(aON, new Class[0]);
            Method method3 = clazz.getMethod(aOI, new Class[0]);
            handlerList.register(new RegisteredListener((Listener)new fT(this), (listener, event) -> {
                if (NPCPushEvent.getHandlerList().getRegisteredListeners().length == 0 || event.getClass() != clazz) {
                    return;
                }
                try {
                    Entity entity = (Entity)method.invoke((Object)event, new Object[0]);
                    if (!(entity instanceof hz)) {
                        return;
                    }
                    NPC nPC = ((hz)entity).getNPC();
                    Entity entity2 = (Entity)method2.invoke((Object)event, new Object[0]);
                    Vector vector = (Vector)method3.invoke((Object)event, new Object[0]);
                    NPCPushEvent nPCPushEvent = new NPCPushEvent(nPC, vector, entity2);
                    if (entity2 == null && !nPC.mU().a(NPC$Metadata.COLLIDABLE, !nPC.nt()).booleanValue()) {
                        nPCPushEvent.setCancelled(true);
                    }
                    Bukkit.getPluginManager().callEvent((Event)nPCPushEvent);
                    ((Cancellable)event).setCancelled(nPCPushEvent.isCancelled());
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }, EventPriority.NORMAL, (Plugin)this.aOj, true));
        }
        catch (Throwable throwable) {
            Messaging.f(aOO);
            throwable.printStackTrace();
        }
    }

    private void a(kS kS2, Event event) {
        ArrayList arrayList = Lists.newArrayList((Iterable)this.aOl.get((Object)kS2));
        if (arrayList.size() > 0) {
            Messaging.m(() -> Joiner.on((char)' ').join((Object)aPe, (Object)kS2, new Object[]{aOV, event, aOW, kS2}));
        }
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            NPC nPC = (NPC)arrayList.get(i2);
            if (nPC.nb().N(nPC.mY()) != nPC) {
                Messaging.m(() -> aPd + nPC);
                continue;
            }
            if (nPC.nv()) {
                Messaging.m(() -> aPb + nPC + aPc);
                continue;
            }
            boolean bl2 = this.am(nPC);
            if (!bl2) {
                arrayList.remove(i2--);
                Messaging.m(() -> Joiner.on((char)' ').join((Object)aPa, (Object)nPC, new Object[]{aOZ, event, aOW, kS2}));
                continue;
            }
            Messaging.m(() -> Joiner.on((char)' ').join((Object)aOY, (Object)nPC, new Object[]{aOZ, event, aOW, kS2}));
        }
        for (NPC nPC : arrayList) {
            this.aOl.remove((Object)kS2, (Object)nPC);
        }
    }

    private boolean am(NPC nPC) {
        Location location = nPC.l(CurrentLocation.class).getLocation();
        if (location == null) {
            Messaging.m(() -> aOX + nPC);
            return false;
        }
        return nPC.a(location, SpawnReason.CHUNK_LOAD);
    }

    void a(ChunkEvent chunkEvent, List<NPC> list) {
        kS kS2 = new kS(chunkEvent.getChunk());
        boolean bl2 = false;
        if (list.size() > 0) {
            Messaging.m(() -> Joiner.on((char)' ').join((Object)aOU, (Object)kS2, new Object[]{aOV, chunkEvent, aOW, kS2}));
        }
        for (NPC nPC : list) {
            if (this.aOl.containsValue((Object)nPC)) continue;
            if (!nPC.a(DespawnReason.CHUNK_UNLOAD)) {
                if (!(chunkEvent instanceof Cancellable)) {
                    Messaging.m(() -> Joiner.on((char)' ').join((Object)aOS, (Object)nPC, new Object[]{aOT}));
                    bl2 = true;
                    this.aOl.put((Object)kS2, (Object)nPC);
                    continue;
                }
                ((Cancellable)chunkEvent).setCancelled(true);
                Messaging.m(() -> aOR + kS2);
                this.a(kS2, (Event)chunkEvent);
                return;
            }
            this.aOl.put((Object)kS2, (Object)nPC);
            Messaging.m(() -> Joiner.on((char)' ').join((Object)aOC, (Object)nPC, new Object[]{aOQ, kS2}));
        }
        if (bl2) {
            Messaging.m(() -> Joiner.on((char)' ').join((Object)aOP, (Object)kS2, new Object[0]));
            Chunk chunk = chunkEvent.getChunk();
            NexusCoreAPI.in().a(chunk.getWorld(), chunk.getX(), chunk.getZ(), () -> {
                if (!chunkEvent.getChunk().isLoaded()) {
                    chunkEvent.getChunk().load();
                }
            }, 10L);
        }
    }

    private static /* synthetic */ void a(iI iI2, NPC nPC, NPCLinkToPlayerEvent nPCLinkToPlayerEvent) {
        iI2.e(nPC, nPCLinkToPlayerEvent.le());
    }

    static {
        aOn = nL.h("5ClRp9IIOEdnbqA+kUaE57ihxA3KbC/Zg/xE6Ioikcd0qSe2aqfroUKxGy1x", 704610914);
        aOo = nL.h("J6yhKrbV+CFL1WF2xTZmXuxuMikJewjUqsDLcPIa5oVSCN4eYIVZ2w==", 488597196);
        aOp = nL.h("ykhzucqy2wtSJHn2kAcyMnyN3eWPbi+5+P6M2cO+cTQI/9mcJhlzi5D3dPs=", -1461398173);
        aOq = nL.h("7n7AxoX4wZV6sHOGIdAyvo1t6AgGLlfRnjl6Q2f0c3OFXwvcrhoKMxUdo+jMEXpN0k+zl0LAmk9Aw2oC0B38hQw=", -1532444540);
        aOr = nL.h("NHqFccTBElv0xRFDJW8Sd12ys195Ung4qXbbn/NymIKThNF1wtG1S9rK/Trc4tA9EBN94nSkq5sQ7ItqcQ==", -60206812);
        aOs = nL.h("BZOn8Wgy97bca+3qhZwu2sjiuqgkzBlSNKPR8+rYcAUVGIj3X07fBbUYvAxj", -459438101);
        aOt = nL.h("AdaV1eRuJY2bx0Cxr+8GBlYbL0zozvhfCwYp", 1367404510);
        aOu = nL.h("NnYFP8bbyDpvyhRFPUSX/x5dIg==", 1322497530);
        aOv = nL.h("tNVWHtRvo869KyaPLRGpiexyxJHqmAlZBHn3EOcy", 868977865);
        aOw = nL.h("2/Oj/UHA", 1097324633);
        aOx = nL.h("uSB1sSXkr8QuntlL9Xs/rCgvjfBk0H/O8A+rGhJEvNWuGLOVKA==", -591970985);
        aOy = nL.h("8a6VrQBPh1f82FPHB+7o9g==", -13449237);
        aOz = nL.h("maehCjBNhbo=", 2112096461);
        aOA = nL.h("v1WBKpUBL4MecR4=", 756936233);
        aOB = nL.h("5ViEuw==", -1073702719);
        aOC = nL.h("WyYVI5yI1Qhe", 550381550);
        aOD = nL.h("3Pk7Er7UlITFBrVzTssdS3AQIhf2ww==", -1584623795);
        aOE = nL.h("1ulM/3Yfd+4XzVnkJZ8=", -1442088661);
        aOF = nL.h("hXCm57IqhpfF", -1103898274);
        aOG = nL.h("f7x4h2eNBk0=", -1524982833);
        aOH = nL.h("BDd0jldAlKjYefjyit7ophf+Tdo=", -728960890);
        aOI = nL.h("kkCN9MZGgxpNBl3TNkUu", -744771264);
        aOJ = nL.h("txYdu+RSKuS+FKoObYMrzODsyVsvszXSlYkAC3FLgr2IYKoqe9PtQV7SMQ==", 2134172920);
        aOK = nL.h("dfQukHbvZQ==", -765034059);
        aOL = nL.h("W6bFdg4=", 1008805898);
        aOM = nL.h("e4q76GDwu7wotlwGjzmpGwr3yS6+6NIHCC2VGUHx7vadJagO3cQ=", 597654209);
        aON = nL.h("8tS1I7ttQ3QcB8w=", -2008958454);
        aOO = nL.h("edFA/QjIiBSvKTFjmSBcnuLRUzRAQ17HXR9UYoL+pi6/gG53y30=", -978158025);
        aOP = nL.h("0nzZsVkfl+wd8SNgHKoqWJmRYy006qLJ/yKZjIHWne+fPBOWvwQ+84lFm7uyiyLoDdszcog=", 1951156528);
        aOQ = nL.h("A1BR4aNcg8gLkIcwBM+wOZD5xIzP4w==", -87986494);
        aOR = nL.h("0fRmFOB0mPVQ0SUSAkSj461eB30n+kPix+U=", 550286839);
        aOS = nL.h("JQXJduG+W4OIVLQr9Fs7dj30HaoY8Fs=", -1472067432);
        aOT = nL.h("QwnK2WKD/Jam76VfBxVNiw==", -1380338324);
        aOU = nL.h("9D6eZQTb2lntQbMUHJVDbeRRfKWeyg==", 1485164772);
        aOV = nL.h("xSmTXfCO", -1436587267);
        aOW = nL.h("d90=", -1647442413);
        aOX = nL.h("m2fhse8r5707zgfPQcnnzvsvcNYCSXUdJlhBU919M61dFxZRp/5/eEmzHbHuLvYXeQ==", 1753859027);
        aOY = nL.h("Vdidn+CIuA==", 1427600995);
        aOZ = nL.h("eoeVV+nf", 627163310);
        aPa = nL.h("IzbaCl/BgsdMmkJ9RtLG4Q==", -1815881746);
        aPb = nL.h("TXpzK+KwHUDczvQMWcJZeOAi", 2040656046);
        aPc = nL.h("oyottsE9B+UOMRy7kxQCfDg=", 2016264250);
        aPd = nL.h("egYWKNpRD0Da0pxtL2ZfVQGcpposI1gzdQH5VxIDUnYY38+EK2KI7aPpcQ==", -1868214418);
        aPe = nL.h("odJLkAfnbO317Z7OYuuNGx6P3Gldiw==", -723144822);
        aPf = nL.h("iaGJoM/D9ERr+XBxDrSfa5OE0sQ=", 65102218);
        aPg = nL.h("psc6iZuqC08f2uE103Q+pLlhvA==", 296326201);
        aPh = nL.h("AOsE/GJY6OE=", 1070173085);
        aPi = nL.h("OTvHTQMygqsrrBeJbdFIqTGQX7fGnjH9Y16N+xSqb87To4zRVPCx", 1838174512);
        aPj = nL.h("q6aMejDIvvIClsgjct34zAJf2/DGfCBOqvxoWTbt", 1295305876);
        aPk = nL.h("nGrzBiKZc92iw0kknP9Yvol4GEOV", -821176079);
        aPl = nL.h("t8IwHg6rj35n9h+yazQQ", 444508427);
        aOm = lc.a(LivingEntity.class, aPl, false, Integer.TYPE);
    }
}

