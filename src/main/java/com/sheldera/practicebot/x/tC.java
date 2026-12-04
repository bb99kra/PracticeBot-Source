package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class tC implements Listener {
   private static final double dkV = 0.3F;
   private static final double dkW = 1.8;
   private static final double dkX = 0.9;
   private static final double dkY = 0.72;
   private static final double dkZ = 1.080000011920929;
   private static final long dla = 1500L;
   private static final int dlb = 200;
   private final PracticeBotPlugin dlc;
   private final Map<UUID, tF> dld = new ConcurrentHashMap<>();
   private final Map<UUID, tG> dle = new ConcurrentHashMap<>();

   public tC(PracticeBotPlugin var1) {
      this.dlc = var1;
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onPearlLaunch(ProjectileLaunchEvent var1) {
      if (var1.getEntity() instanceof EnderPearl var2 && var2.getShooter() instanceof Player var3 && !this.aq(var3)) {
         tG var6 = new tG(var2.getLocation().clone());
         this.dle.put(var2.getUniqueId(), var6);
         var6.aOf = this.dlc.BD().b(var2, () -> this.a(var2, var6), () -> this.dle.remove(var2.getUniqueId(), var6), 1L, 1L);
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = false
   )
   public void onPlayerPearlHitBot(ProjectileHitEvent var1) {
      if (var1.getEntity() instanceof EnderPearl && this.aq(var1.getHitEntity())) {
         var1.setCancelled(false);
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onPearlHit(ProjectileHitEvent var1) {
      if (var1.getEntity() instanceof EnderPearl var2) {
         this.be(var2.getUniqueId());
         if (var2.getShooter() instanceof Player var4 && this.aq(var4)) {
            this.dld.put(var4.getUniqueId(), new tF(var2.getLocation(), var1.getHitBlock(), var1.getHitBlockFace(), System.currentTimeMillis()));
         }
      }
   }

   private void a(EnderPearl var1, tG var2) {
      UUID var3 = var1.getUniqueId();
      if (this.dle.get(var3) == var2 && var1.isValid() && !var1.isDead() && var2.dlo++ < 200) {
         Location var4 = var1.getLocation();
         Location var5 = var2.dln;
         if (var5.getWorld() != null && var4.getWorld() != null && var5.getWorld().equals(var4.getWorld())) {
            if (var1.hasLeftShooter()) {
               tE var6 = this.a(var1, var5, var4);
               if (var6 != null && this.dle.remove(var3, var2)) {
                  if (var2.aOf != null) {
                     var2.aOf.cancel();
                  }

                  try {
                     var1.hitEntity(var6.Nq(), var6.Nr());
                  } catch (IllegalStateException | IllegalArgumentException var8) {
                  }

                  return;
               }
            }

            var2.dln = var4.clone();
         } else {
            var2.dln = var4.clone();
         }
      } else {
         this.be(var3);
      }
   }

   private void be(UUID var1) {
      tG var2 = this.dle.remove(var1);
      if (var2 != null && var2.aOf != null) {
         var2.aOf.cancel();
      }
   }

   private tE a(EnderPearl var1, Location var2, Location var3) {
      if (!Bukkit.isOwnedByCurrentRegion(var3, 1)) {
         return null;
      } else {
         Vector var4 = var2.toVector();
         Vector var5 = var3.toVector().subtract(var4);
         double var6 = var5.length();
         Vector var8 = var6 > 1.0E-8 ? var5.clone().multiply(1.0 / var6) : new Vector();
         double var9 = var6;
         if (var6 > 1.0E-8) {
            RayTraceResult var11 = var3.getWorld().rayTraceBlocks(var2, var8, var6, FluidCollisionMode.NEVER, true);
            if (var11 != null && var11.getHitPosition() != null) {
               var9 = Math.sqrt(var4.distanceSquared(var11.getHitPosition()));
            }
         }

         BoundingBox var29 = var1.getBoundingBox();
         double var12 = Math.max(0.125, var29.getWidthX() * 0.5);
         double var14 = Math.max(0.125, var29.getHeight() * 0.5);
         double var16 = Math.max(0.125, var29.getWidthZ() * 0.5);
         BoundingBox var18 = BoundingBox.of(var4, var3.toVector()).expand(var12 + 0.35, var14 + 0.35, var16 + 0.35);
         tE var19 = null;
         double var20 = Double.MAX_VALUE;

         for (Entity var23 : var3.getWorld().getNearbyEntities(var18)) {
            if (var23 instanceof Player var24 && Bukkit.isOwnedByCurrentRegion(var24) && this.aq(var24)) {
               BoundingBox var25 = var24.getBoundingBox().clone().expand(var12, var14, var16);
               Vector var26;
               if (var25.contains(var4)) {
                  var26 = var4;
               } else if (var9 > 1.0E-8) {
                  RayTraceResult var27 = var25.rayTrace(var4, var8, var9);
                  if (var27 == null || var27.getHitPosition() == null) {
                     continue;
                  }

                  var26 = var27.getHitPosition();
               } else {
                  if (!var25.contains(var3.toVector())) {
                     continue;
                  }

                  var26 = var3.toVector();
               }

               double var30 = var4.distanceSquared(var26);
               if (var30 < var20) {
                  var20 = var30;
                  var19 = new tE(var24, var26.clone());
               }
            }
         }

         return var19;
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = false
   )
   public void onPracticeBotEnderPearlTeleport(PlayerTeleportEvent var1) {
      if (this.dlc.Bf() && this.dlc.Br() && var1.getCause() == TeleportCause.ENDER_PEARL) {
         Player var2 = var1.getPlayer();
         if (this.aq(var2)) {
            Location var3 = var1.getFrom();
            Location var4 = var1.getTo();
            if (var3 != null && var4 != null && var3.getWorld() != null && var4.getWorld() != null && var3.getWorld().equals(var4.getWorld())) {
               tF var5 = this.bf(var2.getUniqueId());
               if (this.aQ(var2)) {
                  var1.setCancelled(true);
               } else {
                  var1.setCancelled(false);
                  if (this.dlc.Bs().xL()) {
                     Location var6 = this.a(var3, var4, var5);
                     if (var6 != null) {
                        var6.setYaw(var4.getYaw());
                        var6.setPitch(var4.getPitch());
                        if (var6.distanceSquared(var4) > 1.0E-6) {
                           var1.setTo(var6);
                        }
                     }
                  }

                  this.c(var2, var3, var1.getTo());
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onPracticeBotPearlArrival(PlayerTeleportEvent var1) {
      if (var1.getCause() == TeleportCause.ENDER_PEARL && this.aq(var1.getPlayer()) && this.dlc.Bv() != null) {
         this.dlc.Bv().al(var1.getPlayer().getUniqueId());
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onCombatTargetTeleport(PlayerTeleportEvent var1) {
      if (this.dlc.Bf() && this.dlc.Br()) {
         Location var2 = var1.getFrom();
         Location var3 = var1.getTo();
         if (var3 != null && var3.getWorld() != null) {
            if (var2.getWorld() == null || !var2.getWorld().equals(var3.getWorld()) || !(var2.distanceSquared(var3) <= 0.0625)) {
               UUID var4 = var1.getPlayer().getUniqueId();
               Location var5 = var3.clone();
               this.dlc.BD().c(var1.getPlayer(), () -> this.dlc.BE().a(var4, var5, System.currentTimeMillis()));
            }
         }
      }
   }

   private tF bf(UUID var1) {
      tF var2 = this.dld.remove(var1);
      return var2 != null && System.currentTimeMillis() - var2.dlm <= 1500L ? var2 : null;
   }

   private Location a(Location var1, Location var2, tF var3) {
      tD var4 = this.b(var1, var2, var3);
      if (var4 != null) {
         Location var7 = this.a(var1, var2, var4);
         if (var7 != null && this.ap(var7)) {
            return var7;
         } else {
            Location var8 = this.d(var1, var2, var4.No());
            return var8 != null ? var8 : var2.clone();
         }
      } else if (this.ap(var2)) {
         return var2.clone();
      } else {
         Location var5 = this.t(var1, var2);
         if (var5 != null) {
            return var5;
         } else {
            Location var6 = this.d(var1, var2, Double.POSITIVE_INFINITY);
            return var6 != null ? var6 : var2.clone();
         }
      }
   }

   private Location d(Location var1, Location var2, double var3) {
      World var5 = var2.getWorld();
      if (var5 != null && var1.getWorld() != null && var5.equals(var1.getWorld())) {
         Vector var6 = var2.toVector().subtract(var1.toVector());

         for (int var7 = 47; var7 >= 5; var7--) {
            double var8 = var7 / 48.0;
            Location var10 = var1.clone().add(var6.clone().multiply(var8));
            if (!(var10.getY() > var3) && this.ap(var10)) {
               var10.setYaw(var2.getYaw());
               var10.setPitch(var2.getPitch());
               return var10;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private void c(Player var1, Location var2, Location var3) {
      if (var1 != null
         && var2 != null
         && var3 != null
         && var2.getWorld() != null
         && var3.getWorld() != null
         && var2.getWorld().equals(var3.getWorld())
         && !(var2.distanceSquared(var3) <= 0.0625)) {
         Location var4 = var2.clone();
         Location var5 = var3.clone();
         this.dlc.BD().b(var1, () -> {
            if (var1.isValid() && !var1.isDead() && this.aq(var1)) {
               Location var4x = var1.getLocation();
               if (var4x.getWorld() != null && var4x.getWorld().equals(var5.getWorld())) {
                  if (!(var4x.distanceSquared(var5) <= 1.0)) {
                     Vector var5x = var5.toVector().subtract(var4.toVector());
                     double var6 = var5x.lengthSquared();
                     if (!(var6 <= 0.0625)) {
                        double var8 = var4x.toVector().subtract(var4.toVector()).dot(var5x) / var6;
                        if (var8 < 0.2) {
                           var1.teleportAsync(var5);
                        }
                     }
                  }
               }
            }
         }, 1L);
      }
   }

   private Location t(Location var1, Location var2) {
      World var3 = var2.getWorld();
      if (var3 != null && var1.getWorld() != null && var3.equals(var1.getWorld())) {
         Vector var4 = var1.toVector().subtract(var2.toVector());
         var4.setY(0.0);
         if (var4.lengthSquared() < 1.0E-6) {
            var4 = new Vector(1.0, 0.0, 0.0);
         } else {
            var4.normalize();
         }

         Vector var5 = new Vector(-var4.getZ(), 0.0, var4.getX());
         double[] var6 = new double[]{0.35, 0.7, 1.0, 1.35};
         double[] var7 = new double[]{0.0, 0.25, -0.25, 0.5, -0.5, 1.0, -1.0};
         double[][] var8 = new double[][]{{1.0, 0.0}, {0.7, 0.7}, {0.7, -0.7}, {0.0, 1.0}, {0.0, -1.0}, {-0.7, 0.7}, {-0.7, -0.7}, {-1.0, 0.0}};

         for (double var12 : var6) {
            for (double[] var17 : var8) {
               double var18 = var2.getX() + (var4.getX() * var17[0] + var5.getX() * var17[1]) * var12;
               double var20 = var2.getZ() + (var4.getZ() * var17[0] + var5.getZ() * var17[1]) * var12;

               for (double var25 : var7) {
                  Location var27 = new Location(var3, var18, var2.getY() + var25, var20, var2.getYaw(), var2.getPitch());
                  if (this.ap(var27)) {
                     return var27;
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private tD b(Location var1, Location var2, tF var3) {
      if (var1 != null && var2 != null && !(var2.getY() <= var1.getY() + 0.25)) {
         tD var4 = this.u(var1, var2);
         if (var4 != null) {
            return var4;
         } else {
            tD var5 = this.v(var1, var2);
            if (var5 != null) {
               return var5;
            } else if (var3 != null && var3.dlk != null && this.c(var1, var2, var3.dlk)) {
               return new tD(var3.dlk, var3.dlj);
            } else {
               RayTraceResult var6 = this.w(var1, var2);
               return var6 != null && var6.getHitBlock() != null && this.c(var1, var2, var6.getHitBlock())
                  ? new tD(var6.getHitBlock(), this.b(var2.getWorld(), var6.getHitPosition()))
                  : null;
            }
         }
      } else {
         return null;
      }
   }

   private tD u(Location var1, Location var2) {
      World var3 = var2.getWorld();
      if (var3 != null && var1.getWorld() != null && var3.equals(var1.getWorld())) {
         double var4 = var1.getY() + 1.8;
         double var6 = var4 - 0.2;
         double var8 = var2.getY() + 0.35;
         if (var8 <= var6) {
            return null;
         } else {
            BoundingBox var10 = new BoundingBox(
               var2.getX() - 1.080000011920929, 0.0, var2.getZ() - 1.080000011920929, var2.getX() + 1.080000011920929, 1.0, var2.getZ() + 1.080000011920929
            );
            int var11 = this.floor(var10.getMinX());
            int var12 = this.floor(var10.getMaxX());
            int var13 = Math.max(var3.getMinHeight(), this.floor(var6) - 1);
            int var14 = Math.min(var3.getMaxHeight() - 1, this.floor(var8) + 1);
            int var15 = this.floor(var10.getMinZ());
            int var16 = this.floor(var10.getMaxZ());
            tD var17 = null;
            double var18 = Double.MAX_VALUE;

            for (int var20 = var13; var20 <= var14; var20++) {
               for (int var21 = var11; var21 <= var12; var21++) {
                  for (int var22 = var15; var22 <= var16; var22++) {
                     Block var23 = var3.getBlockAt(var21, var20, var22);
                     BoundingBox var24 = this.am(var23);
                     if (var24 != null && this.a(var24, var10) && !(var24.getMaxY() < var6) && !(var24.getMinY() > var8) && var24.getMaxY() < var18) {
                        var18 = var24.getMaxY();
                        Location var25 = new Location(
                           var3, var2.getX(), Math.min(var24.getMaxY(), Math.max(var24.getMinY(), var2.getY())), var2.getZ(), var2.getYaw(), var2.getPitch()
                        );
                        var17 = new tD(var23, var25);
                     }
                  }
               }
            }

            return var17;
         }
      } else {
         return null;
      }
   }

   private tD v(Location var1, Location var2) {
      World var3 = var2.getWorld();
      if (var3 != null && var1.getWorld() != null && var3.equals(var1.getWorld())) {
         double var4 = Math.min(var1.getY() + 1.8, var2.getY());
         double var6 = Math.max(var1.getY() + 1.8, var2.getY() + 1.8);
         BoundingBox var8 = new BoundingBox(var2.getX() - 0.3F, var4, var2.getZ() - 0.3F, var2.getX() + 0.3F, var6, var2.getZ() + 0.3F);
         int var9 = this.floor(var8.getMinX());
         int var10 = this.floor(var8.getMaxX());
         int var11 = Math.max(var3.getMinHeight(), this.floor(var8.getMinY()) - 1);
         int var12 = Math.min(var3.getMaxHeight() - 1, this.floor(var8.getMaxY()) + 1);
         int var13 = this.floor(var8.getMinZ());
         int var14 = this.floor(var8.getMaxZ());
         tD var15 = null;
         double var16 = Double.MAX_VALUE;

         for (int var18 = var11; var18 <= var12; var18++) {
            for (int var19 = var9; var19 <= var10; var19++) {
               for (int var20 = var13; var20 <= var14; var20++) {
                  Block var21 = var3.getBlockAt(var19, var18, var20);
                  BoundingBox var22 = this.am(var21);
                  if (var22 != null && var22.overlaps(var8) && this.c(var1, var2, var21) && var22.getMaxY() < var16) {
                     var16 = var22.getMaxY();
                     Location var23 = new Location(
                        var3, var2.getX(), Math.min(var22.getMaxY(), Math.max(var22.getMinY(), var2.getY())), var2.getZ(), var2.getYaw(), var2.getPitch()
                     );
                     var15 = new tD(var21, var23);
                  }
               }
            }
         }

         return var15;
      } else {
         return null;
      }
   }

   private boolean c(Location var1, Location var2, Block var3) {
      BoundingBox var4 = this.am(var3);
      if (var4 != null && !(var4.getVolume() <= 0.0)) {
         double var5 = var1.getY() + 1.8;
         double var7 = var2.getY();
         double var9 = var2.getY() + 1.8;
         boolean var11 = var5 <= var4.getMaxY() + 0.15 || var1.getY() < var4.getMinY();
         boolean var12 = var7 >= var4.getMaxY() - 0.08 || var9 > var4.getMaxY() + 0.15;
         boolean var13 = var4.getMaxY() >= var5 - 0.2;
         return var11 && var12 && var13;
      } else {
         return false;
      }
   }

   private Location a(Location var1, Location var2, tD var3) {
      World var4 = var2.getWorld();
      BoundingBox var5 = this.am(var3.dlf);
      if (var4 != null && var5 != null) {
         double var6 = var3.dlg != null ? var3.dlg.getX() : var2.getX();
         double var8 = var3.dlg != null ? var3.dlg.getZ() : var2.getZ();
         double var10 = var5.getMinY() - 1.8 - 0.04;
         Vector var12 = new Vector(var1.getX() - var6, 0.0, var1.getZ() - var8);
         if (var12.lengthSquared() > 1.0E-6) {
            var12.normalize();
         }

         Vector var13 = new Vector(-var12.getZ(), 0.0, var12.getX());
         double[] var14 = new double[]{0.0, 0.35, 0.7, 1.0};
         double[] var15 = new double[]{0.0, 0.35, -0.35};
         double[] var16 = new double[]{0.0, -0.25, -0.5, -0.85, -1.25};

         for (double var20 : var14) {
            for (double var25 : var15) {
               double var27 = var6 + var12.getX() * var20 + var13.getX() * var25;
               double var29 = var8 + var12.getZ() * var20 + var13.getZ() * var25;

               for (double var34 : var16) {
                  Location var36 = new Location(var4, var27, var10 + var34, var29, var2.getYaw(), var2.getPitch());
                  if (this.ap(var36)) {
                     return var36;
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private RayTraceResult w(Location var1, Location var2) {
      World var3 = var1.getWorld();
      if (var3 != null && var2.getWorld() != null && var3.equals(var2.getWorld())) {
         Vector var4 = this.aq(var1);
         Vector var5 = this.aq(var2);
         Vector var6 = var5.clone().subtract(var4);
         double var7 = var6.length();
         return var7 <= 1.0E-6 ? null : var3.rayTraceBlocks(this.b(var3, var4), var6.clone().normalize(), var7, FluidCollisionMode.NEVER, true);
      } else {
         return null;
      }
   }

   private boolean ap(Location var1) {
      World var2 = var1.getWorld();
      if (var2 == null) {
         return false;
      } else {
         double var3 = var1.getY();
         double var5 = var3 + 1.8;
         if (!(var3 < var2.getMinHeight()) && !(var5 >= var2.getMaxHeight())) {
            BoundingBox var7 = new BoundingBox(var1.getX() - 0.3F, var3, var1.getZ() - 0.3F, var1.getX() + 0.3F, var5, var1.getZ() + 0.3F);
            int var8 = this.floor(var7.getMinX());
            int var9 = this.floor(var7.getMaxX());
            int var10 = this.floor(var7.getMinY());
            int var11 = this.floor(var7.getMaxY());
            int var12 = this.floor(var7.getMinZ());
            int var13 = this.floor(var7.getMaxZ());

            for (int var14 = var8; var14 <= var9; var14++) {
               for (int var15 = var10; var15 <= var11; var15++) {
                  for (int var16 = var12; var16 <= var13; var16++) {
                     Block var17 = var2.getBlockAt(var14, var15, var16);
                     if (this.b(var17, var7)) {
                        return false;
                     }
                  }
               }
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private boolean a(BoundingBox var1, BoundingBox var2) {
      return var1.getMaxX() > var2.getMinX() && var1.getMinX() < var2.getMaxX() && var1.getMaxZ() > var2.getMinZ() && var1.getMinZ() < var2.getMaxZ();
   }

   private boolean b(Block var1, BoundingBox var2) {
      if (var1 != null && !var1.isPassable()) {
         try {
            BoundingBox var3 = this.am(var1);
            return var3 != null && var3.getVolume() > 0.0 && var3.overlaps(var2);
         } catch (Throwable var4) {
            return var1.getType().isSolid();
         }
      } else {
         return false;
      }
   }

   private BoundingBox am(Block var1) {
      if (var1 != null && !var1.isPassable()) {
         try {
            BoundingBox var2 = var1.getBoundingBox();
            if (var2 != null && var2.getVolume() > 0.0) {
               return var2;
            }
         } catch (Throwable var3) {
         }

         return !var1.getType().isSolid()
            ? null
            : new BoundingBox(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1.0, var1.getY() + 1.0, var1.getZ() + 1.0);
      } else {
         return null;
      }
   }

   private boolean aq(Entity var1) {
      if (var1 instanceof Player var2 && this.dlc.Br() && uk.Oa().f(var2)) {
         ud var3 = uk.Oa().at(var2);
         return var3 != null && this.dlc.BE() != null && this.dlc.BE().g(var3) && var3.o(nM.class);
      } else {
         return false;
      }
   }

   private boolean aQ(Player var1) {
      if (var1 != null && this.dlc.Bx() != null && this.dlc.Br() && uk.Oa().f(var1)) {
         ud var2 = uk.Oa().at(var1);
         nM var3 = var2 == null ? null : var2.ah(nM.class);
         return this.dlc.Bx().ae(var3);
      } else {
         return false;
      }
   }

   private Vector aq(Location var1) {
      return var1.toVector().add(new Vector(0.0, 0.9, 0.0));
   }

   private Location b(World var1, Vector var2) {
      return new Location(var1, var2.getX(), var2.getY(), var2.getZ());
   }

   private int floor(double var1) {
      return (int)Math.floor(var1);
   }
}
