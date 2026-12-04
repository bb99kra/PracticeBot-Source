package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.EntityTarget;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.ai.PathfinderType;
import com.sheldera.nexusnpc.api.ai.StuckAction;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.TeleportStuckAction;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.ai.event.NavigationBeginEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigationCancelEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigationCompleteEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigationReplaceEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigationStuckEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigatorCallback;
import com.sheldera.nexusnpc.api.astar.pathfinder.DoorExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.FallingExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.FlyingBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.JumpingExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.SwimmingExaminer;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ChunkTicketTrait;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

public class hA implements Navigator, Runnable {
   private kS biK;
   private final NavigatorParameters biL = new NavigatorParameters()
      .c(0.3F)
      .e(gw.DEFAULT_PATHFINDING_RANGE.asFloat())
      .s(gw.DEBUG_PATHFINDING.asBoolean())
      .b((var0, var1x) -> {
         lc.attack(var0, var1x);
         return true;
      })
      .h(gw.NPC_ATTACK_DISTANCE.asDouble())
      .y1(gw.DEFAULT_PATHFINDER_UPDATE_PATH_RATE.asTicks())
      .j(gw.DEFAULT_DISTANCE_MARGIN.asDouble())
      .k(gw.DEFAULT_PATH_DISTANCE_MARGIN.asDouble())
      .y0(gw.DEFAULT_STATIONARY_DURATION.asTicks())
      .a(TeleportStuckAction.apo)
      .a(pO())
      .h(gw.DEFAULT_STRAIGHT_LINE_TARGETING_DISTANCE.asFloat())
      .i(gw.DEFAULT_DESTINATION_TELEPORT_MARGIN.asDouble())
      .x1(gw.PATHFINDER_FALL_DISTANCE.asInt());
   private PathStrategy biM;
   private int biN;
   private int biO;
   private int biP;
   private NavigatorParameters biQ = this.biL;
   private final NPC biR;
   private boolean apl;
   private iV biS;
   private int ape;
   private static boolean SUPPORT_CHUNK_TICKETS = true;
   private static final float biT = 0.3F;

   private static PathfinderType pO() {
      String var0 = gw.PATHFINDER_TYPE.asString().trim().toUpperCase(Locale.ROOT);
      if (var0.equals(biU)) {
         var0 = biV;
      } else if (var0.equals(biW)) {
         var0 = biW;
      }

      return aG(var0);
   }

   private static PathfinderType aG(String var0) {
      try {
         return PathfinderType.valueOf(var0);
      } catch (IllegalArgumentException var2) {
         return PathfinderType.NEXUS;
      }
   }

   public hA(NPC var1) {
      this.biR = var1;
      if (var1.mU().a(NPC$Metadata.DISABLE_DEFAULT_STUCK_ACTION, !gw.DEFAULT_STUCK_ACTION.asString().contains(biX))) {
         this.biL.a(null);
      }

      this.biL.a(new MinecraftBlockExaminer(var1));
      this.biL.a(new SwimmingExaminer());
      if (gw.NEXUS_PATHFINDER_JUMPS.asBoolean()) {
         this.biL.a(new JumpingExaminer(() -> (int)Math.ceil(var1.jw().getHeight()), () -> this.iK().jg()));
      }
   }

   @Override
   public void cancelNavigation() {
      this.d(CancelReason.PLUGIN);
   }

   @Override
   public void a(CancelReason var1) {
      this.d(var1);
   }

   @Override
   public boolean c(Location var1) {
      return this.a(var1, this.biL.iT());
   }

   @Override
   public boolean a(Location var1, NavigatorParameters var2) {
      if (!this.biL.je().isNexus() && this.biR.jw() instanceof LivingEntity) {
         return lc.canNavigateTo(this.biR.jw(), var1, var2);
      } else {
         if (this.biR.ns()) {
            var2.a(new FlyingBlockExaminer());
         }

         hm var3 = new hm(var2, this.biR.nr(), var1);
         var3.pK();
         return var3.bhU != null;
      }
   }

   @Override
   public NavigatorParameters iI() {
      return this.biL;
   }

   @Override
   public EntityTarget iJ() {
      return this.biM instanceof EntityTarget ? (EntityTarget)this.biM : null;
   }

   @Override
   public NavigatorParameters iK() {
      return this.isNavigating() ? this.biQ : this.biL;
   }

   @Override
   public NPC getNPC() {
      return this.biR;
   }

   @Override
   public PathStrategy iL() {
      return this.biM;
   }

   @Override
   public Location getTargetAsLocation() {
      return this.isNavigating() ? this.biM.getTargetAsLocation() : null;
   }

   @Override
   public TargetType getTargetType() {
      return this.isNavigating() ? this.biM.getTargetType() : null;
   }

   @Override
   public boolean isNavigating() {
      return this.biM != null && !this.iH();
   }

   @Override
   public boolean iH() {
      return this.apl;
   }

   public void load(DataKey var1) {
      if (var1.A(biY)) {
         this.biL.e((float)var1.getDouble(biY));
      }

      if (var1.A(biZ)) {
         String var2 = var1.getString(biZ);
         this.biL.a(aG(var2));
      }

      if (var1.A(bja)) {
         this.biL.y0(var1.getInt(bja));
      }

      if (var1.A(bjb)) {
         this.biL.j(var1.getDouble(bjb));
      }

      if (var1.A(bjc)) {
         this.biL.i(var1.getDouble(bjc));
      }

      if (var1.A(bjd)) {
         this.biL.y1(var1.getInt(bjd));
      }

      if (var1.A(bje)) {
         this.biL.x1(var1.getInt(bje));
      }

      this.biL.g((float)var1.getDouble(bjf, 1.0));
      this.biL.r(var1.getBoolean(bjg));
      if (!var1.getBoolean(bjh) && this.biL.jk() == TeleportStuckAction.apo) {
         this.biL.a(null);
      }
   }

   public void onDespawn() {
      this.d(CancelReason.NPC_DESPAWNED);
   }

   public void onSpawn() {
      this.biL.c(lc.getMovementSpeed(this.biR.jw()));
      this.pR();
   }

   @Override
   public void run() {
      this.pQ();
      if (this.isNavigating() && this.biR.nv() && !this.iH()) {
         Location var1 = this.biR.nr();
         Location var2 = this.getTargetAsLocation();
         if (!var1.getWorld().equals(var2.getWorld()) || var1.distance(var2) > this.biQ.jf()) {
            this.d(CancelReason.STUCK);
         } else if (!this.pS()) {
            this.pR();
            if (this.biQ.iW() > 0.0 && this.biQ.a(var1, var2, this.biQ.iW())) {
               Location var5 = var1.clone();
               Location var7 = var2.clone();
               var7.setYaw(var5.getYaw());
               var7.setPitch(var5.getPitch());
               this.biR.a(var7, TeleportCause.PLUGIN);
            } else {
               boolean var3 = this.biM.update();
               if (!var3) {
                  this.biQ.run();
               }

               if (this.biQ.jc() != null) {
                  if (this.biS == null) {
                     RotationTrait var4 = this.biR.l(RotationTrait.class);
                     this.biS = var4.createPacketSession(var4.getGlobalParameters().qE().k(var0 -> true).ap(true));
                  }

                  this.biS.qB().n(this.biQ.jc().apply(this));
               }

               if (!var3) {
                  return;
               }
            }

            if (this.biM.getCancelReason() != null) {
               this.d(this.biM.getCancelReason());
            } else {
               NavigationCompleteEvent var6 = new NavigationCompleteEvent(this);
               PathStrategy var8 = this.biM;
               Bukkit.getPluginManager().callEvent(var6);
               if (var8 == this.biM) {
                  this.d(null);
               }
            }
         }
      }
   }

   public void save(DataKey var1) {
      if (this.biL.jf() != gw.DEFAULT_PATHFINDING_RANGE.asFloat()) {
         var1.setDouble(biY, this.biL.jf());
      } else {
         var1.B(biY);
      }

      if (this.biL.ji() != gw.DEFAULT_STATIONARY_DURATION.asTicks()) {
         var1.setInt(bja, this.biL.ji());
      } else {
         var1.B(bja);
      }

      if (this.biL.iW() != gw.DEFAULT_DESTINATION_TELEPORT_MARGIN.asDouble()) {
         var1.setDouble(bjc, this.biL.iW());
      } else {
         var1.B(bjc);
      }

      if (this.biL.iX() != gw.DEFAULT_DISTANCE_MARGIN.asDouble()) {
         var1.setDouble(bjb, this.biL.iX());
      } else {
         var1.B(bjb);
      }

      if (this.biL.jl() != gw.DEFAULT_PATHFINDER_UPDATE_PATH_RATE.asTicks()) {
         var1.setInt(bjd, this.biL.jl());
      } else {
         var1.B(bjd);
      }

      if (this.biL.ja() != gw.PATHFINDER_FALL_DISTANCE.asTicks()) {
         var1.setInt(bje, this.biL.ja());
      } else {
         var1.B(bje);
      }

      if (this.biL.je() != pO()) {
         var1.setString(biZ, this.biL.je().name());
      } else {
         var1.B(biZ);
      }

      var1.setDouble(bjf, this.biL.jh());
      var1.setBoolean(bjg, this.biL.iP());
      var1.setBoolean(bjh, this.biL.jk() == TeleportStuckAction.apo);
   }

   @Override
   public void q(boolean var1) {
      if (var1 && this.isNavigating()) {
         lc.cancelMoveDestination(this.biR.jw());
      }

      this.apl = var1;
   }

   @Override
   public void a(Entity var1, boolean var2) {
      if (!this.biR.nv()) {
         throw new IllegalStateException(bji);
      } else if (var1 == null) {
         this.cancelNavigation();
      } else {
         this.a(var3 -> {
            var3.h(100000.0F);
            return new hu(this.biR, var1, var2, var3);
         });
      }
   }

   @Override
   public void d(Location var1) {
      if (!this.biR.nv()) {
         throw new IllegalStateException(bji);
      } else if (var1 == null) {
         this.cancelNavigation();
      } else {
         this.a(var2 -> new hC(this.biR, var1.clone(), var2));
      }
   }

   @Override
   public void b(Entity var1, boolean var2) {
      if (!this.biR.nv()) {
         throw new IllegalStateException(bji);
      } else if (var1 == null) {
         this.cancelNavigation();
      } else {
         this.a(var3 -> new hu(this.biR, var1, var2, var3));
      }
   }

   @Override
   public void a(Function<NavigatorParameters, PathStrategy> var1) {
      if (!this.biR.nv()) {
         throw new IllegalStateException(bji);
      } else {
         if (this.biM != null) {
            this.d(CancelReason.REPLACE);
         }

         this.biQ = this.biL.iT();
         if (this.biQ.je().isNexus()) {
            if (this.biQ.ja() != -1) {
               this.biQ.a(new FallingExaminer(this.biQ.ja()));
            }

            if (this.biR.mU().a(NPC$Metadata.PATHFINDER_OPEN_DOORS, gw.NEXUS_PATHFINDER_OPENS_DOORS.asBoolean())) {
               this.biQ.a(new DoorExaminer());
            }

            if (gw.NEXUS_PATHFINDER_CHECK_BOUNDING_BOXES.asBoolean()) {
               this.biQ.a(new hq(this.biR.jw()));
            }
         }

         this.pR();
         this.biM = (PathStrategy)var1.apply(this.biQ);
         this.ape = 0;
         if (this.biR.nv()) {
            lc.updateNavigationWorld(this.biR.jw(), this.biR.jw().getWorld());
            this.biR.l(ChunkTicketTrait.class);
            this.m(this.biM.getTargetAsLocation());
         }

         Bukkit.getPluginManager().callEvent(new NavigationBeginEvent(this));
      }
   }

   @Override
   public void a(Iterable<Vector> var1) {
      if (!this.biR.nv()) {
         throw new IllegalStateException(bji);
      } else if (var1 != null && Iterables.size(var1) != 0) {
         this.a(
            var2 -> {
               if (this.biR.ns()) {
                  return new hr(this.biR, var1, var2);
               } else {
                  return (PathStrategy)(!var2.je().isNexus() && this.biR.jw() instanceof LivingEntity
                     ? new hs(this.biR, var1, var2)
                     : new hl(this.biR, var1, var2));
               }
            }
         );
      } else {
         this.cancelNavigation();
      }
   }

   @Override
   public void setTarget(Location var1) {
      if (!this.biR.nv()) {
         throw new IllegalStateException(bji);
      } else if (var1 == null) {
         this.cancelNavigation();
      } else {
         Location var2 = var1.clone();
         this.a(
            var2x -> {
               if (var2x.jb() != null) {
                  return var2x.jb().a(this.biR, var2x, var2);
               } else if (this.biR.ns()) {
                  return new hr(this.biR, var2, var2x);
               } else {
                  return (PathStrategy)(!var2x.je().isNexus() && this.biR.jw() instanceof LivingEntity
                     ? new hs(this.biR, var2, var2x)
                     : new hl(this.biR, var2, var2x));
               }
            }
         );
      }
   }

   private void pP() {
      if (this.biM != null) {
         this.biM.stop();
      }

      this.biM = null;
      this.biQ = this.biL;
      this.ape = 0;
      if (this.biR.nv()) {
         Vector var1 = this.biR.jw().getVelocity();
         var1.setX(0).setY(0).setZ(0);
         this.biR.jw().setVelocity(var1);
         lc.cancelMoveDestination(this.biR.jw());
      }

      if (SUPPORT_CHUNK_TICKETS && NexusCoreAPI.ir() && NexusCoreAPI.im().isEnabled()) {
         this.m(null);
      }
   }

   private void d(CancelReason var1) {
      if (this.isNavigating()) {
         if (var1 == CancelReason.STUCK && Messaging.ow()) {
            Messaging.d(this.biR, bjj, this.biM);
         }

         if (this.biS != null) {
            this.biS.px();
            this.biS = null;
         }

         Iterator var2 = this.biQ.iR().iterator();
         ArrayList var3 = new ArrayList();

         while (var2.hasNext()) {
            var3.add((NavigatorCallback)var2.next());
            var2.remove();
         }

         for (NavigatorCallback var5 : var3) {
            var5.onCompletion(var1);
         }

         if (var1 == null) {
            this.pP();
         } else {
            if (var1 == CancelReason.STUCK) {
               StuckAction var7 = this.biQ.jk();
               NavigationStuckEvent var10 = new NavigationStuckEvent(this, var7);
               Bukkit.getPluginManager().callEvent(var10);
               var7 = var10.jo();
               boolean var6 = var7 != null ? var7.a(this.biR, this) : false;
               if (var6) {
                  this.ape = 0;
                  this.biM.clearCancelReason();
                  return;
               }
            }

            Object var9 = var1 == CancelReason.REPLACE ? new NavigationReplaceEvent(this) : new NavigationCancelEvent(this, var1);
            PathStrategy var11 = this.biM;
            Bukkit.getPluginManager().callEvent((Event)var9);
            if (var11 == this.biM) {
               this.pP();
            }
         }
      }
   }

   private void pQ() {
      if (this.isNavigating()) {
      }
   }

   private void pR() {
      lc.updatePathfindingRange(this.biR, this.biQ.jf());
   }

   private boolean pS() {
      if (this.biQ.ji() < 0) {
         return false;
      } else {
         Location var1 = this.biR.jw().getLocation();
         if (!SpigotUtil.a(var1.getY(), var1.getWorld())) {
            this.d(CancelReason.STUCK);
            return true;
         } else {
            if (this.biN == var1.getBlockX() && this.biO == var1.getBlockY() && this.biP == var1.getBlockZ()) {
               if (++this.ape >= this.biQ.ji()) {
                  this.d(CancelReason.STUCK);
                  return true;
               }
            } else {
               this.ape = 0;
            }

            this.biN = var1.getBlockX();
            this.biO = var1.getBlockY();
            this.biP = var1.getBlockZ();
            return false;
         }
      }
   }

   private void m(Location var1) {
      if (SUPPORT_CHUNK_TICKETS && NexusCoreAPI.ir() && NexusCoreAPI.im().isEnabled()) {
         kS var2 = null;
         if (var1 == null || !(var2 = new kS(var1)).equals(this.biK)) {
            if (this.biK != null) {
               kS var3 = this.biK;
               World var4 = var3.getWorld();
               NexusCoreAPI.in().a(var4, var3.bzh, var3.bzi, () -> var3.sC().removePluginChunkTicket(NexusCoreAPI.im()));
            }

            if (var1 == null) {
               this.biK = null;
            } else {
               this.biK = var2;
               kS var5 = this.biK;
               World var6 = var5.getWorld();
               NexusCoreAPI.in().a(var6, var5.bzh, var5.bzi, () -> var5.sC().addPluginChunkTicket(NexusCoreAPI.im()));
            }
         }
      }
   }

   static {
      try {
         Chunk.class.getMethod(bjk, Plugin.class);
      } catch (SecurityException | NoSuchMethodException var1) {
         SUPPORT_CHUNK_TICKETS = false;
      }
   }
}
