package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.EnumSet;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Waterlogged;
import org.bukkit.block.data.type.Fence;
import org.bukkit.block.data.type.Slab;
import org.bukkit.block.data.type.TrapDoor;
import org.bukkit.block.data.type.Wall;
import org.bukkit.block.data.type.Slab.Type;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Squid;
import org.bukkit.entity.WaterMob;
import org.bukkit.util.Vector;

public class MinecraftBlockExaminer implements BlockExaminer {
   private NPC npc;
   private static final Set<Material> avd = EnumSet.of(Material.LADDER, Material.VINE);
   private static final Set<Material> ave = EnumSet.of(Material.WATER, Material.LAVA);
   private static final Set<Material> avf = EnumSet.of(
      Material.SPRUCE_FENCE, Material.BIRCH_FENCE, Material.JUNGLE_FENCE, Material.ACACIA_FENCE, Material.DARK_OAK_FENCE
   );
   private static final Set<Material> avg = EnumSet.of(Material.AIR, Material.CACTUS);
   private static final Material avh = SpigotUtil.oG() ? Material.COBWEB : Material.valueOf(MinecraftBlockExaminer.avq);

   public MinecraftBlockExaminer() {
   }

   public MinecraftBlockExaminer(NPC var1) {
      this.npc = var1;
   }

   @Override
   public BlockExaminer$StandableState a(BlockSource var1, PathPoint var2) {
      Vector var3 = var2.ke();
      if (!var1.B(var3.getBlockY())) {
         return BlockExaminer$StandableState.NOT_STANDABLE;
      } else {
         Material var4 = var1.q(var3.getBlockX(), var3.getBlockY() - 1, var3.getBlockZ());
         Material var5 = var1.c(var3);
         boolean var6 = b(var4, var1.o(var3.getBlockX(), var3.getBlockY() - 1, var3.getBlockZ())) || b(var5, var4) || this.c(var4);
         if (!var6) {
            return BlockExaminer$StandableState.NOT_STANDABLE;
         } else {
            if (!d(var4)) {
               if (var2.kc() == null) {
                  return BlockExaminer$StandableState.NOT_STANDABLE;
               }

               Vector var7 = var2.kc().ke();
               if ((var7.getX() != var3.getX() || var7.getZ() != var3.getZ()) && var3.clone().subtract(var2.kc().ke()).getY() == 1.0) {
                  return BlockExaminer$StandableState.NOT_STANDABLE;
               }
            }

            return BlockExaminer$StandableState.STANDABLE;
         }
      }
   }

   @Override
   public float b(BlockSource var1, PathPoint var2) {
      Vector var3 = var2.ke();
      Material var4 = var1.q(var3.getBlockX(), var3.getBlockY() + 1, var3.getBlockZ());
      Material var5 = var1.q(var3.getBlockX(), var3.getBlockY() - 1, var3.getBlockZ());
      Material var6 = var1.c(var3);
      if (var4 != avh && var6 != avh && var5 != Material.SOUL_SAND && var5 != Material.ICE) {
         if ((this.npc == null || !d(this.npc.getCosmeticEntity())) && c(var1.c(var3), var1.a(var3))) {
            return var6 != Material.LAVA && !var6.name().equals(avi) ? 2.0F : 4.0F;
         } else {
            return 0.0F;
         }
      } else {
         return 2.0F;
      }
   }

   boolean c(Material var1) {
      return avd.contains(var1);
   }

   @Override
   public BlockExaminer$PassableState c(BlockSource var1, PathPoint var2) {
      Vector var3 = var2.ke();
      Material var4 = var1.c(var3);
      Material var5 = var1.q(var3.getBlockX(), var3.getBlockY() + 1, var3.getBlockZ());
      Material var6 = var1.q(var3.getBlockX(), var3.getBlockY() - 1, var3.getBlockZ());
      if (!this.c(var4) || !this.c(var5) && !this.c(var6)) {
         return a(var4, var1.o(var3.getBlockX(), var3.getBlockY(), var3.getBlockZ()))
               && a(var5, var1.o(var3.getBlockX(), var3.getBlockY() + 1, var3.getBlockZ()))
            ? BlockExaminer$PassableState.PASSABLE
            : BlockExaminer$PassableState.IMPASSABLE;
      } else {
         var2.a(new MinecraftBlockExaminer$LadderClimber(this));
         return BlockExaminer$PassableState.PASSABLE;
      }
   }

   private static boolean d(Material var0) {
      return !avf.contains(var0);
   }

   public static boolean a(Block... var0) {
      boolean var1 = true;

      for (Block var5 : var0) {
         var1 = a(var5.getType(), var5.getBlockData());
         if (!var1) {
            break;
         }
      }

      return var1;
   }

   public static boolean a(Material... var0) {
      boolean var1 = true;

      for (Material var5 : var0) {
         var1 &= !var5.isSolid();
      }

      return var1;
   }

   public static boolean a(Material var0, BlockData var1) {
      boolean var2 = !var0.isSolid();
      if (SpigotUtil.oG()) {
         if (var1 instanceof Slab var3) {
            if (var3.getType() != Type.BOTTOM) {
               var2 = false;
            }
         } else if (var1 instanceof TrapDoor var4) {
            var2 &= var4.isOpen();
         }
      }

      return var2;
   }

   public static boolean b(Block var0) {
      boolean var1 = b(var0.getType(), var0.getBlockData());
      if (!var1) {
         return false;
      } else {
         Block var2 = var0.getRelative(BlockFace.UP);
         return a(var2, var2.getRelative(BlockFace.UP));
      }
   }

   public static boolean e(Material var0) {
      return !avg.contains(var0) && var0.isSolid();
   }

   public static boolean b(Material var0, BlockData var1) {
      boolean var2 = e(var0);
      if (!var2 && SpigotUtil.oG() && var1 instanceof TrapDoor) {
         var2 = !((TrapDoor)var1).isOpen();
      }

      return var2;
   }

   public static Location a(Location var0, int var1, int var2) {
      return a(var0, var1, var2, null, new Random());
   }

   public static Location a(Location var0, int var1, int var2, Function<Block, Boolean> var3) {
      return a(var0, var1, var2, var3, new Random());
   }

   public static Location a(Location var0, int var1, int var2, Function<Block, Boolean> var3, Random var4) {
      for (int var5 = 0; var5 < 10; var5++) {
         int var6 = var0.getBlockX() + var4.nextInt(2 * var1 + 1) - var1;
         int var7 = var0.getBlockY() + var4.nextInt(2 * var2 + 1) - var2;
         int var8 = var0.getBlockZ() + var4.nextInt(2 * var1 + 1) - var1;
         if (var0.getWorld().isChunkLoaded(var6 >> 4, var8 >> 4)) {
            Block var9 = var0.getWorld().getBlockAt(var6, var7, var8);
            if (b(var9) && (var3 == null || (Boolean)var3.apply(var9))) {
               return var9.getLocation().add(0.0, 1.0, 0.0);
            }
         }
      }

      return null;
   }

   public static Location a(Location var0, int var1) {
      return b(var0, var1, var1);
   }

   public static Location b(Location var0, int var1, int var2) {
      return b(var0, var1, var2, var0x -> true);
   }

   public static Location b(Location var0, int var1, int var2, Function<Block, Boolean> var3) {
      Block var4 = var0.getBlock();
      if ((Boolean)var3.apply(var4) && b(var4.getRelative(BlockFace.DOWN))) {
         return var0;
      } else {
         for (int var5 = -var2; var5 <= var2; var5++) {
            for (int var6 = -var1; var6 <= var1; var6++) {
               for (int var7 = -var1; var7 <= var1; var7++) {
                  if (var4.getWorld().isChunkLoaded(var4.getX() + var6 >> 4, var4.getZ() + var7 >> 4)) {
                     Block var8 = var4.getRelative(var6, var5, var7);
                     if ((Boolean)var3.apply(var8) && b(var8.getRelative(BlockFace.DOWN))) {
                        return var8.getLocation();
                     }
                  }
               }
            }
         }

         return var0;
      }
   }

   public static Location b(Location var0, int var1) {
      Block var2 = var0.getBlock();
      if (b(var2.getRelative(BlockFace.DOWN))) {
         return var0;
      } else {
         for (int var3 = 0; var3 <= var1; var3++) {
            Block var4 = var2.getRelative(0, var3, 0);
            if (b(var4.getRelative(BlockFace.DOWN))) {
               return var0.clone().add(0.0, var3, 0.0);
            }
         }

         return var0;
      }
   }

   public static boolean f(Material var0) {
      return var0.name().contains(avj) && !var0.name().contains(avk);
   }

   public static boolean g(Material var0) {
      return var0.name().contains(avl) && !var0.name().contains(avm);
   }

   public static boolean b(Material... var0) {
      for (Material var4 : var0) {
         if (ave.contains(var4)) {
            return true;
         }
      }

      return false;
   }

   public static boolean c(Block var0) {
      return c(var0.getType(), var0.getBlockData());
   }

   public static boolean c(Material var0, BlockData var1) {
      if (b(var0)) {
         return true;
      } else {
         return !SpigotUtil.oG() ? false : var1 instanceof Waterlogged && ((Waterlogged)var1).isWaterlogged();
      }
   }

   public static boolean d(Entity var0) {
      if (var0 == null) {
         return false;
      } else {
         return !SpigotUtil.oG()
            ? var0 instanceof Squid
            : var0 instanceof WaterMob || var0.getType().name().equals(avn) || var0.getType().name().equals(avo) || var0.getType().name().equals(avp);
      }
   }

   static {
      if (!SpigotUtil.oG()) {
         ave.add(Material.valueOf(avi));
         ave.add(Material.valueOf(avr));
         avg.add(Material.valueOf(avi));
         avf.addAll(Lists.newArrayList(new Material[]{Material.valueOf(avs), Material.valueOf(avt), Material.valueOf(avu), Material.valueOf(avv)}));
      } else {
         try {
            avg.add(Material.valueOf(avw));
         } catch (IllegalArgumentException var6) {
         }

         try {
            avd.add(Material.valueOf(avx));
         } catch (IllegalArgumentException var5) {
         }

         avf.addAll(Lists.newArrayList(new Material[]{Material.valueOf(avy), Material.valueOf(avz), Material.valueOf(avA)}));

         for (Material var3 : Material.values()) {
            if (!var3.name().startsWith(avB) && var3.isBlock()) {
               try {
                  if (var3.createBlockData() instanceof Wall || var3.createBlockData() instanceof Fence) {
                     avf.add(var3);
                  }
               } catch (Throwable var7) {
               }
            }
         }
      }
   }
}
