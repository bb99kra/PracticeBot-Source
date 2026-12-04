package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.cubemob.Slime;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.Vec3;

public class nk extends PathNavigation {
   private boolean bOJ;
   private boolean bSC;
   private final AttributeInstance bWL;
   protected boolean hasDelayedRecomputation;
   private boolean bOL;
   protected int lastStuckCheck;
   protected Vec3 lastStuckCheckPos = Vec3.ZERO;
   protected long lastTimeoutCheck;
   protected float maxDistanceToWaypoint = 0.5F;
   private float bOM = 1.0F;
   private final LivingEntity bWM;
   private final nr mvmt;
   protected nl nodeEvaluator;
   protected Path path;
   private final no bWN;
   private int bOO;
   private float bSF = 16.0F;
   protected double speedModifier;
   private BlockPos bSG;
   protected int tick;
   protected long timeLastRecompute;
   protected Vec3i timeoutCachedNode = Vec3i.ZERO;
   protected double timeoutLimit;
   protected long timeoutTimer;

   public nk(LivingEntity var1, Level var2) {
      super(new Slime(EntityTypes.SLIME, var2), var2);
      this.bWM = var1;
      this.mvmt = nr.from(var1);
      this.bWL = var1.getAttribute(Attributes.FOLLOW_RANGE);
      this.nodeEvaluator = new nl();
      this.nodeEvaluator.setCanPassDoors(true);
      this.bWN = new no(this.nodeEvaluator, gw.MINECRAFT_PATHFINDER_MAXIMUM_VISITED_NODES.asInt());
   }

   public boolean canCutCorner(PathType var1) {
      return var1 != PathType.FIRE_IN_NEIGHBOR && var1 != PathType.DAMAGING_IN_NEIGHBOR && var1 != PathType.WALKABLE_DOOR;
   }

   public boolean canFloat() {
      return this.nodeEvaluator.canFloat();
   }

   protected boolean canMoveDirectly(Vec3 var1, Vec3 var2) {
      return false;
   }

   public boolean canNavigateGround() {
      return true;
   }

   public boolean canOpenDoors() {
      return this.nodeEvaluator.canPassDoors();
   }

   public boolean canPassDoors() {
      return this.nodeEvaluator.canPassDoors();
   }

   protected boolean canUpdatePath() {
      return this.bWM.onGround() || this.bWM.isInLiquid() || this.bWM.isPassenger();
   }

   public Path createPath(BlockPos var1, int var2) {
      LevelChunk var3 = this.level.getChunkSource().getChunkNow(SectionPos.blockToSectionCoord(var1.getX()), SectionPos.blockToSectionCoord(var1.getZ()));
      if (var3 == null) {
         return null;
      } else {
         if (!this.bSC) {
            var1 = this.b(var3, var1, var2);
         }

         return this.supercreatePath(var1, var2);
      }
   }

   public Path createPath(BlockPos var1, int var2, int var3) {
      return this.createPath(ImmutableSet.of(var1), 8, false, var2, var3);
   }

   public Path createPath(Entity var1, int var2) {
      return this.createPath(var1.blockPosition(), var2);
   }

   protected Path createPath(Set<BlockPos> var1, Entity var2, int var3, boolean var4, int var5, float var6) {
      if (var1.isEmpty()) {
         return null;
      } else if (this.bWM.getY() < this.level.getMinY()) {
         return null;
      } else if (!this.canUpdatePath()) {
         return null;
      } else if (this.path != null && !this.path.isDone() && var1.contains(this.bSG)) {
         return this.path;
      } else {
         boolean var7 = false;

         for (BlockPos var9 : var1) {
            if (!this.bWM.level().getWorldBorder().isWithinBounds(var9)) {
               if (!var7) {
                  var7 = true;
                  var1 = new HashSet((Collection)var1);
               }

               var1.remove(var9);
               if (var1.isEmpty()) {
                  return null;
               }
            }
         }

         ProfilerFiller var10 = Profiler.get();
         var10.push(bWO);
         BlockPos var14 = var4 ? this.bWM.blockPosition().above() : this.bWM.blockPosition();
         int var11 = (int)(var6 + var3);
         PathNavigationRegion var12 = new PathNavigationRegion(this.level, var14.offset(-var11, -var11, -var11), var14.offset(var11, var11, var11));
         Path var13 = this.bWN.findPath(var12, this.bWM, (Set<BlockPos>)var1, var6, var5, this.bOM);
         var10.pop();
         if (var13 != null && var13.getTarget() != null) {
            this.bSG = var13.getTarget();
            this.bOO = var5;
            this.tg();
         }

         return var13;
      }
   }

   public Path createPath(Set<BlockPos> var1, int var2) {
      return this.createPath(var1, 8, false, var2);
   }

   protected Path createPath(Set<BlockPos> var1, int var2, boolean var3, int var4) {
      return this.createPath(var1, var2, var3, var4, (float)this.bWL.getValue());
   }

   protected Path createPath(Set<BlockPos> var1, int var2, boolean var3, int var4, float var5) {
      if (var1.isEmpty() || this.bWM.getY() < this.level.getMinY() || !this.canUpdatePath()) {
         return null;
      } else if (this.path != null && !this.path.isDone() && var1.contains(this.bSG)) {
         return this.path;
      } else {
         BlockPos var6 = var3 ? this.bWM.blockPosition().above() : this.bWM.blockPosition();
         int var7 = (int)(var5 + var2);
         PathNavigationRegion var8 = new PathNavigationRegion(this.level, var6.offset(-var7, -var7, -var7), var6.offset(var7, var7, var7));
         Path var9 = this.bWN.findPath(var8, this.bWM, var1, var5, var4, this.bOM);
         if (var9 != null && var9.getTarget() != null) {
            this.bSG = var9.getTarget();
            this.bOO = var4;
            this.tg();
         }

         return var9;
      }
   }

   public Path createPath(Stream<BlockPos> var1, int var2) {
      return this.createPath(var1.collect(Collectors.toSet()), 8, false, var2);
   }

   protected PathFinder createPathFinder(int var1) {
      return new PathFinder(this.nodeEvaluator, var1);
   }

   protected void doStuckDetection(Vec3 var1) {
      if (this.tick - this.lastStuckCheck > 100) {
         float var2 = this.bWM.getSpeed() >= 1.0F ? this.bWM.getSpeed() : this.bWM.getSpeed() * this.bWM.getSpeed();
         float var3 = var2 * 100.0F * 0.25F;
         if (var1.distanceToSqr(this.lastStuckCheckPos) < var3 * var3) {
            this.bOL = true;
            this.stop();
         } else {
            this.bOL = false;
         }

         this.lastStuckCheck = this.tick;
         this.lastStuckCheckPos = var1;
      }

      if (this.path != null && !this.path.isDone()) {
         BlockPos var7 = this.path.getNextNodePos();
         long var8 = this.level.getGameTime();
         if (var7.equals(this.timeoutCachedNode)) {
            this.timeoutTimer = this.timeoutTimer + (var8 - this.lastTimeoutCheck);
         } else {
            this.timeoutCachedNode = var7;
            double var5 = var1.distanceTo(Vec3.atBottomCenterOf(this.timeoutCachedNode));
            this.timeoutLimit = this.bWM.getSpeed() > 0.0F ? var5 / this.bWM.getSpeed() * 20.0 : 0.0;
         }

         if (this.timeoutLimit > 0.0 && this.timeoutTimer > this.timeoutLimit * 3.0) {
            this.th();
         }

         this.lastTimeoutCheck = var8;
      }
   }

   final BlockPos b(LevelChunk var1, BlockPos var2, int var3) {
      if (var1.getBlockState((BlockPos)var2).isAir()) {
         MutableBlockPos var4 = var2.mutable().move(Direction.DOWN);

         while (var4.getY() >= this.level.getMinY() && var1.getBlockState(var4).isAir()) {
            var4.move(Direction.DOWN);
         }

         if (var4.getY() >= this.level.getMinY()) {
            return var4.above();
         }

         var4.setY(var2.getY() + 1);

         while (var4.getY() <= this.level.getMaxY() && var1.getBlockState(var4).isAir()) {
            var4.move(Direction.UP);
         }

         var2 = var4;
      }

      if (!var1.getBlockState((BlockPos)var2).isSolid()) {
         return (BlockPos)var2;
      } else {
         MutableBlockPos var5 = var2.mutable().move(Direction.UP);

         while (var5.getY() <= this.level.getMaxY() && var1.getBlockState(var5).isSolid()) {
            var5.move(Direction.UP);
         }

         return var5.immutable();
      }
   }

   protected void followThePath() {
      Vec3 var1 = this.getTempMobPos();
      this.maxDistanceToWaypoint = this.bWM.getBbWidth() > 0.75F ? this.bWM.getBbWidth() / 2.0F : 0.75F - this.bWM.getBbWidth() / 2.0F;
      BlockPos var2 = this.path.getNextNodePos();
      double var3 = Math.abs(this.bWM.getX() - (var2.getX() + 0.5));
      double var5 = Math.abs(this.bWM.getY() - var2.getY());
      double var7 = Math.abs(this.bWM.getZ() - (var2.getZ() + 0.5));
      boolean var9 = var3 < this.maxDistanceToWaypoint && var7 < this.maxDistanceToWaypoint && var5 < 1.0;
      if (var9 || this.canCutCorner(this.path.getNextNode().type) && this.b(var1)) {
         this.path.advance();
      }

      this.doStuckDetection(var1);
   }

   protected double getGroundY(Vec3 var1) {
      BlockPos var2 = BlockPos.containing(var1);
      return this.level.getBlockState(var2.below()).isAir() ? var1.y : WalkNodeEvaluator.getFloorLevel(this.level, var2);
   }

   public float getMaxDistanceToWaypoint() {
      return this.maxDistanceToWaypoint;
   }

   private float tn() {
      return Math.max((float)this.bWM.getAttributeValue(Attributes.FOLLOW_RANGE), this.bSF);
   }

   public NodeEvaluator getNodeEvaluator() {
      return this.nodeEvaluator;
   }

   public Path getPath() {
      return this.path;
   }

   public Path getPathEntity() {
      return this.path;
   }

   private int tf() {
      if (this.bWM.isInWater() && this.canFloat()) {
         int var1 = this.bWM.getBlockY();
         BlockState var2 = this.level.getBlockState(BlockPos.containing(this.bWM.getX(), var1, this.bWM.getZ()));
         int var3 = 0;

         while (var2.is(Blocks.WATER)) {
            var2 = this.level.getBlockState(BlockPos.containing(this.bWM.getX(), ++var1, this.bWM.getZ()));
            if (++var3 > 16) {
               return this.bWM.getBlockY();
            }
         }

         return var1;
      } else {
         return Mth.floor(this.bWM.getY() + 0.5);
      }
   }

   public BlockPos getTargetPos() {
      return this.bSG;
   }

   protected Vec3 getTempMobPos() {
      return new Vec3(this.bWM.getX(), this.tf(), this.bWM.getZ());
   }

   protected boolean hasValidPathType(PathType var1) {
      if (var1 == PathType.WATER) {
         return false;
      } else {
         return var1 == PathType.LAVA ? false : var1 != PathType.OPEN;
      }
   }

   public boolean isDone() {
      return this.path == null || this.path.isDone();
   }

   public boolean isInProgress() {
      return !this.isDone();
   }

   public boolean isStableDestination(BlockPos var1) {
      BlockPos var2 = var1.below();
      return this.level.getBlockState(var2).isSolidRender();
   }

   public boolean isStuck() {
      return this.bOL;
   }

   public boolean moveTo(double var1, double var3, double var5, double var7) {
      return this.moveTo(this.createPath(BlockPos.containing(var1, var3, var5), 1), var7);
   }

   public boolean moveTo(Entity var1, double var2) {
      Path var4 = this.createPath(var1, 1);
      return var4 != null && this.moveTo(var4, var2);
   }

   public boolean moveTo(Path var1, double var2) {
      if (var1 == null) {
         this.path = null;
         return false;
      } else {
         if (!var1.sameAs(this.path)) {
            this.path = var1;
         }

         if (this.isDone()) {
            return false;
         } else {
            this.trimPath();
            if (this.path.getNodeCount() <= 0) {
               return false;
            } else {
               this.speedModifier = var2;
               Vec3 var4 = this.getTempMobPos();
               this.lastStuckCheck = this.tick;
               this.lastStuckCheckPos = var4;
               return true;
            }
         }
      }
   }

   public void recomputePath() {
      if (this.level.getGameTime() - this.timeLastRecompute <= 20L || !this.canUpdatePath()) {
         this.hasDelayedRecomputation = true;
      } else if (this.bSG != null) {
         this.path = null;
         this.path = this.createPath(this.bSG, this.bOO);
         this.timeLastRecompute = this.level.getGameTime();
         this.hasDelayedRecomputation = false;
      }
   }

   public void resetMaxVisitedNodesMultiplier() {
      this.bOM = 1.0F;
   }

   private void tg() {
      this.timeoutCachedNode = Vec3i.ZERO;
      this.timeoutTimer = 0L;
      this.timeoutLimit = 0.0;
      this.bOL = false;
   }

   public void setAvoidSun(boolean var1) {
      this.bOJ = var1;
   }

   public void setCanFloat(boolean var1) {
      this.nodeEvaluator.setCanFloat(var1);
   }

   public void setCanOpenDoors(boolean var1) {
      this.nodeEvaluator.setCanOpenDoors(var1);
   }

   public void setCanPassDoors(boolean var1) {
      this.nodeEvaluator.setCanPassDoors(var1);
   }

   public void setMaxVisitedNodesMultiplier(float var1) {
      this.bOM = var1;
   }

   public void setRequiredPathLength(float var1) {
      this.bSF = var1;
      this.updatePathfinderMaxVisitedNodes();
   }

   public void setSpeedModifier(double var1) {
      this.speedModifier = var1;
   }

   public boolean shouldRecomputePath(BlockPos var1) {
      if (this.hasDelayedRecomputation) {
         return false;
      } else if (this.path != null && !this.path.isDone() && this.path.getNodeCount() != 0) {
         Node var2 = this.path.getEndNode();
         Vec3 var3 = new Vec3((var2.x + this.bWM.getX()) / 2.0, (var2.y + this.bWM.getY()) / 2.0, (var2.z + this.bWM.getZ()) / 2.0);
         return var1.closerToCenterThan(var3, this.path.getNodeCount() - this.path.getNextNodeIndex());
      } else {
         return false;
      }
   }

   private boolean b(Vec3 var1) {
      if (this.path.getNextNodeIndex() + 1 >= this.path.getNodeCount()) {
         return false;
      } else {
         Vec3 var2 = Vec3.atBottomCenterOf(this.path.getNextNodePos());
         if (!var1.closerThan(var2, 2.0)) {
            return false;
         } else if (this.canMoveDirectly(var1, this.path.getNextEntityPos(this.bWM))) {
            return true;
         } else {
            Vec3 var3 = Vec3.atBottomCenterOf(this.path.getNodePos(this.path.getNextNodeIndex() + 1));
            Vec3 var4 = var2.subtract(var1);
            Vec3 var5 = var3.subtract(var1);
            double var6 = var4.lengthSqr();
            double var8 = var5.lengthSqr();
            boolean var10 = var8 < var6;
            boolean var11 = var6 < 0.5;
            if (!var10 && !var11) {
               return false;
            } else {
               Vec3 var12 = var4.normalize();
               Vec3 var13 = var5.normalize();
               return var13.dot(var12) < 0.0;
            }
         }
      }
   }

   public void stop() {
      this.path = null;
   }

   public Path supercreatePath(BlockPos var1, int var2) {
      return this.createPath(ImmutableSet.of(var1), 8, false, var2);
   }

   protected void supertrimPath() {
      if (this.path != null) {
         for (int var1 = 0; var1 < this.path.getNodeCount(); var1++) {
            Node var2 = this.path.getNode(var1);
            Node var3 = var1 + 1 < this.path.getNodeCount() ? this.path.getNode(var1 + 1) : null;
            BlockState var4 = this.level.getBlockState(new BlockPos(var2.x, var2.y, var2.z));
            if (var4.is(BlockTags.CAULDRONS)) {
               this.path.replaceNode(var1, var2.cloneAndMove(var2.x, var2.y + 1, var2.z));
               if (var3 != null && var2.y >= var3.y) {
                  this.path.replaceNode(var1 + 1, var2.cloneAndMove(var3.x, var2.y + 1, var3.z));
               }
            }
         }
      }
   }

   public void tick() {
      this.tick++;
      if (this.hasDelayedRecomputation) {
         this.recomputePath();
      }

      if (!this.isDone()) {
         if (this.canUpdatePath()) {
            this.followThePath();
         } else if (this.path != null && !this.path.isDone()) {
            Vec3 var1 = this.getTempMobPos();
            Vec3 var2 = this.path.getNextEntityPos(this.bWM);
            if (var1.y > var2.y && !this.bWM.onGround() && Mth.floor(var1.x) == Mth.floor(var2.x) && Mth.floor(var1.z) == Mth.floor(var2.z)) {
               this.path.advance();
            }
         }

         if (!this.isDone()) {
            Vec3 var3 = this.path.getNextEntityPos(this.bWM);
            this.mvmt.getMoveControl().setWantedPosition(var3.x, this.getGroundY(var3), var3.z, this.speedModifier);
         }
      }
   }

   private void th() {
      this.tg();
      this.stop();
   }

   protected void trimPath() {
      this.supertrimPath();
      if (this.bOJ) {
         if (this.level.canSeeSky(BlockPos.containing(this.bWM.getX(), this.bWM.getY() + 0.5, this.bWM.getZ()))) {
            return;
         }

         for (int var1 = 0; var1 < this.path.getNodeCount(); var1++) {
            Node var2 = this.path.getNode(var1);
            if (this.level.canSeeSky(new BlockPos(var2.x, var2.y, var2.z))) {
               this.path.truncateNodes(var1);
               return;
            }
         }
      }
   }

   public void updatePathfinderMaxVisitedNodes() {
      int var1 = Mth.floor(this.tn() * 16.0F);
      this.bWN.setMaxVisitedNodes(var1);
   }
}
