package com.sheldera.practicebot.x;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.level.pathfinder.Target;

public abstract class mz extends NodeEvaluator {
   protected boolean canFloat;
   protected boolean canOpenDoors;
   protected boolean canPassDoors;
   protected boolean canWalkOverFences;
   protected PathfindingContext currentContext;
   protected int entityDepth;
   protected int entityHeight;
   protected int entityWidth;
   protected LivingEntity mob;
   protected mD mvmt;
   protected final Int2ObjectMap nodes = new Int2ObjectOpenHashMap();

   public boolean canFloat() {
      return this.canFloat;
   }

   public boolean canOpenDoors() {
      return this.canOpenDoors;
   }

   public boolean canPassDoors() {
      return this.canPassDoors;
   }

   public boolean canWalkOverFences() {
      return this.canWalkOverFences;
   }

   public void done() {
      this.currentContext = null;
      this.mob = null;
      this.mvmt = null;
   }

   protected Node getNode(BlockPos var1) {
      return this.getNode(var1.getX(), var1.getY(), var1.getZ());
   }

   protected Node getNode(int var1, int var2, int var3) {
      return (Node)this.nodes.computeIfAbsent(Node.createHash(var1, var2, var3), var3x -> new Node(var1, var2, var3));
   }

   public PathType getPathType(Mob var1, BlockPos var2) {
      return this.getPathType(new PathfindingContext(var1.level(), var1), var2.getX(), var2.getY(), var2.getZ());
   }

   protected Target getTargetNodeAt(double var1, double var3, double var5) {
      return new Target(this.getNode(Mth.floor(var1), Mth.floor(var3), Mth.floor(var5)));
   }

   public void prepare(PathNavigationRegion var1, LivingEntity var2) {
      this.mob = var2;
      this.mvmt = mD.from(var2);
      this.currentContext = new mB(var1, var2);
      this.nodes.clear();
      this.entityWidth = Mth.floor(var2.getBbWidth() + 1.0F);
      this.entityHeight = Mth.floor(var2.getBbHeight() + 1.0F);
      this.entityDepth = Mth.floor(var2.getBbWidth() + 1.0F);
   }

   public void prepare(PathNavigationRegion var1, Mob var2) {
      this.currentContext = new PathfindingContext(var1, var2);
      this.mob = var2;
      this.nodes.clear();
      this.entityWidth = Mth.floor(var2.getBbWidth() + 1.0F);
      this.entityHeight = Mth.floor(var2.getBbHeight() + 1.0F);
      this.entityDepth = Mth.floor(var2.getBbWidth() + 1.0F);
   }

   public void setCanFloat(boolean var1) {
      this.canFloat = var1;
   }

   public void setCanOpenDoors(boolean var1) {
      this.canOpenDoors = var1;
   }

   public void setCanPassDoors(boolean var1) {
      this.canPassDoors = var1;
   }

   public void setCanWalkOverFences(boolean var1) {
      this.canWalkOverFences = var1;
   }
}
