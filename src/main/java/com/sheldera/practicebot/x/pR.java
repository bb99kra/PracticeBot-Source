package com.sheldera.practicebot.x;

import com.destroystokyo.paper.event.entity.EntityRemoveFromWorldEvent;
import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Tag;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.Event.Result;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockFadeEvent;
import org.bukkit.event.block.BlockIgniteEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BlockIgniteEvent.IgniteCause;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

final class pR implements Listener {
   private static final double cFz = 4.5;
   private static final double cFA = 20.25;
   private static final double cFB = 0.08;
   private static final BlockFace[] cFC = new BlockFace[]{BlockFace.DOWN, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.WEST, BlockFace.EAST, BlockFace.UP};
   private static final double[][] cFD = new double[][]{
      {0.0, 0.0}, {-0.28, 0.0}, {0.28, 0.0}, {0.0, -0.28}, {0.0, 0.28}, {-0.24, -0.24}, {-0.24, 0.24}, {0.24, -0.24}, {0.24, 0.24}
   };
   private static final double[][] cFE = new double[][]{
      {0.5, 0.1, 0.5}, {0.25, 0.1, 0.5}, {0.75, 0.1, 0.5}, {0.5, 0.1, 0.25}, {0.5, 0.1, 0.75}, {0.5, 0.25, 0.5}
   };
   private final PracticeBotPlugin cFF;
   private final Map<pU, pX> cFG = new ConcurrentHashMap<>();
   private final Map<UUID, pY> cFH = new ConcurrentHashMap<>();
   private final Map<pV, AtomicLong> cFI = new ConcurrentHashMap<>();
   private final AtomicLong cFJ = new AtomicLong();
   private final ThreadLocal<Integer> cFK = ThreadLocal.withInitial(() -> 0);

   pR(PracticeBotPlugin var1) {
      this.cFF = Objects.requireNonNull(var1, "plugin");
      this.Gc();
      Bukkit.getPluginManager().registerEvents(this, var1);
   }

   pT a(int var1, Player var2, Block var3, Material var4) {
      this.Gc();
      return var4 != null && var4.isBlock() && !var4.isAir() ? this.a(pS.SUPPORT_BLOCK, var1, var2, var3, var4, var4) : null;
   }

   pT b(int var1, Player var2, Block var3, Material var4) {
      return this.a(var1, var2, var3, var4);
   }

   pT a(int var1, Player var2, Block var3) {
      this.Gc();
      return this.a(pS.RAIL, var1, var2, var3, Material.RAIL, Material.RAIL);
   }

   pT b(int var1, Player var2, Block var3) {
      this.Gc();
      return this.a(pS.FIRE, var1, var2, var3, Material.FIRE, Material.FLINT_AND_STEEL);
   }

   pT c(int var1, Player var2, Block var3) {
      this.Gc();
      if (this.d(var1, var2, var3) && Tag.RAILS.isTagged(var3.getType()) && this.h(var2, Material.TNT_MINECART)) {
         pW var4 = this.f(var2, var3);
         return var4 == null
            ? null
            : new pT(
               pS.TNT_MINECART,
               var1,
               var2.getUniqueId(),
               var3,
               var4.Gm(),
               var4.Gn(),
               var4.Gs(),
               Material.TNT_MINECART,
               var3.getBlockData().clone(),
               null,
               var4.Gm().getBlockData().clone()
            );
      } else {
         return null;
      }
   }

   boolean a(Player var1, pT var2) {
      this.Gc();
      if (var1 != null
         && var2 != null
         && var2.Gl() != null
         && var1.isValid()
         && !var1.isDead()
         && var1.getUniqueId().equals(var2.Gk())
         && var1.getWorld().equals(var2.Gl().getWorld())
         && this.h(var1, var2.Go())) {
         RayTraceResult var3 = this.bu(var1);
         return var3 != null && var2.Gm().equals(var3.getHitBlock()) && var2.Gn() == var3.getHitBlockFace();
      } else {
         return false;
      }
   }

   boolean a(int var1, Player var2, pT var3, boolean var4, long var5) {
      this.Gc();
      return var3 != null && var3.Gi() == pS.SUPPORT_BLOCK ? this.a(var1, var2, var3, var4, var5, var3.Gg().getMaterial()) : false;
   }

   boolean b(int var1, Player var2, pT var3, boolean var4, long var5) {
      this.Gc();
      return var3 != null && var3.Gi() == pS.RAIL ? this.a(var1, var2, var3, var4, var5, Material.RAIL) : false;
   }

   boolean c(int var1, Player var2, pT var3, boolean var4, long var5) {
      this.Gc();
      pT var7 = this.a(var1, var2, var3);
      if (var7 != null && var7.Gi() == pS.FIRE && this.a(var3, var7) && this.a(var2, var7)) {
         ItemStack var8 = var2.getInventory().getItemInMainHand().clone();
         PlayerInteractEvent var9 = new PlayerInteractEvent(var2, Action.RIGHT_CLICK_BLOCK, var8, var7.Gm(), var7.Gn(), EquipmentSlot.HAND);
         this.b(var9);
         if (!var9.isCancelled()
            && var9.useInteractedBlock() != Result.DENY
            && var9.useItemInHand() != Result.DENY
            && a(var7.Gl().getBlockData(), var7.Gf())
            && this.h(var2, Material.FLINT_AND_STEEL)) {
            BlockIgniteEvent var10 = new BlockIgniteEvent(var7.Gl(), IgniteCause.FLINT_AND_STEEL, var2);
            this.b(var10);
            if (!var10.isCancelled() && a(var7.Gl().getBlockData(), var7.Gf()) && this.h(var2, Material.FLINT_AND_STEEL)) {
               BlockData var11 = var7.Gl().getBlockData().clone();
               var7.Gl().setBlockData(var7.Gg().clone(), true);
               if (var7.Gl().getType() != Material.FIRE) {
                  if (a(var7.Gl().getBlockData(), var7.Gg())) {
                     var7.Gl().setBlockData(var11, false);
                  }

                  return false;
               } else {
                  if (pQ.b(true, var4)) {
                     this.i(var2, Material.FLINT_AND_STEEL);
                  }

                  var2.swingMainHand();
                  this.a(var1, var7.Gl(), var11, var7.Gl().getBlockData().clone(), var5);
                  return true;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   ExplosiveMinecart d(int var1, Player var2, pT var3, boolean var4, long var5) {
      this.Gc();
      pT var7 = this.a(var1, var2, var3);
      if (var7 != null && var7.Gi() == pS.TNT_MINECART && this.a(var3, var7) && this.a(var2, var7)) {
         ItemStack var8 = var2.getInventory().getItemInMainHand().clone();
         PlayerInteractEvent var9 = new PlayerInteractEvent(var2, Action.RIGHT_CLICK_BLOCK, var8, var7.Gm(), var7.Gn(), EquipmentSlot.HAND);
         this.b(var9);
         if (!var9.isCancelled()
            && var9.useInteractedBlock() != Result.DENY
            && var9.useItemInHand() != Result.DENY
            && Tag.RAILS.isTagged(var7.Gl().getType())
            && a(var7.Gl().getBlockData(), var7.Gf())
            && this.h(var2, Material.TNT_MINECART)) {
            Location var10 = var7.Gl().getLocation().add(0.5, 0.1, 0.5);

            ExplosiveMinecart var11;
            try {
               var11 = var7.Gl().getWorld().spawn(var10, ExplosiveMinecart.class);
            } catch (IllegalStateException | IllegalArgumentException var13) {
               return null;
            }

            if (var11 != null && var11.isValid() && !var11.isDead()) {
               EntityPlaceEvent var12 = new EntityPlaceEvent(var11, var2, var7.Gm(), var7.Gn(), EquipmentSlot.HAND);
               this.b(var12);
               if (!var12.isCancelled()
                  && var11.isValid()
                  && !var11.isDead()
                  && Tag.RAILS.isTagged(var7.Gl().getType())
                  && a(var7.Gl().getBlockData(), var7.Gf())
                  && this.h(var2, Material.TNT_MINECART)) {
                  if (pQ.b(true, var4) && !this.b(var2, Material.TNT_MINECART)) {
                     var11.remove();
                     return null;
                  } else {
                     var2.swingMainHand();
                     this.a(var1, var11, var5);
                     return var11;
                  }
               } else {
                  if (var11.isValid() && !var11.isDead()) {
                     var11.remove();
                  }

                  return null;
               }
            } else {
               if (var11 != null && !var11.isDead()) {
                  var11.remove();
               }

               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   boolean a(int var1, Block var2) {
      this.Gc();
      if (var2 == null) {
         return false;
      } else {
         pX var3 = this.cFG.get(pU.o(var2));
         return var3 != null && var3.cGg == var1;
      }
   }

   boolean b(int var1, UUID var2) {
      this.Gc();
      pY var3 = var2 == null ? null : this.cFH.get(var2);
      return var3 != null && var3.cGm == var1;
   }

   Location d(Player var1, Block var2) {
      this.Gc();
      if (var1 == null
         || var2 == null
         || !var1.isValid()
         || var1.isDead()
         || !var1.getWorld().equals(var2.getWorld())
         || b(var1.getEyeLocation(), var2) > 20.25) {
         return null;
      } else if (var1.getEyeLocation().getBlock().equals(var2)) {
         return n(var2);
      } else {
         pW var3 = this.f(var1, var2);
         return var3 == null ? null : var3.Gs().clone();
      }
   }

   boolean c(int var1, Player var2, Block var3, Material var4) {
      this.Gc();
      ItemStack var5 = var2 == null ? null : var2.getInventory().getItemInMainHand();
      if (this.d(var1, var2, var3) && var4 != null && var3.getType() == var4 && !w(var5) && var5.getType().name().endsWith("_SWORD")) {
         RayTraceResult var6 = this.bu(var2);
         boolean var7 = var2.getEyeLocation().getBlock().equals(var3);
         if (var7 || var6 != null && var3.equals(var6.getHitBlock())) {
            BlockData var8 = var3.getBlockData().clone();
            BlockBreakEvent var9 = new BlockBreakEvent(var3, var2);
            this.b(var9);
            if (!var9.isCancelled() && a(var3.getBlockData(), var8)) {
               ItemStack var10 = var2.getInventory().getItemInMainHand().clone();
               boolean var11;
               if (var9.isDropItems()) {
                  var11 = var3.breakNaturally(var10, true);
               } else {
                  var3.setType(Material.AIR, true);
                  var11 = var3.getType() != var4;
               }

               if (!var11 && var3.getType() == var4) {
                  return false;
               } else {
                  this.m(var3);
                  this.af(var3.getLocation());
                  ItemStack var12 = var2.getInventory().getItemInMainHand();
                  if (!w(var12) && var12.getType().name().endsWith("_SWORD")) {
                     ItemStack var13 = var12.damage(1, var2);
                     var2.getInventory().setItemInMainHand(w(var13) ? null : var13);
                  }

                  return true;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   void a(Block var1, float var2, Entity var3) {
      this.Gc();
      if (var1 != null && var3 != null && var1.getWorld().equals(var3.getWorld())) {
         float var4 = Math.max(0.0F, Math.min(1.0F, var2));
         Location var5 = var1.getLocation();

         for (Player var7 : var1.getWorld().getPlayers()) {
            if (var7.getLocation().distanceSquared(var5) <= 9216.0) {
               var7.sendBlockDamage(var5, var4, var3);
            }
         }
      }
   }

   void ag(UUID var1) {
      this.Gc();
      pY var2 = var1 == null ? null : this.cFH.remove(var1);
      if (var2 != null && var2.cGl != null) {
         var2.cGl.cancel();
      }
   }

   void cw(int var1) {
      this.Gc();
      ArrayList var2 = new ArrayList();

      for (pX var4 : this.cFG.values()) {
         if (var4.cGg == var1) {
            var2.add(var4);
         }
      }

      for (pX var8 : var2) {
         this.a(var8, true);
      }

      ArrayList var7 = new ArrayList();

      for (pY var5 : this.cFH.values()) {
         if (var5.cGm == var1) {
            var7.add(var5);
         }
      }

      for (pY var11 : var7) {
         this.a(var11, true);
      }
   }

   void Dh() {
      this.Gc();

      for (pX var2 : new ArrayList<>(this.cFG.values())) {
         this.a(var2, true);
      }

      for (pY var4 : new ArrayList<>(this.cFH.values())) {
         this.a(var4, true);
      }
   }

   long i(Location var1, Location var2) {
      long var3 = -3750763034362895579L;
      var3 = this.a(var3, var1);
      return this.a(var3, var2);
   }

   private long a(long var1, Location var3) {
      if (var3 != null && var3.getWorld() != null) {
         UUID var4 = var3.getWorld().getUID();
         int var5 = var3.getBlockX() >> 4;
         int var6 = var3.getBlockZ() >> 4;

         for (int var7 = -1; var7 <= 1; var7++) {
            for (int var8 = -1; var8 <= 1; var8++) {
               AtomicLong var9 = this.cFI.get(new pV(var4, var5 + var7, var6 + var8));
               long var10 = var9 == null ? 0L : var9.get();
               var1 = (var1 ^ var10) * 1099511628211L;
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   private void af(Location var1) {
      if (var1 != null && var1.getWorld() != null) {
         pV var2 = new pV(var1.getWorld().getUID(), var1.getBlockX() >> 4, var1.getBlockZ() >> 4);
         this.cFI.computeIfAbsent(var2, var0 -> new AtomicLong()).incrementAndGet();
      }
   }

   private pT a(pS var1, int var2, Player var3, Block var4, Material var5, Material var6) {
      if (this.d(var2, var3, var4)
         && var5 != null
         && var5.isBlock()
         && !var5.isAir()
         && var6 != null
         && this.h(var3, var6)
         && !this.cFG.containsKey(pU.o(var4))
         && var4.isReplaceable()
         && !var4.isLiquid()
         && (!var5.isSolid() || !this.l(var4))) {
         BlockData var7;
         try {
            var7 = var5.createBlockData();
         } catch (IllegalArgumentException var9) {
            return null;
         }

         if (!var4.canPlace(var7)) {
            return null;
         } else {
            pW var8 = this.e(var3, var4);
            return var8 == null
               ? null
               : new pT(
                  var1,
                  var2,
                  var3.getUniqueId(),
                  var4,
                  var8.Gm(),
                  var8.Gn(),
                  var8.Gs(),
                  var6,
                  var4.getBlockData().clone(),
                  var7,
                  var8.Gm().getBlockData().clone()
               );
         }
      } else {
         return null;
      }
   }

   private boolean a(int var1, Player var2, pT var3, boolean var4, long var5, Material var7) {
      pT var8 = this.a(var1, var2, var3);
      if (var8 != null && this.a(var3, var8) && this.a(var2, var8)) {
         Block var9 = var8.Gl();
         BlockData var10 = var9.getBlockData().clone();
         BlockState var11 = var9.getState();
         ItemStack var12 = var2.getInventory().getItemInMainHand().clone();
         var9.setBlockData(var8.Gg().clone(), false);
         BlockPlaceEvent var13 = new BlockPlaceEvent(var9, var11, var8.Gm(), var12, var2, true, EquipmentSlot.HAND);
         this.b(var13);
         if (!var13.isCancelled() && var13.canBuild()) {
            if (!a(var9.getBlockData(), var8.Gg())) {
               return false;
            } else if (!this.h(var2, var8.Go())) {
               var9.setBlockData(var10, false);
               return false;
            } else {
               var9.setBlockData(var8.Gg().clone(), true);
               if (var9.getType() != var7) {
                  if (a(var9.getBlockData(), var8.Gg())) {
                     var9.setBlockData(var10, false);
                  }

                  return false;
               } else if (pQ.b(true, var4) && !this.b(var2, var8.Go())) {
                  if (a(var9.getBlockData(), var8.Gg())) {
                     var9.setBlockData(var10, false);
                  }

                  return false;
               } else {
                  var2.swingMainHand();
                  this.a(var1, var9, var10, var9.getBlockData().clone(), var5);
                  return true;
               }
            }
         } else {
            var9.setBlockData(var10, false);
            return false;
         }
      } else {
         return false;
      }
   }

   private pT a(int var1, Player var2, pT var3) {
      if (var3 != null && var3.Gj() == var1 && var2 != null && var2.getUniqueId().equals(var3.Gk())) {
         return switch (var3.Gi()) {
            case SUPPORT_BLOCK -> this.a(var1, var2, var3.Gl(), var3.Gg().getMaterial());
            case RAIL -> this.a(var1, var2, var3.Gl());
            case FIRE -> this.b(var1, var2, var3.Gl());
            case TNT_MINECART -> this.c(var1, var2, var3.Gl());
         };
      } else {
         return null;
      }
   }

   private boolean a(pT var1, pT var2) {
      return var1 != null
         && var2 != null
         && var1.Gi() == var2.Gi()
         && var1.Gj() == var2.Gj()
         && var1.Gk().equals(var2.Gk())
         && var1.Gl().equals(var2.Gl())
         && var1.Gm().equals(var2.Gm())
         && var1.Gn() == var2.Gn()
         && var1.Go() == var2.Go()
         && a(var1.Gf(), var2.Gf())
         && a(var1.Gh(), var2.Gh());
   }

   private boolean d(int var1, Player var2, Block var3) {
      if (var1 >= 0 && var2 != null && var3 != null && this.cFF.isEnabled() && var2.isValid() && !var2.isDead() && var2.getWorld().equals(var3.getWorld())) {
         World var4 = var3.getWorld();
         return var3.getY() >= var4.getMinHeight() && var3.getY() < var4.getMaxHeight()
            ? var4.getWorldBorder().isInside(n(var3)) && b(var2.getEyeLocation(), var3) <= 20.25
            : false;
      } else {
         return false;
      }
   }

   private boolean l(Block var1) {
      if (!Bukkit.isOwnedByCurrentRegion(var1.getLocation(), 1)) {
         return true;
      } else {
         double var2 = 0.001;
         BoundingBox var4 = new BoundingBox(
            var1.getX() + var2, var1.getY() + var2, var1.getZ() + var2, var1.getX() + 1.0 - var2, var1.getY() + 1.0 - var2, var1.getZ() + 1.0 - var2
         );
         return !var1.getWorld()
            .getNearbyEntities(var4, var0 -> var0 instanceof LivingEntity && Bukkit.isOwnedByCurrentRegion(var0) && var0.isValid() && !var0.isDead())
            .isEmpty();
      }
   }

   private pW e(Player var1, Block var2) {
      Location var3 = var1.getEyeLocation();
      pW var4 = null;
      double var5 = Double.MAX_VALUE;

      for (BlockFace var10 : cFC) {
         Block var11 = var2.getRelative(var10);
         if (!var11.isReplaceable() && !var11.isLiquid()) {
            BlockFace var12 = var10.getOppositeFace();
            Location var13 = n(var2).add(var10.getModX() * 0.51, var10.getModY() * 0.51, var10.getModZ() * 0.51);
            Vector var14;
            Vector var15;
            if (var10.getModX() != 0) {
               var14 = new Vector(0.0, 1.0, 0.0);
               var15 = new Vector(0.0, 0.0, 1.0);
            } else if (var10.getModY() != 0) {
               var14 = new Vector(1.0, 0.0, 0.0);
               var15 = new Vector(0.0, 0.0, 1.0);
            } else {
               var14 = new Vector(1.0, 0.0, 0.0);
               var15 = new Vector(0.0, 1.0, 0.0);
            }

            for (double[] var19 : cFD) {
               Location var20 = var13.clone().add(var14.clone().multiply(var19[0])).add(var15.clone().multiply(var19[1]));
               double var21 = var3.distanceSquared(var20);
               if (!(var21 > 20.25) && !(var21 >= var5) && this.a(var3, var20, var11, var12)) {
                  var4 = new pW(var11, var12, var20.clone());
                  var5 = var21;
                  break;
               }
            }
         }
      }

      return var4;
   }

   private pW f(Player var1, Block var2) {
      Location var3 = var1.getEyeLocation();

      for (double[] var7 : cFE) {
         Location var8 = var2.getLocation().add(var7[0], var7[1], var7[2]);
         Vector var9 = var8.toVector().subtract(var3.toVector());
         double var10 = var9.length();
         if (!(var10 < 1.0E-6) && !(var10 > 4.58)) {
            RayTraceResult var12 = var3.getWorld().rayTraceBlocks(var3, var9.normalize(), var10 + 0.08, FluidCollisionMode.NEVER, false);
            if (var12 != null && var2.equals(var12.getHitBlock()) && var12.getHitBlockFace() != null) {
               Location var13 = var12.getHitPosition() == null ? var8 : var12.getHitPosition().toLocation(var2.getWorld());
               return new pW(var2, var12.getHitBlockFace(), var13);
            }
         }
      }

      return null;
   }

   private RayTraceResult bu(Player var1) {
      Location var2 = var1.getEyeLocation();
      Vector var3 = var2.getDirection();
      return var3.lengthSquared() < 1.0E-6 ? null : var2.getWorld().rayTraceBlocks(var2, var3.normalize(), 4.58, FluidCollisionMode.NEVER, false);
   }

   private boolean a(Location var1, Location var2, Block var3, BlockFace var4) {
      Vector var5 = var2.toVector().subtract(var1.toVector());
      double var6 = var5.length();
      if (!(var6 < 1.0E-6) && !(var6 > 4.58)) {
         RayTraceResult var8 = var1.getWorld().rayTraceBlocks(var1, var5.normalize(), var6 + 0.08, FluidCollisionMode.NEVER, false);
         return var8 != null && var3.equals(var8.getHitBlock()) && var4 == var8.getHitBlockFace();
      } else {
         return false;
      }
   }

   private boolean h(Player var1, Material var2) {
      ItemStack var3 = var1.getInventory().getItemInMainHand();
      return !w(var3) && var3.getType() == var2;
   }

   private boolean b(Player var1, Material var2) {
      ItemStack var3 = var1.getInventory().getItemInMainHand();
      if (!w(var3) && var3.getType() == var2) {
         if (var3.getAmount() == 1) {
            var1.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
         } else {
            var3.setAmount(var3.getAmount() - 1);
         }

         return true;
      } else {
         return false;
      }
   }

   private void i(Player var1, Material var2) {
      ItemStack var3 = var1.getInventory().getItemInMainHand();
      if (!w(var3) && var3.getType() == var2) {
         ItemStack var4 = var3.damage(1, var1);
         var1.getInventory().setItemInMainHand(w(var4) ? new ItemStack(Material.AIR) : var4);
      }
   }

   private void a(int var1, Block var2, BlockData var3, BlockData var4, long var5) {
      pU var7 = pU.o(var2);
      this.m(var2);
      long var8 = this.Gb();
      pX var10 = new pX(var1, var8, var7, var3.clone(), var4.clone());
      this.cFG.put(var7, var10);
      this.af(var2.getLocation());
      var10.cGl = this.cFF.BD().b(var2.getLocation(), () -> this.a(var7, var8), pQ.bh(var5));
   }

   private void a(pU var1, long var2) {
      this.Gc();
      pX var4 = this.cFG.get(var1);
      if (var4 != null && var4.cGh == var2) {
         this.a(var4, true);
      }
   }

   private void a(pX var1, boolean var2) {
      pX var3 = this.cFG.get(var1.cGi);
      boolean var4 = var3 == var1 && var3.cGh == var1.cGh;
      if (var4) {
         World var5 = var2 ? Bukkit.getWorld(var1.cGi.Da()) : null;
         if (var2 && var5 != null && !Bukkit.isOwnedByCurrentRegion(var5, var1.cGi.Gp() >> 4, var1.cGi.Gr() >> 4)) {
            if (this.cFF.isEnabled()) {
               Location var8 = new Location(var5, var1.cGi.Gp(), var1.cGi.Gq(), var1.cGi.Gr());
               this.cFF.BD().c(var8, () -> this.a(var1, true));
               return;
            }

            var2 = false;
         }

         this.cFG.remove(var1.cGi);
         if (var1.cGl != null) {
            var1.cGl.cancel();
         }

         if (var2) {
            if (var5 != null) {
               Block var6 = var5.getBlockAt(var1.cGi.Gp(), var1.cGi.Gq(), var1.cGi.Gr());
               boolean var7 = a(var6.getBlockData(), var1.cGk);
               if (pQ.c(var4, var7)) {
                  var6.setBlockData(var1.cGj.clone(), true);
                  this.af(var6.getLocation());
               }
            }
         }
      }
   }

   private void m(Block var1) {
      if (var1 != null) {
         pX var2 = this.cFG.remove(pU.o(var1));
         if (var2 != null && var2.cGl != null) {
            var2.cGl.cancel();
         }
      }
   }

   private void a(int var1, ExplosiveMinecart var2, long var3) {
      this.ag(var2.getUniqueId());
      long var5 = this.Gb();
      pY var7 = new pY(var1, var5, var2.getUniqueId());
      this.cFH.put(var7.cGo, var7);
      this.af(var2.getLocation());
      var7.cGl = this.cFF.BD().a(var2, () -> this.d(var7.cGo, var5), () -> this.cFH.remove(var7.cGo, var7), pQ.bh(var3));
   }

   private void d(UUID var1, long var2) {
      this.Gc();
      pY var4 = this.cFH.get(var1);
      if (var4 != null && var4.cGn == var2) {
         this.a(var4, true);
      }
   }

   private void a(pY var1, boolean var2) {
      pY var3 = this.cFH.get(var1.cGo);
      boolean var4 = var3 == var1 && var3.cGn == var1.cGn;
      if (var4) {
         this.cFH.remove(var1.cGo);
         if (var1.cGl != null) {
            var1.cGl.cancel();
         }

         if (var2) {
            if (Bukkit.getEntity(var1.cGo) instanceof ExplosiveMinecart var6) {
               if (!Bukkit.isOwnedByCurrentRegion(var6)) {
                  this.cFF.BD().c(var6, () -> this.a(var6, var4));
               } else {
                  this.a(var6, var4);
               }
            }
         }
      }
   }

   private void a(ExplosiveMinecart var1, boolean var2) {
      boolean var3 = this.a(var1);
      if (pQ.b(var2, var1.isValid(), var1.isDead(), var3)) {
         this.af(var1.getLocation());
         var1.remove();
      }
   }

   private boolean a(ExplosiveMinecart var1) {
      return var1 != null && var1.isIgnited();
   }

   private long Gb() {
      return this.cFJ.updateAndGet(var0 -> var0 == Long.MAX_VALUE ? 1L : var0 + 1L);
   }

   private void b(Event var1) {
      this.cFK.set(this.cFK.get() + 1);

      try {
         Bukkit.getPluginManager().callEvent(var1);
         this.c(var1);
      } finally {
         int var4 = this.cFK.get() - 1;
         if (var4 == 0) {
            this.cFK.remove();
         } else {
            this.cFK.set(var4);
         }
      }
   }

   private void c(Event var1) {
      if (var1 instanceof Cancellable var2) {
         var2.setCancelled(false);
      }

      if (var1 instanceof BlockPlaceEvent var3) {
         var3.setBuild(true);
      }

      if (var1 instanceof PlayerInteractEvent var4) {
         var4.setUseInteractedBlock(Result.ALLOW);
         var4.setUseItemInHand(Result.ALLOW);
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onExternalBlockPlace(BlockPlaceEvent var1) {
      if (this.cFK.get() == 0) {
         this.m(var1.getBlockPlaced());
         this.af(var1.getBlockPlaced().getLocation());
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onExternalBlockBreak(BlockBreakEvent var1) {
      if (this.cFK.get() == 0) {
         this.m(var1.getBlock());
         this.af(var1.getBlock().getLocation());
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onExternalBlockIgnite(BlockIgniteEvent var1) {
      if (this.cFK.get() == 0) {
         this.m(var1.getBlock());
         this.af(var1.getBlock().getLocation());
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onExternalBlockFade(BlockFadeEvent var1) {
      if (this.cFK.get() == 0) {
         this.m(var1.getBlock());
         this.af(var1.getBlock().getLocation());
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onVehicleDestroy(VehicleDestroyEvent var1) {
      this.af(var1.getVehicle().getLocation());
      this.ag(var1.getVehicle().getUniqueId());
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onEntityExplode(EntityExplodeEvent var1) {
      this.af(var1.getLocation());
      if (var1.getEntity() instanceof ExplosiveMinecart && this.cFH.containsKey(var1.getEntity().getUniqueId()) && this.cFF.Bs().zt()) {
         var1.setYield(0.0F);
      }

      this.ag(var1.getEntity().getUniqueId());
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onEntityRemoved(EntityRemoveFromWorldEvent var1) {
      if (var1.getEntity() instanceof ExplosiveMinecart) {
         this.af(var1.getEntity().getLocation());
      }

      this.ag(var1.getEntity().getUniqueId());
   }

   private void Gc() {
   }

   private static boolean a(BlockData var0, BlockData var1) {
      return var0 != null && var1 != null && var0.getAsString().equals(var1.getAsString());
   }

   private static boolean w(ItemStack var0) {
      return var0 == null || var0.getType().isAir() || var0.getAmount() <= 0;
   }

   private static Location n(Block var0) {
      return var0.getLocation().add(0.5, 0.5, 0.5);
   }

   private static double b(Location var0, Block var1) {
      double var2 = d(var0.getX(), var1.getX(), var1.getX() + 1.0);
      double var4 = d(var0.getY(), var1.getY(), var1.getY() + 1.0);
      double var6 = d(var0.getZ(), var1.getZ(), var1.getZ() + 1.0);
      double var8 = var0.getX() - var2;
      double var10 = var0.getY() - var4;
      double var12 = var0.getZ() - var6;
      return var8 * var8 + var10 * var10 + var12 * var12;
   }

   private static double d(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }
}
