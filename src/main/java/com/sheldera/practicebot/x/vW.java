package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Levelled;
import org.bukkit.block.data.Waterlogged;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

final class vW implements Listener {
   private static final double dJo = 4.5;
   private static final double dJp = 20.25;
   private static final double dJq = 0.08;
   private static final BlockFace[] dJr = new BlockFace[]{BlockFace.DOWN, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.WEST, BlockFace.EAST, BlockFace.UP};
   private static final double[][] dJs = new double[][]{
      {0.0, 0.0}, {-0.28, 0.0}, {0.28, 0.0}, {0.0, -0.28}, {0.0, 0.28}, {-0.24, -0.24}, {-0.24, 0.24}, {0.24, -0.24}, {0.24, 0.24}
   };
   private final PracticeBotPlugin dJt;
   private final Map<vY, wa> dJu = new ConcurrentHashMap<>();
   private final Map<Integer, Long> dJv = new ConcurrentHashMap<>();
   private final ThreadLocal<Integer> dJw = ThreadLocal.withInitial(() -> 0);

   vW(PracticeBotPlugin var1) {
      this.dJt = Objects.requireNonNull(var1, "plugin");
      this.Gc();
      Bukkit.getPluginManager().registerEvents(this, var1);
   }

   boolean a(int var1, Player var2, Block var3, Material var4, Material var5, long var6) {
      this.Gc();
      vX var8 = this.b(var1, var2, var3, var4, var5);
      if (var8 != null && this.a(var2, var8)) {
         BlockData var9 = var8.Gg();
         wb var10 = var8.Rv();
         BlockState var11 = var3.getState();
         BlockData var12 = var3.getBlockData().clone();
         ItemStack var13 = var2.getInventory().getItemInMainHand().clone();
         var3.setBlockData(var9, false);
         BlockPlaceEvent var14 = new BlockPlaceEvent(var3, var11, var10.Gm(), var13, var2, true, EquipmentSlot.HAND);
         this.b(var14);
         if (!var14.isCancelled() && var14.canBuild()) {
            if (!a(var3.getBlockData(), var9)) {
               return false;
            } else if (!this.h(var2, var5)) {
               var3.setBlockData(var12, false);
               return false;
            } else {
               var3.setBlockData(var9, true);
               if (var3.getType() == var4 && this.b(var2, var5)) {
                  this.a(var1, var3, var12, var3.getBlockData().clone(), var6);
                  return true;
               } else {
                  if (a(var3.getBlockData(), var9)) {
                     var3.setBlockData(var12, false);
                  }

                  return false;
               }
            }
         } else {
            var3.setBlockData(var12, false);
            return false;
         }
      } else {
         return false;
      }
   }

   boolean a(int var1, Player var2, Block var3, Material var4, long var5) {
      this.Gc();
      vX var7 = this.d(var1, var2, var3, var4);
      if (var7 != null && this.a(var2, var7)) {
         Material var8 = this.am(var4);
         wb var9 = var7.Rv();
         BlockData var10 = var3.getBlockData().clone();
         BlockData var11 = var8.createBlockData();
         ItemStack var12 = new ItemStack(Material.BUCKET);
         PlayerBucketEmptyEvent var13 = new PlayerBucketEmptyEvent(var2, var3, var9.Gm(), var9.Gn(), var4, var12, EquipmentSlot.HAND);
         this.b(var13);
         ItemStack var14 = cloneOrNull(var13.getItemStack());
         if (!var13.isCancelled()
            && a(var3.getBlockData(), var10)
            && this.h(var2, var4)
            && this.d(var2, var14)
            && (var4 != Material.LAVA_BUCKET || this.av(var3))) {
            var3.setBlockData(var11, true);
            if (var3.getType() == var8 && this.a(var2, var4, var14)) {
               this.a(var1, var3, var10, var3.getBlockData().clone(), var5);
               return true;
            } else {
               var3.setBlockData(var10, false);
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   boolean av(Block var1) {
      this.Gc();
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = this.aw(var1);
         return !vp.a(
            this.ax(var1),
            var2,
            this.ax(var1.getRelative(BlockFace.NORTH)),
            this.ax(var1.getRelative(BlockFace.SOUTH)),
            this.ax(var1.getRelative(BlockFace.WEST)),
            this.ax(var1.getRelative(BlockFace.EAST))
         );
      }
   }

   private boolean aw(Block var1) {
      Block var2 = var1.getRelative(BlockFace.UP);

      for (int var3 = 1; var3 <= 4; var3++) {
         if (this.ax(var2)) {
            return true;
         }

         if (!var2.getType().isAir()) {
            return false;
         }

         var2 = var2.getRelative(BlockFace.UP);
      }

      return false;
   }

   private boolean ax(Block var1) {
      if (var1 == null) {
         return false;
      } else {
         Material var2 = var1.getType();
         return vp.ah(var2) ? true : var1.getBlockData() instanceof Waterlogged var4 && var4.isWaterlogged();
      }
   }

   boolean a(int var1, Player var2, Block var3, Material var4, Material var5) {
      this.Gc();
      vX var6 = this.c(var1, var2, var3, var4, var5);
      if (var6 != null && this.a(var2, var6)) {
         RayTraceResult var7 = this.u(var2, var3);
         boolean var8 = var2.getEyeLocation().getBlock().equals(var3);
         BlockData var9 = var3.getBlockData().clone();
         BlockFace var10 = var8 ? BlockFace.UP : var7.getHitBlockFace();
         PlayerBucketFillEvent var11 = new PlayerBucketFillEvent(var2, var3, var3, var10, Material.BUCKET, new ItemStack(var5), EquipmentSlot.HAND);
         this.b(var11);
         ItemStack var12 = cloneOrNull(var11.getItemStack());
         if (!var11.isCancelled() && a(var3.getBlockData(), var9) && this.h(var2, Material.BUCKET) && this.d(var2, var12)) {
            this.az(var3);
            var3.setType(Material.AIR, true);
            if (!this.a(var2, Material.BUCKET, var12)) {
               var3.setBlockData(var9, false);
               return false;
            } else {
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   boolean c(int var1, Player var2, Block var3, Material var4) {
      this.Gc();
      ItemStack var5 = var2 == null ? null : var2.getInventory().getItemInMainHand();
      if (this.d(var1, var2, var3) && var4 != null && var3.getType() == var4 && !w(var5) && var5.getType().name().endsWith("_SWORD")) {
         RayTraceResult var6 = this.w(var2, var3);
         boolean var7 = var2.getEyeLocation().getBlock().equals(var3);
         if (var7 || var6 != null && var6.getHitBlockFace() != null) {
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
                  this.az(var3);
                  ItemStack var12 = var2.getInventory().getItemInMainHand();
                  if (!w(var12) && var12.getType().name().endsWith("_SWORD")) {
                     ItemStack var13 = var12.damage(1, var2);
                     var2.getInventory().setItemInMainHand(w(var13) ? null : var13);
                  }

                  if (var9.getExpToDrop() > 0) {
                     var3.getWorld().spawn(var3.getLocation().add(0.5, 0.5, 0.5), ExperienceOrb.class, var1x -> var1x.setExperience(var9.getExpToDrop()));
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

   void cw(int var1) {
      this.Gc();
      ArrayList var2 = new ArrayList();

      for (wa var4 : this.dJu.values()) {
         if (var4.dJH == var1) {
            var2.add(var4);
         }
      }

      for (wa var6 : var2) {
         this.a(var6, true);
      }

      this.dJv.remove(var1);
   }

   void Dh() {
      this.Gc();

      for (wa var3 : new ArrayList<>(this.dJu.values())) {
         this.a(var3, true);
      }

      this.dJv.clear();
   }

   boolean a(int var1, Block var2) {
      this.Gc();
      if (var2 == null) {
         return false;
      } else {
         wa var3 = this.dJu.get(vY.ba(var2));
         return var3 != null && var3.dJH == var1;
      }
   }

   Location s(Player var1, Block var2) {
      this.Gc();
      if (var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())) {
         wb var3 = this.t(var1, var2);
         return var3 == null ? null : var3.Gs().clone();
      } else {
         return null;
      }
   }

   vX b(int var1, Player var2, Block var3, Material var4, Material var5) {
      this.Gc();
      if (this.d(var1, var2, var3)
         && var4 != null
         && var4.isBlock()
         && !var4.isAir()
         && var5 != null
         && this.h(var2, var5)
         && !this.dJu.containsKey(vY.ba(var3))
         && this.ay(var3)
         && (!var4.isSolid() || !this.l(var3))) {
         BlockData var6;
         try {
            var6 = var4.createBlockData();
         } catch (IllegalArgumentException var8) {
            return null;
         }

         if (!var3.canPlace(var6)) {
            return null;
         } else {
            wb var7 = this.t(var2, var3);
            return var7 == null ? null : new vX(vZ.PLACE_BLOCK, var3, var7, var7.Gs().clone(), var5, var6);
         }
      } else {
         return null;
      }
   }

   vX d(int var1, Player var2, Block var3, Material var4) {
      this.Gc();
      Material var5 = this.am(var4);
      if (var5 != null
         && this.d(var1, var2, var3)
         && this.h(var2, var4)
         && !this.dJu.containsKey(vY.ba(var3))
         && !var3.isLiquid()
         && var3.isReplaceable()
         && (var4 != Material.LAVA_BUCKET || this.av(var3))
         && (var4 != Material.WATER_BUCKET || !var3.getWorld().isUltraWarm())) {
         wb var6 = this.t(var2, var3);
         return var6 == null ? null : new vX(vZ.EMPTY_BUCKET, var3, var6, var6.Gs().clone(), var4, var5.createBlockData());
      } else {
         return null;
      }
   }

   vX c(int var1, Player var2, Block var3, Material var4, Material var5) {
      this.Gc();
      if (this.d(var1, var2, var3) && this.am(var5) == var4 && var3.getType() == var4 && this.at(var3) && this.h(var2, Material.BUCKET)) {
         Location var6 = this.v(var2, var3);
         return var6 == null ? null : new vX(vZ.PICK_UP_FLUID, var3, null, var6, Material.BUCKET, var3.getBlockData().clone());
      } else {
         return null;
      }
   }

   boolean a(Player var1, vX var2) {
      this.Gc();
      if (var1 == null
         || var2 == null
         || var2.Gl() == null
         || !var1.isValid()
         || var1.isDead()
         || !var1.getWorld().equals(var2.Gl().getWorld())
         || !this.h(var1, var2.Go())) {
         return false;
      } else if (var2.Ru() != vZ.PICK_UP_FLUID) {
         return var2.Rv() != null && this.a(var1, var2.Rv());
      } else if (var1.getEyeLocation().getBlock().equals(var2.Gl())) {
         return true;
      } else {
         RayTraceResult var3 = this.u(var1, var2.Gl());
         return var3 != null && var3.getHitBlockFace() != null;
      }
   }

   Location d(Player var1, Block var2) {
      this.Gc();
      if (var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld()) && !(b(var1.getEyeLocation(), var2) > 20.25)) {
         Location var3 = n(var2);
         if (var1.getEyeLocation().getBlock().equals(var2)) {
            return var3;
         } else {
            double[][] var4 = new double[][]{
               {0.0, 0.0, 0.0}, {-0.44, 0.0, 0.0}, {0.44, 0.0, 0.0}, {0.0, -0.44, 0.0}, {0.0, 0.44, 0.0}, {0.0, 0.0, -0.44}, {0.0, 0.0, 0.44}
            };

            for (double[] var8 : var4) {
               Location var9 = var3.clone().add(var8[0], var8[1], var8[2]);
               if (this.a(var1.getEyeLocation(), var9, var2, FluidCollisionMode.NEVER, false)) {
                  return var9;
               }
            }

            return null;
         }
      } else {
         return null;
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

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onExternalBlockPlace(BlockPlaceEvent var1) {
      if (this.dJw.get() == 0) {
         this.az(var1.getBlockPlaced());
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onExternalBlockBreak(BlockBreakEvent var1) {
      if (this.dJw.get() == 0) {
         this.az(var1.getBlock());
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onExternalBucketEmpty(PlayerBucketEmptyEvent var1) {
      if (this.dJw.get() == 0) {
         this.az(var1.getBlock());
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onExternalBucketFill(PlayerBucketFillEvent var1) {
      if (this.dJw.get() == 0) {
         this.az(var1.getBlock());
      }
   }

   private boolean d(int var1, Player var2, Block var3) {
      if (var1 >= 0 && var2 != null && var3 != null && this.dJt.isEnabled() && var2.isValid() && !var2.isDead() && var2.getWorld().equals(var3.getWorld())) {
         World var4 = var3.getWorld();
         int var5 = var3.getY();
         if (var5 >= var4.getMinHeight() && var5 < var4.getMaxHeight()) {
            Location var6 = n(var3);
            return var4.getWorldBorder().isInside(var6) && b(var2.getEyeLocation(), var3) <= 20.25;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean ay(Block var1) {
      return var1.isReplaceable() && !var1.isLiquid();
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

   private wb t(Player var1, Block var2) {
      Location var3 = var1.getEyeLocation();
      wb var4 = null;
      double var5 = Double.MAX_VALUE;

      for (BlockFace var10 : dJr) {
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

            for (double[] var19 : dJs) {
               Location var20 = var13.clone().add(var14.clone().multiply(var19[0])).add(var15.clone().multiply(var19[1]));
               double var21 = var3.distanceSquared(var20);
               if (!(var21 > 20.25) && !(var21 >= var5) && this.a(var3, var20, var11, var12, FluidCollisionMode.NEVER, false)) {
                  var4 = new wb(var11, var12, var20.clone());
                  var5 = var21;
                  break;
               }
            }
         }
      }

      return var4;
   }

   private boolean a(Player var1, wb var2) {
      Location var3 = var1.getEyeLocation();
      Vector var4 = var3.getDirection();
      if (var4.lengthSquared() < 1.0E-6) {
         return false;
      } else {
         RayTraceResult var5 = var3.getWorld().rayTraceBlocks(var3, var4.normalize(), 4.58, FluidCollisionMode.NEVER, false);
         return var5 != null && var2.Gm().equals(var5.getHitBlock()) && var2.Gn() == var5.getHitBlockFace();
      }
   }

   private RayTraceResult u(Player var1, Block var2) {
      Location var3 = var1.getEyeLocation();
      Vector var4 = var3.getDirection();
      if (var4.lengthSquared() < 1.0E-6) {
         return null;
      } else {
         RayTraceResult var5 = var3.getWorld().rayTraceBlocks(var3, var4.normalize(), 4.58, FluidCollisionMode.SOURCE_ONLY, false);
         return var5 != null && var2.equals(var5.getHitBlock()) ? var5 : null;
      }
   }

   private Location v(Player var1, Block var2) {
      Location var3 = var1.getEyeLocation();
      if (var3.getBlock().equals(var2)) {
         return n(var2);
      } else {
         Location var4 = n(var2);
         double[][] var5 = new double[][]{
            {0.0, 0.0, 0.0}, {-0.34, 0.0, 0.0}, {0.34, 0.0, 0.0}, {0.0, -0.34, 0.0}, {0.0, 0.34, 0.0}, {0.0, 0.0, -0.34}, {0.0, 0.0, 0.34}
         };

         for (double[] var9 : var5) {
            Location var10 = var4.clone().add(var9[0], var9[1], var9[2]);
            if (this.a(var3, var10, var2, FluidCollisionMode.ALWAYS, false)) {
               return var10;
            }
         }

         return null;
      }
   }

   private RayTraceResult w(Player var1, Block var2) {
      Location var3 = var1.getEyeLocation();
      Vector var4 = var3.getDirection();
      if (var4.lengthSquared() < 1.0E-6) {
         return null;
      } else {
         RayTraceResult var5 = var3.getWorld().rayTraceBlocks(var3, var4.normalize(), 4.58, FluidCollisionMode.NEVER, false);
         return var5 != null && var2.equals(var5.getHitBlock()) ? var5 : null;
      }
   }

   private boolean a(Location var1, Location var2, Block var3, FluidCollisionMode var4, boolean var5) {
      Vector var6 = var2.toVector().subtract(var1.toVector());
      double var7 = var6.length();
      if (!(var7 < 1.0E-6) && !(var7 > 4.58)) {
         RayTraceResult var9 = var1.getWorld().rayTraceBlocks(var1, var6.normalize(), var7 + 0.08, var4, var5);
         return var9 != null && var3.equals(var9.getHitBlock());
      } else {
         return false;
      }
   }

   private boolean a(Location var1, Location var2, Block var3, BlockFace var4, FluidCollisionMode var5, boolean var6) {
      Vector var7 = var2.toVector().subtract(var1.toVector());
      double var8 = var7.length();
      if (!(var8 < 1.0E-6) && !(var8 > 4.58)) {
         RayTraceResult var10 = var1.getWorld().rayTraceBlocks(var1, var7.normalize(), var8 + 0.08, var5, var6);
         return var10 != null && var3.equals(var10.getHitBlock()) && var4 == var10.getHitBlockFace();
      } else {
         return false;
      }
   }

   private boolean at(Block var1) {
      return !(var1.getBlockData() instanceof Levelled var3 && var3.getLevel() != var3.getMinimumLevel());
   }

   private Material am(Material var1) {
      if (var1 == Material.WATER_BUCKET) {
         return Material.WATER;
      } else {
         return var1 == Material.LAVA_BUCKET ? Material.LAVA : null;
      }
   }

   private boolean h(Player var1, Material var2) {
      ItemStack var3 = var1.getInventory().getItemInMainHand();
      return var3 != null && var3.getType() == var2 && var3.getAmount() > 0;
   }

   private boolean b(Player var1, Material var2) {
      ItemStack var3 = var1.getInventory().getItemInMainHand();
      if (var3 != null && var3.getType() == var2 && var3.getAmount() > 0) {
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

   private boolean a(Player var1, Material var2, ItemStack var3) {
      if (this.h(var1, var2) && this.d(var1, var3)) {
         PlayerInventory var4 = var1.getInventory();
         ItemStack var5 = var4.getItemInMainHand();
         if (var5.getAmount() == 1) {
            var4.setItemInMainHand(w(var3) ? new ItemStack(Material.AIR) : var3.clone());
            return true;
         } else {
            var5.setAmount(var5.getAmount() - 1);
            if (!w(var3)) {
               var4.addItem(new ItemStack[]{var3.clone()});
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private boolean d(Player var1, ItemStack var2) {
      if (w(var2)) {
         return true;
      } else {
         PlayerInventory var3 = var1.getInventory();
         ItemStack var4 = var3.getItemInMainHand();
         if (var4 != null && var4.getAmount() > 1) {
            int var5 = var3.getHeldItemSlot();
            ItemStack[] var6 = var3.getStorageContents();
            int var7 = var2.getAmount();

            for (int var8 = 0; var8 < var6.length; var8++) {
               if (var8 != var5) {
                  ItemStack var9 = var6[var8];
                  if (w(var9)) {
                     var7 -= var2.getMaxStackSize();
                  } else if (var9.isSimilar(var2) && var9.getAmount() < var9.getMaxStackSize()) {
                     var7 -= var9.getMaxStackSize() - var9.getAmount();
                  }

                  if (var7 <= 0) {
                     return true;
                  }
               }
            }

            return false;
         } else {
            return true;
         }
      }
   }

   private void a(int var1, Block var2, BlockData var3, BlockData var4, long var5) {
      vY var7 = vY.ba(var2);
      long var8 = this.dK(var1);
      wa var10 = new wa(var1, var8, var7, var3.clone(), var4.clone());
      this.dJu.put(var7, var10);
      if (var5 > 0L) {
         var10.dJM = this.dJt.BD().b(var2.getLocation(), () -> this.a(var7, var1, var8), var5);
      }
   }

   private long dK(int var1) {
      return this.dJv.compute(var1, (var0, var1x) -> var1x != null && var1x != Long.MAX_VALUE ? var1x + 1L : 1L);
   }

   private void a(vY var1, int var2, long var3) {
      this.Gc();
      wa var5 = this.dJu.get(var1);
      if (var5 != null && var5.dJH == var2 && var5.dJI == var3) {
         var5.dJM = null;
         this.a(var5, true);
      }
   }

   private void az(Block var1) {
      if (var1 != null) {
         wa var2 = this.dJu.get(vY.ba(var1));
         if (var2 != null) {
            this.a(var2, false);
         }
      }
   }

   private void a(wa var1, boolean var2) {
      wa var3 = this.dJu.get(var1.dJJ);
      if (var3 != null && var3.dJI == var1.dJI && var3.dJH == var1.dJH) {
         World var4 = var2 ? Bukkit.getWorld(var1.dJJ.Da()) : null;
         if (var2 && var4 != null && !Bukkit.isOwnedByCurrentRegion(var4, var1.dJJ.Gp() >> 4, var1.dJJ.Gr() >> 4)) {
            if (this.dJt.isEnabled()) {
               Location var5 = new Location(var4, var1.dJJ.Gp(), var1.dJJ.Gq(), var1.dJJ.Gr());
               this.dJt.BD().c(var5, () -> this.a(var1, true));
               return;
            }

            var2 = false;
         }

         this.dJu.remove(var1.dJJ);
         if (var1.dJM != null) {
            var1.dJM.cancel();
            var1.dJM = null;
         }

         if (var2) {
            this.a(var1);
         }
      }
   }

   private void a(wa var1) {
      World var2 = Bukkit.getWorld(var1.dJJ.Da());
      if (var2 != null) {
         Block var3 = var2.getBlockAt(var1.dJJ.Gp(), var1.dJJ.Gq(), var1.dJJ.Gr());
         if (a(var3.getBlockData(), var1.dJL)) {
            Material var4 = var1.dJL.getMaterial();
            boolean var5 = var4 == Material.WATER || var4 == Material.LAVA;
            var3.setBlockData(var1.dJK.clone(), var5);
         }
      }
   }

   private void b(Event var1) {
      this.dJw.set(this.dJw.get() + 1);

      try {
         Bukkit.getPluginManager().callEvent(var1);
         this.c(var1);
      } finally {
         int var4 = this.dJw.get() - 1;
         if (var4 == 0) {
            this.dJw.remove();
         } else {
            this.dJw.set(var4);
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
   }

   private void Gc() {
   }

   private static boolean a(BlockData var0, BlockData var1) {
      return var0 != null && var1 != null && var0.getAsString().equals(var1.getAsString());
   }

   private static ItemStack cloneOrNull(ItemStack var0) {
      return w(var0) ? null : var0.clone();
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
