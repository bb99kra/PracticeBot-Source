package com.sheldera.practicebot.x;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.BlockPosition;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.pathfinder.PathDestination;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfinderAbstract;
import net.minecraft.world.level.pathfinder.PathfindingContext;

public abstract class lM extends PathfinderAbstract {
   protected boolean j;
   protected boolean i;
   protected boolean h;
   protected boolean k;
   protected PathfindingContext b;
   protected int g;
   protected int f;
   protected int e;
   protected EntityLiving mob;
   protected lQ mvmt;
   protected final Int2ObjectMap d = new Int2ObjectOpenHashMap();

   public boolean f() {
      return this.j;
   }

   public boolean e() {
      return this.i;
   }

   public boolean d() {
      return this.h;
   }

   public boolean g() {
      return this.k;
   }

   public void b() {
      this.b = null;
      this.mob = null;
      this.mvmt = null;
   }

   protected PathPoint b(BlockPosition var1) {
      return this.c(var1.u(), var1.v(), var1.w());
   }

   protected PathPoint c(int var1, int var2, int var3) {
      return (PathPoint)this.d.computeIfAbsent(PathPoint.b(var1, var2, var3), var3x -> new PathPoint(var1, var2, var3));
   }

   public PathType a(EntityInsentient var1, BlockPosition var2) {
      return this.a(new PathfindingContext(var1.ao(), var1), var2.u(), var2.v(), var2.w());
   }

   protected PathDestination b(double var1, double var3, double var5) {
      return new PathDestination(this.c(MathHelper.c(var1), MathHelper.c(var3), MathHelper.c(var5)));
   }

   public void prepare(ChunkCache var1, EntityLiving var2) {
      this.mob = var2;
      this.mvmt = lQ.from(var2);
      this.b = new lO(var1, var2);
      this.d.clear();
      this.e = MathHelper.b(var2.dF() + 1.0F);
      this.f = MathHelper.b(var2.dG() + 1.0F);
      this.g = MathHelper.b(var2.dF() + 1.0F);
   }

   public void a(ChunkCache var1, EntityInsentient var2) {
      this.b = new PathfindingContext(var1, var2);
      this.mob = var2;
      this.d.clear();
      this.e = MathHelper.b(var2.dF() + 1.0F);
      this.f = MathHelper.b(var2.dG() + 1.0F);
      this.g = MathHelper.b(var2.dF() + 1.0F);
   }

   public void c(boolean var1) {
      this.j = var1;
   }

   public void b(boolean var1) {
      this.i = var1;
   }

   public void a(boolean var1) {
      this.h = var1;
   }

   public void d(boolean var1) {
      this.k = var1;
   }
}
