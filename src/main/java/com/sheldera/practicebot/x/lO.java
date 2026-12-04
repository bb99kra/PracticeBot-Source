package com.sheldera.practicebot.x;

import net.minecraft.core.BlockPosition;
import net.minecraft.core.BlockPosition.MutableBlockPosition;
import net.minecraft.server.level.WorldServer;
import net.minecraft.tags.TagsBlock;
import net.minecraft.tags.TagsFluid;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.ICollisionAccess;
import net.minecraft.world.level.World;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BlockCampfire;
import net.minecraft.world.level.block.BlockDoor;
import net.minecraft.world.level.block.BlockFenceGate;
import net.minecraft.world.level.block.BlockLeaves;
import net.minecraft.world.level.block.BlockMinecartTrackAbstract;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.pathfinder.PathMode;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathTypeCache;
import net.minecraft.world.level.pathfinder.PathfindingContext;

public class lO extends PathfindingContext {
   private final PathTypeCache bOZ;
   private final ICollisionAccess bPa;
   private final BlockPosition bPb;
   private final MutableBlockPosition bPc = new MutableBlockPosition();

   public lO(ICollisionAccess var1, EntityLiving var2) {
      super(var1, new lz(EntityTypes.bp, var2.ao()));
      this.bPa = var1;
      World var3 = var2.ao();
      if (var3 instanceof WorldServer) {
         this.bOZ = ((WorldServer)var3).N();
      } else {
         this.bOZ = null;
      }

      this.bPb = var2.dK();
   }

   public IBlockData a(BlockPosition var1) {
      return this.bPa.a_(var1);
   }

   public PathType a(int var1, int var2, int var3) {
      MutableBlockPosition var4 = this.bPc.d(var1, var2, var3);
      return this.bOZ == null ? a(this.bPa, var4) : this.bOZ.a(this.bPa, var4);
   }

   public ICollisionAccess a() {
      return this.bPa;
   }

   public BlockPosition b() {
      return this.bPb;
   }

   static PathType a(IBlockAccess var0, BlockPosition var1) {
      IBlockData var2 = var0.a_(var1);
      Block var3 = var2.b();
      if (var2.l()) {
         return PathType.b;
      } else if (var2.a(TagsBlock.O) || var2.a(Blocks.fV) || var2.a(Blocks.uc)) {
         return PathType.e;
      } else if (var2.a(Blocks.rP)) {
         return PathType.f;
      } else if (var2.a(Blocks.es) || var2.a(Blocks.pg)) {
         return PathType.q;
      } else if (var2.a(Blocks.qg)) {
         return PathType.w;
      } else if (var2.a(Blocks.gr)) {
         return PathType.x;
      } else if (!var2.a(Blocks.cn) && !var2.a(Blocks.tQ)) {
         Fluid var4 = var2.y();
         if (var4.a(TagsFluid.b)) {
            return PathType.i;
         } else if (a(var2)) {
            return PathType.o;
         } else if (var3 instanceof BlockDoor var5) {
            if ((Boolean)var2.c(BlockDoor.e)) {
               return PathType.r;
            } else {
               return var5.b().c() ? PathType.s : PathType.t;
            }
         } else if (var3 instanceof BlockMinecartTrackAbstract) {
            return PathType.l;
         } else if (var3 instanceof BlockLeaves) {
            return PathType.v;
         } else if (!var2.a(TagsBlock.S) && !var2.a(TagsBlock.I) && (!(var3 instanceof BlockFenceGate) || (Boolean)var2.c(BlockFenceGate.b))) {
            if (!var2.a(PathMode.a)) {
               return PathType.a;
            } else {
               return var4.a(TagsFluid.a) ? PathType.j : PathType.b;
            }
         } else {
            return PathType.h;
         }
      } else {
         return PathType.y;
      }
   }

   static boolean a(IBlockData var0) {
      return var0.a(TagsBlock.aY) || var0.a(Blocks.K) || var0.a(Blocks.lF) || BlockCampfire.h(var0) || var0.a(Blocks.gk);
   }
}
