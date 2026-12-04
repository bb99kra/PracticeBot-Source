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
import org.bukkit.event.Event.Result;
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
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.RegisteredListener;
import org.bukkit.util.Vector;

public class fL implements Listener {
   private Listener aOi;
   gh aOj;
   private final hT aOk;
   private final ListMultimap<kS, NPC> aOl = ArrayListMultimap.create(64, 4);
   private static final MethodHandle aOm = lc.a(LivingEntity.class, fL.aPl, false, int.class);

   fL(gh var1) {
      this.aOj = var1;
      this.aOk = new hT();

      try {
         Class.forName(aOn);
         Bukkit.getPluginManager().registerEvents(new fM(this), var1);
      } catch (Throwable var11) {
         Bukkit.getPluginManager().registerEvents(new fN(this), var1);
      }

      try {
         Class.forName(aOo);
         Bukkit.getPluginManager().registerEvents(new fO(this, var1), var1);
      } catch (Throwable var10) {
      }

      try {
         Class.forName(aOp);
         Bukkit.getPluginManager().registerEvents(new fP(this, var1), var1);
      } catch (Throwable var9) {
      }

      Class var2 = null;

      try {
         var2 = Class.forName(aOq);
      } catch (ClassNotFoundException var8) {
      }

      if (var2 != null) {
         this.aa(var2);
      }

      Class var3 = null;

      try {
         var3 = Class.forName(aOr);
      } catch (ClassNotFoundException var7) {
      }

      if (var3 != null) {
         this.ac(var3);
      }

      Class var4 = null;

      try {
         var4 = Class.forName(aOs);
      } catch (ClassNotFoundException var6) {
      }

      if (var4 != null) {
         this.ab(var4);
      }
   }

   private void a(CommandSenderCreateNPCEvent var1) {
      if (!var1.kW().hasPermission(aOt)) {
         int var2 = gw.DEFAULT_NPC_LIMIT.asInt();
         int var3 = gw.MAX_NPC_LIMIT_CHECKS.asInt();

         for (int var4 = var3; var4 >= 0; var4--) {
            if (var1.kW().hasPermission(aOu + var4)) {
               var2 = var4;
               break;
            }
         }

         if (var2 >= 0) {
            int var7 = 0;

            for (NPC var6 : this.aOj.il()) {
               if (!var1.getNPC().equals(var6) && var6.o(Owner.class) && var6.n(Owner.class).isOwnedBy(var1.kW())) {
                  var7++;
               }
            }

            int var8 = var7 + 1;
            if (var8 > var2) {
               var1.setCancelled(true);
               var1.h1(Messaging.c(aOv, var2));
            }
         }
      }
   }

   private Iterable<NPC> oT() {
      return Iterables.filter(Iterables.concat(this.aOj.ik()), Objects::nonNull);
   }

   void a(ChunkEvent var1) {
      kS var2 = new kS(var1.getChunk());
      Runnable var3 = () -> this.a(var2, (Event)var1);
      if (var1 instanceof Cancellable) {
         var3.run();
      } else {
         Chunk var4 = var1.getChunk();
         NexusCoreAPI.in().a(var4.getWorld(), var4.getX(), var4.getZ(), var3);
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onChunkLoad(ChunkLoadEvent var1) {
      if (this.aOi == null) {
         this.a(var1);
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = true
   )
   public void onChunkUnload(ChunkUnloadEvent var1) {
      if (this.aOi == null) {
         ArrayList var2 = Lists.newArrayList(
            this.aOj
               .ii()
               .a(
                  var1.getWorld(),
                  new double[]{(var1.getChunk().getX() << 4) - 0.5, 0.0, (var1.getChunk().getZ() << 4) - 0.5},
                  new double[]{(var1.getChunk().getX() + 1 << 4) + 0.5, 256.0, (var1.getChunk().getZ() + 1 << 4) + 0.5}
               )
         );
         if (SpigotUtil.oE()[1] < 21) {
            for (Entity var6 : var1.getChunk().getEntities()) {
               NPC var7 = this.aOj.il().e(var6);
               if (var7 != null && var7.jw() != null && !var2.contains(var7)) {
                  var2.add(var7);
               }
            }
         }

         if (!var2.isEmpty()) {
            this.a(var1, var2);
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onNexusReload(NexusPreReloadEvent var1) {
      this.aOk.reset();
      this.aOl.clear();
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onCommandSenderCreateNPC(CommandSenderCreateNPCEvent var1) {
      this.a(var1);
   }

   @EventHandler
   public void onEntityBlockForm(EntityBlockFormEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getEntity());
      if (var2 != null) {
         if (var2.jw() instanceof Snowman) {
            boolean var3 = var2.o(SnowmanTrait.class) ? var2.n(SnowmanTrait.class).shouldFormSnow() : var2.ny();
            var1.setCancelled(!var3);
         }
      }
   }

   @EventHandler
   public void onEntityCombust(EntityCombustEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getEntity());
      if (var2 != null) {
         Object var3;
         if (var1 instanceof EntityCombustByEntityEvent) {
            var3 = new NPCCombustByEntityEvent((EntityCombustByEntityEvent)var1, var2);
         } else if (var1 instanceof EntityCombustByBlockEvent) {
            var3 = new NPCCombustByBlockEvent((EntityCombustByBlockEvent)var1, var2);
         } else {
            var3 = new NPCCombustEvent(var1, var2);
         }

         if (var2.nt()) {
            ((NPCCombustEvent)var3).setCancelled(true);
         }

         Bukkit.getPluginManager().callEvent((Event)var3);
         if (((NPCCombustEvent)var3).isCancelled()) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler(
      priority = EventPriority.LOWEST
   )
   public void onEntityDamage(EntityDamageEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getEntity());
      if (var2 == null) {
         if (var1 instanceof EntityDamageByEntityEvent) {
            var2 = this.aOj.il().e(((EntityDamageByEntityEvent)var1).getDamager());
            if (var2 == null) {
               return;
            }

            var1.setCancelled(!var2.mU().a(NPC$Metadata.DAMAGE_OTHERS, true));
            NPCDamageEntityEvent var8 = new NPCDamageEntityEvent(var2, (EntityDamageByEntityEvent)var1);
            Bukkit.getPluginManager().callEvent(var8);
            if (var8.isCancelled()) {
               var1.setCancelled(true);
            }
         }
      } else {
         if (var2.nt()) {
            var1.setCancelled(true);
         }

         if (var1 instanceof EntityDamageByEntityEvent) {
            NPCDamageByEntityEvent var3 = new NPCDamageByEntityEvent(var2, (EntityDamageByEntityEvent)var1);
            Bukkit.getPluginManager().callEvent(var3);
            if (!var3.isCancelled() || !(var3.lg() instanceof Player)) {
               return;
            }

            Player var4 = (Player)var3.lg();
            if (var2.o(ClickRedirectTrait.class)) {
               var2 = var2.n(ClickRedirectTrait.class).getRedirectToNPC();
               if (var2 == null) {
                  return;
               }
            }

            NPCLeftClickEvent var5 = new NPCLeftClickEvent(var2, var4);
            Bukkit.getPluginManager().callEvent(var5);
            if (var5.isCancelled()) {
               return;
            }

            if (var2.o(CommandTrait.class)) {
               var2.n(CommandTrait.class).dispatch(var4, im.LEFT);
            }
         } else {
            Object var7;
            if (var1 instanceof EntityDamageByBlockEvent) {
               var7 = new NPCDamageByBlockEvent(var2, (EntityDamageByBlockEvent)var1);
            } else {
               var7 = new NPCDamageEvent(var2, var1);
            }

            Bukkit.getPluginManager().callEvent((Event)var7);
            if (((NPCDamageEvent)var7).isCancelled()) {
               var1.setCancelled(true);
            }
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.LOW
   )
   public void onEntityDeath(EntityDeathEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getEntity());
      if (var2 != null) {
         if (!var2.mU().a(NPC$Metadata.DROPS_ITEMS, false)) {
            var1.getDrops().clear();
         }

         Location var3 = var2.nr();
         Bukkit.getPluginManager().callEvent(new NPCDeathEvent(var2, var1));
         var2.a(DespawnReason.DEATH);
         int var4 = var2.mU().a(NPC$Metadata.RESPAWN_DELAY, -1);
         if (var4 >= 0) {
            int var5 = var1.getEntity() instanceof LivingEntity ? 20 : 2;
            NexusCoreAPI.in().a(var3, () -> {
               if (!var2.nv() && var2.nb().h(var2.iE()) == var2) {
                  Location var2x = var3;
                  if (var2.o(HomeTrait.class) && var2.l(HomeTrait.class).getHomeLocation() != null) {
                     var2x = var2.l(HomeTrait.class).getHomeLocation();
                  }

                  var2.a(var2x, SpawnReason.TIMED_RESPAWN);
               }
            }, (long)(var4 + var5));
         }
      }
   }

   @EventHandler
   public void onEntityPortal(EntityPortalEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getEntity());
      if (var2 != null && var2.jw().getType() == EntityType.PLAYER) {
         var1.setCancelled(true);
         var2.a(DespawnReason.PENDING_RESPAWN);
         var1.getTo().getChunk();
         var2.a(var1.getTo(), SpawnReason.RESPAWN);
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void onEntitySpawn(CreatureSpawnEvent var1) {
      if (var1.isCancelled() && this.aOj.il().f(var1.getEntity())) {
         var1.setCancelled(false);
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onEntityTame(EntityTameEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getEntity());
      if (var2 != null && var2.nt()) {
         var1.setCancelled(true);
      }
   }

   @EventHandler(
      priority = EventPriority.LOWEST
   )
   public void onEntityTarget(EntityTargetEvent var1) {
      Entity var2 = var1.getTarget();
      NPC var3 = this.aOj.il().e(var2);
      Entity var4 = var1.getEntity();
      if (var3 != null) {
         EntityTargetNPCEvent var5 = new EntityTargetNPCEvent(var1, var3);
         var5.setCancelled(!var3.l(TargetableTrait.class).isTargetable());
         Bukkit.getPluginManager().callEvent(var5);
         if (var5.isCancelled()) {
            var1.setCancelled(true);
            return;
         }

         if (var1.isCancelled() || !(var4 instanceof Mob)) {
            return;
         }

         var3.l(TargetableTrait.class).addTargeter(var4.getUniqueId());
      } else if (var4 instanceof Mob) {
         NPC var6 = this.aOj.il().e(((Mob)var4).getTarget());
         if (var6 == null) {
            return;
         }

         var6.l(TargetableTrait.class).removeTargeter(var4.getUniqueId());
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onItemDespawn(ItemDespawnEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getEntity());
      if (var2 != null) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void onNavigationBegin(NavigationBeginEvent var1) {
      this.aOk.bs(var1.getNPC());
   }

   @EventHandler
   public void onNavigationComplete(NavigationCompleteEvent var1) {
      this.aOk.bt(var1.getNPC());
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onNPCDespawn(NPCDespawnEvent var1) {
      if (var1.lo() != DespawnReason.PLUGIN && var1.lo() != DespawnReason.REMOVAL && var1.lo() != DespawnReason.RELOAD) {
         Messaging.m(() -> Joiner.on(' ').join(aPh, var1.getNPC(), new Object[]{aPi + var1.lo().name()}));
      } else {
         Messaging.m(() -> Joiner.on(' ').join(aPj, var1.getNPC(), new Object[]{aPk + var1.lo()}));

         for (kS var4 : Lists.newArrayList(this.aOl.keySet())) {
            this.aOl.remove(var4, var1.getNPC());
         }
      }

      this.aOk.br(var1.getNPC());
   }

   @EventHandler
   public void onNPCKnockback(NPCKnockbackEvent var1) {
      var1.setCancelled(var1.getNPC().nt());
      if (var1.getNPC().mU().b(NPC$Metadata.KNOCKBACK)) {
         var1.setCancelled(!var1.getNPC().mU().a(NPC$Metadata.KNOCKBACK, true));
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onNPCLinkToPlayer(NPCLinkToPlayerEvent var1) {
      NPC var2 = var1.getNPC();
      if (var2.nv()) {
         lc.markPoseDirty(var2.jw());
      }

      if (var2.jw() instanceof hZ) {
         hZ var3 = (hZ)var2.jw();
         if (hQ.aK(var3.getSkinName())) {
            hQ.c(var3).a(var3);
         }

         if (var2.jw() instanceof Player) {
            this.a(var1);
         }
      }

      if (var2.mU().b(NPC$Metadata.HOLOGRAM_RENDERER)) {
         iI var4 = var2.mU().a(NPC$Metadata.HOLOGRAM_RENDERER);
         NexusCoreAPI.in().a(var1.le(), () -> var4.e(var2, var1.le()), 2L);
      }
   }

   @EventHandler
   public void onNPCNeedsRespawn(gg var1) {
      kS var2 = var1.oX();
      if (!this.aOl.containsEntry(var2, var1.getNPC())) {
         Messaging.d(aOw, var1.getNPC(), aOx);
         this.aOl.put(var2, var1.getNPC());
      }
   }

   private void a(NPCLinkToPlayerEvent var1) {
      Entity var2 = var1.getNPC().jw();
      boolean var3 = var1.getNPC().mU().a(NPC$Metadata.RESET_YAW_ON_SPAWN, gw.RESET_YAW_ON_SPAWN.asBoolean());
      boolean var4 = lc.sendTabListAdd(var1.le(), (Player)var2);
      if (var4 && var1.getNPC().nx()) {
         NexusCoreAPI.in().a(var2.getLocation(), () -> {
            if (var2.isValid() && var1.le().isValid()) {
               lc.a(var1.le(), (Player)var2);
               lc.a(var2, ImmutableList.of(var1.le()), null, null, lc.getHeadYaw(var2));
               if (var3) {
                  lh.ARM_SWING.play((Player)var2, var1.le());
               }
            }
         }, (long)gw.TABLIST_REMOVE_PACKET_DELAY.asTicks());
      } else {
         lc.a(var2, ImmutableList.of(var1.le()), null, null, lc.getHeadYaw(var2));
         if (var3) {
            NexusCoreAPI.in().a(var2, () -> lh.ARM_SWING.play((Player)var2, var1.le()));
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onNPCRemove(NPCRemoveEvent var1) {
      for (kS var4 : Lists.newArrayList(this.aOl.keySet())) {
         this.aOl.remove(var4, var1.getNPC());
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onNPCSeenByPlayer(NPCSeenByPlayerEvent var1) {
      NPC var2 = var1.getNPC();
      PlayerFilter var3 = var2.n(PlayerFilter.class);
      if (var3 != null) {
         var1.setCancelled(var3.onSeenByPlayer(var1.le()));
      }

      ClickRedirectTrait var4 = var2.n(ClickRedirectTrait.class);
      if (var4 != null) {
         if (var2.mU().b(NPC$Metadata.HOLOGRAM_RENDERER) && !var4.getRedirectToNPC().l(HologramTrait.class).onSeenByPlayer(var1.le())) {
            var1.setCancelled(true);
            return;
         }

         var2 = var4.getRedirectToNPC();
      }

      var3 = var2.n(PlayerFilter.class);
      if (var3 != null) {
         var1.setCancelled(var3.onSeenByPlayer(var1.le()));
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onNPCSpawn(NPCSpawnEvent var1) {
      this.aOk.bu(var1.getNPC());
      Messaging.m(() -> Joiner.on(' ').join(aPf, var1.getNPC(), new Object[]{aPg + var1.lE()}));

      for (kS var4 : Lists.newArrayList(this.aOl.keySet())) {
         this.aOl.remove(var4, var1.getNPC());
      }
   }

   @EventHandler
   public void onPlayerChangedWorld(PlayerChangedWorldEvent var1) {
      this.aOk.removePlayer(var1.getPlayer().getUniqueId());
      this.aOk.a(var1.getPlayer(), 20L, true);
      if (this.aOj.il().e(var1.getPlayer()) != null) {
         NexusCoreAPI.in().a(var1.getPlayer(), () -> {
            lc.s(var1.getPlayer());
            lc.removeFromServerPlayerList(var1.getPlayer());
         }, 1L);
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerCreateNPC(PlayerCreateNPCEvent var1) {
      this.a(var1);
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.LOW
   )
   public void onPlayerDeath(PlayerDeathEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getEntity());
      if (var2 != null) {
         if (var2.ne() && var1.getDeathMessage() != null) {
            var1.setDeathMessage(var1.getDeathMessage().replace(var1.getEntity().getName(), var2.mX()));
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerFish(PlayerFishEvent var1) {
      if (this.aOj.il().f(var1.getCaught()) && this.aOj.il().e(var1.getCaught()).nt()) {
         var1.setCancelled(true);
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void onPlayerInteract(PlayerInteractEvent var1) {
      if (aOm != null) {
         AttributeInstance var2 = var1.getPlayer().getAttribute(Attribute.ENTITY_INTERACTION_RANGE);
         Entity var3 = null;

         try {
            var3 = (Entity)aOm.invoke((Player)var1.getPlayer(), (int)(var2 == null ? 3 : (int)Math.ceil(var2.getValue())));
         } catch (Throwable var5) {
            var5.printStackTrace();
         }

         NPC var4 = this.aOj.il().e(var3);
         if (var4 != null && var4.o(CommandTrait.class)) {
            var1.setUseItemInHand(Result.DENY);
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.HIGHEST
   )
   public void onPlayerInteractEntity(PlayerInteractEntityEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getRightClicked());
      if (var2 != null && !lp.a(var1)) {
         ClickRedirectTrait var3 = var2.n(ClickRedirectTrait.class);
         if (var3 == null || (var2 = var3.getRedirectToNPC()) != null) {
            Player var4 = var1.getPlayer();
            NPCRightClickEvent var5 = new NPCRightClickEvent(var2, var4);
            if (var1.getPlayer().getItemInHand().getType() == Material.NAME_TAG) {
               var5.y(var2.nt());
            }

            if (var2.jw() instanceof Ageable && var1.getPlayer().getItemInHand().getType().name().equalsIgnoreCase(aOy)) {
               var5.y(var2.nt());
            }

            Bukkit.getPluginManager().callEvent(var5);
            if (var5.isCancelled()) {
               var1.setCancelled(true);
            } else {
               if (var2.o(CommandTrait.class)) {
                  var2.n(CommandTrait.class).dispatch(var4, im.RIGHT);
                  var5.y(true);
               }

               if (var5.lC()) {
                  var1.setCancelled(true);
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onPlayerJoin(PlayerJoinEvent var1) {
      this.aOk.a(var1.getPlayer(), gw.INITIAL_PLAYER_JOIN_SKIN_PACKET_DELAY.asTicks(), true);
      this.aOj.ii().onJoin(var1);
      this.aOj.pc().addPlayer(var1.getPlayer());
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerLeashEntity(PlayerLeashEntityEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getEntity());
      if (var2 != null) {
         if (var2.mU().a(NPC$Metadata.LEASH_PROTECTED, var2.nt())) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onPlayerMove(PlayerMoveEvent var1) {
      this.aOk.x(var1.getPlayer());
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onPlayerQuit(PlayerQuitEvent var1) {
      gR.s(var1.getPlayer());
      if (var1.getPlayer().isInsideVehicle()) {
         NPC var2 = this.aOj.il().e(var1.getPlayer().getVehicle());
         if (var2 != null) {
            var1.getPlayer().leaveVehicle();
         }
      }

      this.aOk.removePlayer(var1.getPlayer().getUniqueId());
      this.aOj.ii().onQuit(var1);
      this.aOj.pc().removePlayer(var1.getPlayer());
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onPlayerRespawn(PlayerRespawnEvent var1) {
      this.aOk.a(var1.getPlayer(), 15L, true);
   }

   @EventHandler
   public void onPlayerShearEntityEvent(PlayerShearEntityEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getEntity());
      if (var2 != null) {
         if (var2.nt()) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerTeleport(PlayerTeleportEvent var1) {
      this.aOk.a(var1.getPlayer(), 15L, true);
   }

   @EventHandler
   public void onPluginDisable(PluginDisableEvent var1) {
      PluginDescriptionFile var2 = var1.getPlugin().getDescription();

      for (String var4 : Iterables.concat(var2.getDepend(), var2.getSoftDepend())) {
         if (var4.equalsIgnoreCase(aOz) && this.aOj.isEnabled()) {
            this.aOj.ph();
            break;
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPotionSplashEvent(PotionSplashEvent var1) {
      for (LivingEntity var3 : var1.getAffectedEntities()) {
         NPC var4 = this.aOj.il().e(var3);
         if (var4 != null && var4.nt()) {
            var1.setIntensity(var3, 0.0);
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onProjectileHit(ProjectileHitEvent var1) {
      NPC var2 = NexusCoreAPI.il().e(var1.getHitEntity());
      if (var2 != null && var2.nt() && var1.getEntityType().name().contains(aOA)) {
         var1.setCancelled(true);
      } else if (var1.getEntity() instanceof FishHook) {
         lc.removeHookIfNecessary((FishHook)var1.getEntity());
         new fQ(this, var1).a(this.aOj, var1.getEntity(), null, 0L, 1L);
      }
   }

   @EventHandler
   public void onVehicleDamage(VehicleDamageEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getVehicle());
      if (var2 != null) {
         var1.setCancelled(var2.nt());
         NPCVehicleDamageEvent var3 = new NPCVehicleDamageEvent(var2, var1);
         Bukkit.getPluginManager().callEvent(var3);
         if (var3.isCancelled() && var3.lg() instanceof Player) {
            Player var4 = (Player)var3.lg();
            NPCLeftClickEvent var5 = new NPCLeftClickEvent(var2, var4);
            Bukkit.getPluginManager().callEvent(var5);
            if (var2.o(CommandTrait.class)) {
               var2.n(CommandTrait.class).dispatch(var4, im.LEFT);
            }
         }
      }
   }

   @EventHandler
   public void onVehicleDestroy(VehicleDestroyEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getVehicle());
      if (var2 != null) {
         var1.setCancelled(var2.nt());
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onVehicleEnter(VehicleEnterEvent var1) {
      NPC var2 = this.aOj.il().e(var1.getVehicle());
      NPC var3 = this.aOj.il().e(var1.getEntered());
      if (var2 == null) {
         if (var3 != null && var3.nt() && (var1.getVehicle().getType().name().contains(aOB) || var1.getVehicle() instanceof Minecart)) {
            var1.setCancelled(true);
         }
      } else if (var3 == null && var2.jw() instanceof Vehicle) {
         if (!var2.o(Controllable.class) || !var2.n(Controllable.class).isEnabled()) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = true
   )
   public void onWorldUnload(WorldUnloadEvent var1) {
      for (NPC var3 : this.oT()) {
         if (var3 != null && var3.nv() && var3.jw().getWorld().equals(var1.getWorld())) {
            boolean var4;
            if (SpigotUtil.oF()) {
               NexusCoreAPI.in().a(var3.jw(), () -> var3.a(DespawnReason.WORLD_UNLOAD));
               var4 = true;
            } else {
               var4 = var3.a(DespawnReason.WORLD_UNLOAD);
            }

            if (!var4) {
               for (kS var6 : Lists.newArrayList(this.aOl.keySet())) {
                  if (var1.getWorld().getUID().equals(var6.bzg)) {
                     this.a(var6, var1);
                  }
               }

               var1.setCancelled(true);
               return;
            }

            if (var3.nv()) {
               this.aOl.put(new kS(var3.jw().getLocation()), var3);
               Messaging.d(aOC, var3, aOD, var1.getWorld().getName());
            }
         }
      }

      this.aOj.ii().onWorldUnload(var1);
   }

   private void aa(Class<?> var1) {
      try {
         HandlerList var2 = (HandlerList)var1.getMethod(aOE).invoke(null);
         Method var3 = var1.getMethod(aOF);
         Method var4 = var1.getMethod(aOG);
         Method var5 = var1.getMethod(aOH);
         Method var6 = var1.getMethod(aOI);
         var2.register(new RegisteredListener(new fR(this), (var5x, var6x) -> {
            try {
               if (var6x.getClass() != var1) {
                  return;
               }

               Entity var7x = (Entity)var3.invoke(var6x);
               if (!(var7x instanceof hz)) {
                  return;
               }

               NPC var8 = ((hz)var7x).getNPC();
               Entity var9 = (Entity)var4.invoke(var6x);
               float var10 = (Float)var5.invoke(var6x);
               Vector var11 = (Vector)var6.invoke(var6x);
               NPCKnockbackEvent var12 = new NPCKnockbackEvent(var8, var10, var11, var9);
               Bukkit.getPluginManager().callEvent(var12);
               ((Cancellable)var6x).setCancelled(var12.isCancelled());
            } catch (Throwable var13) {
               var13.printStackTrace();
            }
         }, EventPriority.NORMAL, this.aOj, true));
      } catch (Throwable var7) {
         Messaging.f(aOJ);
         var7.printStackTrace();
      }
   }

   private void ab(Class<?> var1) {
      try {
         HandlerList var2 = (HandlerList)var1.getMethod(aOE).invoke(null);
         Method var3 = var1.getMethod(aOF);
         Method var4 = var1.getMethod(aOK);
         Method var5 = var1.getMethod(aOL);
         var2.register(new RegisteredListener(new fS(this), (var4x, var5x) -> {
            if (NPCMoveEvent.getHandlerList().getRegisteredListeners().length != 0 && var5x.getClass() == var1) {
               try {
                  Entity var6x = (Entity)var3.invoke(var5x);
                  if (!(var6x instanceof hz)) {
                     return;
                  }

                  NPC var7 = ((hz)var6x).getNPC();
                  Location var8 = (Location)var4.invoke(var5x);
                  Location var9 = ((Location)var5.invoke(var5x)).clone();
                  NPCMoveEvent var10 = new NPCMoveEvent(var7, var8, var9);
                  Bukkit.getPluginManager().callEvent(var10);
                  if (var10.isCancelled()) {
                     Location var13 = var10.lt();
                     NexusCoreAPI.in().a(var6x, () -> SpigotUtil.a(var6x, var13), 1L);
                     return;
                  }

                  Location var11 = var10.lu();
                  if (var11.getWorld() != var9.getWorld() || var11.distance(var9) > 0.001) {
                     NexusCoreAPI.in().a(var6x, () -> SpigotUtil.a(var6x, var11), 1L);
                  }
               } catch (Throwable var12) {
                  var12.printStackTrace();
               }
            }
         }, EventPriority.NORMAL, this.aOj, true));
      } catch (Throwable var6) {
         Messaging.f(aOM);
         var6.printStackTrace();
      }
   }

   private void ac(Class<?> var1) {
      try {
         HandlerList var2 = (HandlerList)var1.getMethod(aOE).invoke(null);
         Method var3 = var1.getMethod(aOF);
         Method var4 = var1.getMethod(aON);
         Method var5 = var1.getMethod(aOI);
         var2.register(new RegisteredListener(new fT(this), (var4x, var5x) -> {
            if (NPCPushEvent.getHandlerList().getRegisteredListeners().length != 0 && var5x.getClass() == var1) {
               try {
                  Entity var6x = (Entity)var3.invoke(var5x);
                  if (!(var6x instanceof hz)) {
                     return;
                  }

                  NPC var7 = ((hz)var6x).getNPC();
                  Entity var8 = (Entity)var4.invoke(var5x);
                  Vector var9 = (Vector)var5.invoke(var5x);
                  NPCPushEvent var10 = new NPCPushEvent(var7, var9, var8);
                  if (var8 == null && !var7.mU().a(NPC$Metadata.COLLIDABLE, !var7.nt())) {
                     var10.setCancelled(true);
                  }

                  Bukkit.getPluginManager().callEvent(var10);
                  ((Cancellable)var5x).setCancelled(var10.isCancelled());
               } catch (Throwable var11) {
                  var11.printStackTrace();
               }
            }
         }, EventPriority.NORMAL, this.aOj, true));
      } catch (Throwable var6) {
         Messaging.f(aOO);
         var6.printStackTrace();
      }
   }

   private void a(kS var1, Event var2) {
      ArrayList var3 = Lists.newArrayList(this.aOl.get(var1));
      if (var3.size() > 0) {
         Messaging.m(() -> Joiner.on(' ').join(aPe, var1, new Object[]{aOV, var2, aOW, var1}));
      }

      for (int var4 = 0; var4 < var3.size(); var4++) {
         NPC var5 = (NPC)var3.get(var4);
         if (var5.nb().N(var5.mY()) != var5) {
            Messaging.m(() -> aPd + var5);
         } else if (var5.nv()) {
            Messaging.m(() -> aPb + var5 + aPc);
         } else {
            boolean var6 = this.am(var5);
            if (!var6) {
               var3.remove(var4--);
               Messaging.m(() -> Joiner.on(' ').join(aPa, var5, new Object[]{aOZ, var2, aOW, var1}));
            } else {
               Messaging.m(() -> Joiner.on(' ').join(aOY, var5, new Object[]{aOZ, var2, aOW, var1}));
            }
         }
      }

      for (NPC var8 : var3) {
         this.aOl.remove(var1, var8);
      }
   }

   private boolean am(NPC var1) {
      Location var2 = var1.l(CurrentLocation.class).getLocation();
      if (var2 == null) {
         Messaging.m(() -> aOX + var1);
         return false;
      } else {
         return var1.a(var2, SpawnReason.CHUNK_LOAD);
      }
   }

   void a(ChunkEvent var1, List<NPC> var2) {
      kS var3 = new kS(var1.getChunk());
      boolean var4 = false;
      if (var2.size() > 0) {
         Messaging.m(() -> Joiner.on(' ').join(aOU, var3, new Object[]{aOV, var1, aOW, var3}));
      }

      for (NPC var6 : var2) {
         if (!this.aOl.containsValue(var6)) {
            if (!var6.a(DespawnReason.CHUNK_UNLOAD)) {
               if (var1 instanceof Cancellable) {
                  ((Cancellable)var1).setCancelled(true);
                  Messaging.m(() -> aOR + var3);
                  this.a(var3, (Event)var1);
                  return;
               }

               Messaging.m(() -> Joiner.on(' ').join(aOS, var6, new Object[]{aOT}));
               var4 = true;
               this.aOl.put(var3, var6);
            } else {
               this.aOl.put(var3, var6);
               Messaging.m(() -> Joiner.on(' ').join(aOC, var6, new Object[]{aOQ, var3}));
            }
         }
      }

      if (var4) {
         Messaging.m(() -> Joiner.on(' ').join(aOP, var3, new Object[0]));
         Chunk var7 = var1.getChunk();
         NexusCoreAPI.in().a(var7.getWorld(), var7.getX(), var7.getZ(), () -> {
            if (!var1.getChunk().isLoaded()) {
               var1.getChunk().load();
            }
         }, 10L);
      }
   }
}
