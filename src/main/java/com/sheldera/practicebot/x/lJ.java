package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.core.BaseBlockPosition;
import net.minecraft.core.BlockPosition;
import net.minecraft.core.EnumDirection;
import net.minecraft.core.SectionPosition;
import net.minecraft.core.BlockPosition.MutableBlockPosition;
import net.minecraft.tags.TagsBlock;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.World;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.Pathfinder;
import net.minecraft.world.level.pathfinder.PathfinderAbstract;
import net.minecraft.world.level.pathfinder.PathfinderNormal;
import net.minecraft.world.phys.Vec3D;

public class lJ extends NavigationAbstract {
   private boolean bOJ;
   private final AttributeModifiable bOK;
   protected boolean m;
   private boolean bOL;
   protected int f;
   protected Vec3D g = Vec3D.c;
   protected long j;
   protected float l = 0.5F;
   private float bOM = 1.0F;
   private final EntityLiving mob;
   private final lQ mvmt;
   protected lK nodeEvaluator;
   protected PathEntity c;
   private final lN bON;
   private int bOO;
   protected double d;
   private BlockPosition bOP;
   protected int e;
   protected long n;
   protected BaseBlockPosition h = BaseBlockPosition.i;
   protected double k;
   protected long i;

   public lJ(EntityLiving var1, World var2) {
      super(new EntitySlime(EntityTypes.bp, var2), var2);
      this.mob = var1;
      this.mvmt = lQ.from(var1);
      this.bOK = var1.h(GenericAttributes.o);
      this.nodeEvaluator = new lK();
      this.nodeEvaluator.a(true);
      this.bON = new lN(this.nodeEvaluator, gw.MINECRAFT_PATHFINDER_MAXIMUM_VISITED_NODES.asInt());
   }

   public boolean b(PathType var1) {
      return var1 != PathType.n && var1 != PathType.g && var1 != PathType.p && var1 != PathType.d;
   }

   public boolean p() {
      return this.nodeEvaluator.f();
   }

   protected boolean a(Vec3D var1, Vec3D var2) {
      return false;
   }

   public boolean c() {
      return true;
   }

   public boolean canOpenDoors() {
      return this.nodeEvaluator.d();
   }

   public boolean canPassDoors() {
      return this.nodeEvaluator.d();
   }

   protected boolean a() {
      return this.mob.aV() || this.mob.bB() || this.mob.cq();
   }

   public PathEntity a(BlockPosition var1, int var2) {
      Chunk var3 = this.b.ac().a(SectionPosition.a(var1.u()), SectionPosition.a(var1.w()));
      if (var3 == null) {
         return null;
      } else {
         if (var3.a_((BlockPosition)var1).l()) {
            MutableBlockPosition var4 = var1.k().c(EnumDirection.a);

            while (var4.v() > this.b.K_() && var3.a_(var4).l()) {
               var4.c(EnumDirection.a);
            }

            if (var4.v() > this.b.K_()) {
               return this.supercreatePath(var4.d(), var2);
            }

            var4.q(var1.v() + 1);

            while (var4.v() <= this.b.aw() && var3.a_(var4).l()) {
               var4.c(EnumDirection.b);
            }

            var1 = var4;
         }

         if (!var3.a_((BlockPosition)var1).e()) {
            return this.supercreatePath((BlockPosition)var1, var2);
         } else {
            MutableBlockPosition var5 = var1.k().c(EnumDirection.b);

            while (var5.v() <= this.b.aw() && var3.a_(var5).e()) {
               var5.c(EnumDirection.b);
            }

            return this.supercreatePath(var5.j(), var2);
         }
      }
   }

   public PathEntity a(BlockPosition var1, int var2, int var3) {
      return this.a(ImmutableSet.of(var1), 8, false, var2, var3);
   }

   public PathEntity a(Entity var1, int var2) {
      return this.a(var1.dK(), var2);
   }

   public PathEntity a(Set<BlockPosition> var1, int var2) {
      return this.a(var1, 8, false, var2);
   }

   protected PathEntity a(Set<BlockPosition> var1, int var2, boolean var3, int var4) {
      return this.a(var1, var2, var3, var4, (float)this.bOK.g());
   }

   protected PathEntity a(Set<BlockPosition> var1, int var2, boolean var3, int var4, float var5) {
      if (var1.isEmpty() || this.mob.dR() < this.b.K_() || !this.a()) {
         return null;
      } else if (this.c != null && !this.c.c() && var1.contains(this.bOP)) {
         return this.c;
      } else {
         BlockPosition var6 = var3 ? this.mob.dK().d() : this.mob.dK();
         int var7 = (int)(var5 + var2);
         ChunkCache var8 = new ChunkCache(this.b, var6.b(-var7, -var7, -var7), var6.b(var7, var7, var7));
         PathEntity var9 = this.bON.findPath(var8, this.mob, var1, var5, var4, this.bOM);
         if (var9 != null && var9.l() != null) {
            this.bOP = var9.l();
            this.bOO = var4;
            this.tg();
         }

         return var9;
      }
   }

   public PathEntity a(Stream<BlockPosition> var1, int var2) {
      return this.a(var1.collect(Collectors.toSet()), 8, false, var2);
   }

   protected Pathfinder a(int var1) {
      return new Pathfinder(this.nodeEvaluator, var1);
   }

   protected void b(Vec3D var1) {
      if (this.e - this.f > 100) {
         float var2 = this.mob.fM() >= 1.0F ? this.mob.fM() : this.mob.fM() * this.mob.fM();
         float var3 = var2 * 100.0F * 0.25F;
         if (var1.g(this.g) < var3 * var3) {
            this.bOL = true;
            this.n();
         } else {
            this.bOL = false;
         }

         this.f = this.e;
         this.g = var1;
      }

      if (this.c != null && !this.c.c()) {
         BlockPosition var7 = this.c.g();
         long var8 = this.b.au();
         if (var7.equals(this.h)) {
            this.i = this.i + (var8 - this.j);
         } else {
            this.h = var7;
            double var5 = var1.f(Vec3D.c(this.h));
            this.k = this.mob.fM() > 0.0F ? var5 / this.mob.fM() * 20.0 : 0.0;
         }

         if (this.k > 0.0 && this.i > this.k * 3.0) {
            this.th();
         }

         this.j = var8;
      }
   }

   protected void k() {
      Vec3D var1 = this.b();
      this.l = this.mob.dF() > 0.75F ? this.mob.dF() / 2.0F : 0.75F - this.mob.dF() / 2.0F;
      BlockPosition var2 = this.c.g();
      double var3 = Math.abs(this.mob.dP() - (var2.u() + 0.5));
      double var5 = Math.abs(this.mob.dR() - var2.v());
      double var7 = Math.abs(this.mob.dV() - (var2.w() + 0.5));
      boolean var9 = var3 < this.l && var7 < this.l && var5 < 1.0;
      if (var9 || this.b(this.c.h().l) && this.e(var1)) {
         this.c.a();
      }

      this.b(var1);
   }

   protected double a(Vec3D var1) {
      BlockPosition var2 = BlockPosition.a(var1);
      return this.b.a_(var2.e()).l() ? var1.h : PathfinderNormal.a(this.b, var2);
   }

   public float q() {
      return this.l;
   }

   public PathfinderAbstract o() {
      return this.nodeEvaluator;
   }

   public PathEntity j() {
      return this.c;
   }

   public PathEntity getPathEntity() {
      return this.c;
   }

   private int tf() {
      if (this.mob.by() && this.p()) {
         int var1 = this.mob.dQ();
         IBlockData var2 = this.b.a_(BlockPosition.a(this.mob.dP(), var1, this.mob.dV()));
         int var3 = 0;

         while (var2.a(Blocks.J)) {
            var2 = this.b.a_(BlockPosition.a(this.mob.dP(), ++var1, this.mob.dV()));
            if (++var3 > 16) {
               return this.mob.dQ();
            }
         }

         return var1;
      } else {
         return MathHelper.c(this.mob.dR() + 0.5);
      }
   }

   public BlockPosition h() {
      return this.bOP;
   }

   protected Vec3D b() {
      return new Vec3D(this.mob.dP(), this.tf(), this.mob.dV());
   }

   protected boolean hasValidPathType(PathType var1) {
      return var1 != PathType.j && var1 != PathType.i ? var1 != PathType.b : false;
   }

   public boolean l() {
      return this.c == null || this.c.c();
   }

   public boolean m() {
      return !this.l();
   }

   public boolean a(BlockPosition var1) {
      BlockPosition var2 = var1.e();
      return this.b.a_(var2).s();
   }

   public boolean r() {
      return this.bOL;
   }

   public boolean a(double var1, double var3, double var5, double var7) {
      return this.a(this.a(BlockPosition.a(var1, var3, var5), 1), var7);
   }

   public boolean a(Entity var1, double var2) {
      PathEntity var4 = this.a(var1, 1);
      return var4 != null && this.a(var4, var2);
   }

   public boolean a(PathEntity var1, double var2) {
      if (var1 == null) {
         this.c = null;
         return false;
      } else {
         if (!var1.a(this.c)) {
            this.c = var1;
         }

         if (this.l()) {
            return false;
         } else {
            this.e();
            if (this.c.e() <= 0) {
               return false;
            } else {
               this.d = var2;
               Vec3D var4 = this.b();
               this.f = this.e;
               this.g = var4;
               return true;
            }
         }
      }
   }

   public void i() {
      if (this.b.au() - this.n > 20L) {
         if (this.bOP != null) {
            this.c = null;
            this.c = this.a(this.bOP, this.bOO);
            this.n = this.b.au();
            this.m = false;
         }
      } else {
         this.m = true;
      }
   }

   public void g() {
      this.bOM = 1.0F;
   }

   private void tg() {
      this.h = BaseBlockPosition.i;
      this.i = 0L;
      this.k = 0.0;
      this.bOL = false;
   }

   public void setAvoidSun(boolean var1) {
      this.bOJ = var1;
   }

   public void a(boolean var1) {
      this.nodeEvaluator.c(var1);
   }

   public void e(boolean var1) {
      this.nodeEvaluator.b(var1);
   }

   public void setCanPassDoors(boolean var1) {
      this.nodeEvaluator.a(var1);
   }

   public void b(float var1) {
      this.bOM = var1;
   }

   public void a(double var1) {
      this.d = var1;
   }

   public boolean b(BlockPosition var1) {
      if (!this.m && this.c != null && !this.c.c() && this.c.e() != 0) {
         PathPoint var2 = this.c.d();
         Vec3D var3 = new Vec3D((var2.a + this.mob.dP()) / 2.0, (var2.b + this.mob.dR()) / 2.0, (var2.c + this.mob.dV()) / 2.0);
         return var1.a(var3, this.c.e() - this.c.f());
      } else {
         return false;
      }
   }

   private boolean e(Vec3D var1) {
      if (this.c.f() + 1 >= this.c.e()) {
         return false;
      } else {
         Vec3D var2 = Vec3D.c(this.c.g());
         if (!var1.a(var2, 2.0)) {
            return false;
         } else if (this.a(var1, this.c.a(this.mob))) {
            return true;
         } else {
            Vec3D var3 = Vec3D.c(this.c.d(this.c.f() + 1));
            Vec3D var4 = var2.d(var1);
            Vec3D var5 = var3.d(var1);
            double var6 = var4.h();
            double var8 = var5.h();
            boolean var10 = var8 < var6;
            boolean var11 = var6 < 0.5;
            if (!var10 && !var11) {
               return false;
            } else {
               Vec3D var12 = var4.d();
               Vec3D var13 = var5.d();
               return var13.b(var12) < 0.0;
            }
         }
      }
   }

   public void n() {
      this.c = null;
   }

   public PathEntity supercreatePath(BlockPosition var1, int var2) {
      return this.a(ImmutableSet.of(var1), 8, false, var2);
   }

   protected void supertrimPath() {
      if (this.c != null) {
         for (int var1 = 0; var1 < this.c.e(); var1++) {
            PathPoint var2 = this.c.a(var1);
            PathPoint var3 = var1 + 1 < this.c.e() ? this.c.a(var1 + 1) : null;
            IBlockData var4 = this.b.a_(new BlockPosition(var2.a, var2.b, var2.c));
            if (var4.a(TagsBlock.by)) {
               this.c.a(var1, var2.a(var2.a, var2.b + 1, var2.c));
               if (var3 != null && var2.b >= var3.b) {
                  this.c.a(var1 + 1, var2.a(var3.a, var2.b + 1, var3.c));
               }
            }
         }
      }
   }

   public void d() {
      this.e++;
      if (this.m) {
         this.i();
      }

      if (!this.l()) {
         if (this.a()) {
            this.k();
         } else if (this.c != null && !this.c.c()) {
            Vec3D var1 = this.b();
            Vec3D var2 = this.c.a(this.mob);
            if (var1.h > var2.h && !this.mob.aV() && MathHelper.c(var1.g) == MathHelper.c(var2.g) && MathHelper.c(var1.i) == MathHelper.c(var2.i)) {
               this.c.a();
            }
         }

         if (!this.l()) {
            Vec3D var3 = this.c.a(this.mob);
            this.mvmt.getMoveControl().a(var3.g, this.a(var3), var3.i, this.d);
         }
      }
   }

   private void th() {
      this.tg();
      this.n();
   }

   protected void e() {
      this.supertrimPath();
      if (this.bOJ) {
         if (this.b.k(BlockPosition.a(this.mob.dP(), this.mob.dR() + 0.5, this.mob.dV()))) {
            return;
         }

         for (int var1 = 0; var1 < this.c.e(); var1++) {
            PathPoint var2 = this.c.a(var1);
            if (this.b.k(new BlockPosition(var2.a, var2.b, var2.c))) {
               this.c.b(var1);
               return;
            }
         }
      }
   }
}
