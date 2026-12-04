/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.core.SectionPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.util.Mth
 *  net.minecraft.util.profiling.Profiler
 *  net.minecraft.util.profiling.ProfilerFiller
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.attributes.AttributeInstance
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  net.minecraft.world.entity.monster.cubemob.Slime
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.PathNavigationRegion
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.chunk.LevelChunk
 *  net.minecraft.world.level.pathfinder.Node
 *  net.minecraft.world.level.pathfinder.NodeEvaluator
 *  net.minecraft.world.level.pathfinder.Path
 *  net.minecraft.world.level.pathfinder.PathFinder
 *  net.minecraft.world.level.pathfinder.PathType
 *  net.minecraft.world.level.pathfinder.WalkNodeEvaluator
 *  net.minecraft.world.phys.Vec3
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableSet;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nl;
import com.sheldera.practicebot.x.no;
import com.sheldera.practicebot.x.nr;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Vec3i;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.cubemob.Slime;
import net.minecraft.world.level.BlockGetter;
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

public class nk
extends PathNavigation {
    private boolean bOJ;
    private boolean bSC;
    private final AttributeInstance bWL;
    protected boolean hasDelayedRecomputation;
    private boolean bOL;
    protected int lastStuckCheck;
    protected Vec3 lastStuckCheckPos = Vec3.ZERO;
    protected long lastTimeoutCheck;
    protected float maxDistanceToWaypoint = 0.5f;
    private float bOM = 1.0f;
    private final LivingEntity bWM;
    private final nr mvmt;
    protected nl nodeEvaluator;
    protected Path path;
    private final no bWN;
    private int bOO;
    private float bSF = 16.0f;
    protected double speedModifier;
    private BlockPos bSG;
    protected int tick;
    protected long timeLastRecompute;
    protected Vec3i timeoutCachedNode = Vec3i.ZERO;
    protected double timeoutLimit;
    protected long timeoutTimer;
    private static final /* synthetic */ String bWO;

    public nk(LivingEntity livingEntity, Level level) {
        super((Mob)new Slime(EntityTypes.SLIME, level), level);
        this.bWM = livingEntity;
        this.mvmt = nr.from((Entity)livingEntity);
        this.bWL = livingEntity.getAttribute(Attributes.FOLLOW_RANGE);
        this.nodeEvaluator = new nl();
        this.nodeEvaluator.setCanPassDoors(true);
        this.bWN = new no(this.nodeEvaluator, gw.MINECRAFT_PATHFINDER_MAXIMUM_VISITED_NODES.asInt());
    }

    public boolean canCutCorner(PathType pathType) {
        return pathType != PathType.FIRE_IN_NEIGHBOR && pathType != PathType.DAMAGING_IN_NEIGHBOR && pathType != PathType.WALKABLE_DOOR;
    }

    public boolean canFloat() {
        return this.nodeEvaluator.canFloat();
    }

    protected boolean canMoveDirectly(Vec3 vec3, Vec3 vec32) {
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

    public Path createPath(BlockPos blockPos, int n2) {
        LevelChunk levelChunk = this.level.getChunkSource().getChunkNow(SectionPos.blockToSectionCoord((int)blockPos.getX()), SectionPos.blockToSectionCoord((int)blockPos.getZ()));
        if (levelChunk == null) {
            return null;
        }
        if (!this.bSC) {
            blockPos = this.b(levelChunk, blockPos, n2);
        }
        return this.supercreatePath(blockPos, n2);
    }

    public Path createPath(BlockPos blockPos, int n2, int n3) {
        return this.createPath((Set<BlockPos>)ImmutableSet.of((Object)blockPos), 8, false, n2, n3);
    }

    public Path createPath(Entity entity, int n2) {
        return this.createPath(entity.blockPosition(), n2);
    }

    protected Path createPath(Set<BlockPos> set, Entity entity, int n2, boolean bl2, int n3, float f2) {
        if (set.isEmpty()) {
            return null;
        }
        if (this.bWM.getY() < (double)this.level.getMinY()) {
            return null;
        }
        if (!this.canUpdatePath()) {
            return null;
        }
        if (this.path != null && !this.path.isDone() && set.contains(this.bSG)) {
            return this.path;
        }
        boolean bl3 = false;
        Iterator<BlockPos> iterator = set.iterator();
        while (true) {
            BlockPos blockPos;
            if (!iterator.hasNext()) {
                ProfilerFiller profilerFiller = Profiler.get();
                profilerFiller.push(bWO);
                blockPos = bl2 ? this.bWM.blockPosition().above() : this.bWM.blockPosition();
                int n4 = (int)(f2 + (float)n2);
                PathNavigationRegion pathNavigationRegion = new PathNavigationRegion(this.level, blockPos.offset(-n4, -n4, -n4), blockPos.offset(n4, n4, n4));
                Path path = this.bWN.findPath(pathNavigationRegion, this.bWM, set, f2, n3, this.bOM);
                profilerFiller.pop();
                if (path != null && path.getTarget() != null) {
                    this.bSG = path.getTarget();
                    this.bOO = n3;
                    this.tg();
                }
                return path;
            }
            blockPos = iterator.next();
            if (this.bWM.level().getWorldBorder().isWithinBounds(blockPos)) continue;
            if (!bl3) {
                bl3 = true;
                set = new HashSet<BlockPos>(set);
            }
            set.remove(blockPos);
            if (set.isEmpty()) break;
        }
        return null;
    }

    public Path createPath(Set<BlockPos> set, int n2) {
        return this.createPath(set, 8, false, n2);
    }

    protected Path createPath(Set<BlockPos> set, int n2, boolean bl2, int n3) {
        return this.createPath(set, n2, bl2, n3, (float)this.bWL.getValue());
    }

    protected Path createPath(Set<BlockPos> set, int n2, boolean bl2, int n3, float f2) {
        int n4;
        if (set.isEmpty() || this.bWM.getY() < (double)this.level.getMinY() || !this.canUpdatePath()) {
            return null;
        }
        if (this.path != null && !this.path.isDone() && set.contains(this.bSG)) {
            return this.path;
        }
        BlockPos blockPos = bl2 ? this.bWM.blockPosition().above() : this.bWM.blockPosition();
        PathNavigationRegion pathNavigationRegion = new PathNavigationRegion(this.level, blockPos.offset(-(n4 = (int)(f2 + (float)n2)), -n4, -n4), blockPos.offset(n4, n4, n4));
        Path path = this.bWN.findPath(pathNavigationRegion, this.bWM, set, f2, n3, this.bOM);
        if (path != null && path.getTarget() != null) {
            this.bSG = path.getTarget();
            this.bOO = n3;
            this.tg();
        }
        return path;
    }

    public Path createPath(Stream<BlockPos> stream, int n2) {
        return this.createPath(stream.collect(Collectors.toSet()), 8, false, n2);
    }

    protected PathFinder createPathFinder(int n2) {
        return new PathFinder((NodeEvaluator)this.nodeEvaluator, n2);
    }

    protected void doStuckDetection(Vec3 vec3) {
        if (this.tick - this.lastStuckCheck > 100) {
            float f2 = this.bWM.getSpeed() >= 1.0f ? this.bWM.getSpeed() : this.bWM.getSpeed() * this.bWM.getSpeed();
            float f3 = f2 * 100.0f * 0.25f;
            if (vec3.distanceToSqr(this.lastStuckCheckPos) < (double)(f3 * f3)) {
                this.bOL = true;
                this.stop();
            } else {
                this.bOL = false;
            }
            this.lastStuckCheck = this.tick;
            this.lastStuckCheckPos = vec3;
        }
        if (this.path != null && !this.path.isDone()) {
            BlockPos blockPos = this.path.getNextNodePos();
            long l2 = this.level.getGameTime();
            if (blockPos.equals((Object)this.timeoutCachedNode)) {
                this.timeoutTimer += l2 - this.lastTimeoutCheck;
            } else {
                this.timeoutCachedNode = blockPos;
                double d2 = vec3.distanceTo(Vec3.atBottomCenterOf((Vec3i)this.timeoutCachedNode));
                double d3 = this.timeoutLimit = this.bWM.getSpeed() > 0.0f ? d2 / (double)this.bWM.getSpeed() * 20.0 : 0.0;
            }
            if (this.timeoutLimit > 0.0 && (double)this.timeoutTimer > this.timeoutLimit * 3.0) {
                this.th();
            }
            this.lastTimeoutCheck = l2;
        }
    }

    final BlockPos b(LevelChunk levelChunk, BlockPos blockPos, int n2) {
        BlockPos.MutableBlockPos mutableBlockPos;
        if (levelChunk.getBlockState(blockPos).isAir()) {
            mutableBlockPos = blockPos.mutable().move(Direction.DOWN);
            while (mutableBlockPos.getY() >= this.level.getMinY() && levelChunk.getBlockState((BlockPos)mutableBlockPos).isAir()) {
                mutableBlockPos.move(Direction.DOWN);
            }
            if (mutableBlockPos.getY() >= this.level.getMinY()) {
                return mutableBlockPos.above();
            }
            mutableBlockPos.setY(blockPos.getY() + 1);
            while (mutableBlockPos.getY() <= this.level.getMaxY() && levelChunk.getBlockState((BlockPos)mutableBlockPos).isAir()) {
                mutableBlockPos.move(Direction.UP);
            }
            blockPos = mutableBlockPos;
        }
        if (!levelChunk.getBlockState(blockPos).isSolid()) {
            return blockPos;
        }
        mutableBlockPos = blockPos.mutable().move(Direction.UP);
        while (mutableBlockPos.getY() <= this.level.getMaxY() && levelChunk.getBlockState((BlockPos)mutableBlockPos).isSolid()) {
            mutableBlockPos.move(Direction.UP);
        }
        return mutableBlockPos.immutable();
    }

    protected void followThePath() {
        boolean bl2;
        Vec3 vec3 = this.getTempMobPos();
        this.maxDistanceToWaypoint = this.bWM.getBbWidth() > 0.75f ? this.bWM.getBbWidth() / 2.0f : 0.75f - this.bWM.getBbWidth() / 2.0f;
        BlockPos blockPos = this.path.getNextNodePos();
        double d2 = Math.abs(this.bWM.getX() - ((double)blockPos.getX() + 0.5));
        double d3 = Math.abs(this.bWM.getY() - (double)blockPos.getY());
        double d4 = Math.abs(this.bWM.getZ() - ((double)blockPos.getZ() + 0.5));
        boolean bl3 = bl2 = d2 < (double)this.maxDistanceToWaypoint && d4 < (double)this.maxDistanceToWaypoint && d3 < 1.0;
        if (bl2 || this.canCutCorner(this.path.getNextNode().type) && this.b(vec3)) {
            this.path.advance();
        }
        this.doStuckDetection(vec3);
    }

    protected double getGroundY(Vec3 vec3) {
        BlockPos blockPos = BlockPos.containing((Position)vec3);
        return this.level.getBlockState(blockPos.below()).isAir() ? vec3.y : WalkNodeEvaluator.getFloorLevel((BlockGetter)this.level, (BlockPos)blockPos);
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
            int n2 = this.bWM.getBlockY();
            BlockState blockState = this.level.getBlockState(BlockPos.containing((double)this.bWM.getX(), (double)n2, (double)this.bWM.getZ()));
            int n3 = 0;
            do {
                if (!blockState.is((Object)Blocks.WATER)) {
                    return n2;
                }
                blockState = this.level.getBlockState(BlockPos.containing((double)this.bWM.getX(), (double)(++n2), (double)this.bWM.getZ()));
            } while (++n3 <= 16);
            return this.bWM.getBlockY();
        }
        return Mth.floor((double)(this.bWM.getY() + 0.5));
    }

    public BlockPos getTargetPos() {
        return this.bSG;
    }

    protected Vec3 getTempMobPos() {
        return new Vec3(this.bWM.getX(), (double)this.tf(), this.bWM.getZ());
    }

    protected boolean hasValidPathType(PathType pathType) {
        if (pathType == PathType.WATER) {
            return false;
        }
        if (pathType == PathType.LAVA) {
            return false;
        }
        return pathType != PathType.OPEN;
    }

    public boolean isDone() {
        return this.path == null || this.path.isDone();
    }

    public boolean isInProgress() {
        return !this.isDone();
    }

    public boolean isStableDestination(BlockPos blockPos) {
        BlockPos blockPos2 = blockPos.below();
        return this.level.getBlockState(blockPos2).isSolidRender();
    }

    public boolean isStuck() {
        return this.bOL;
    }

    public boolean moveTo(double d2, double d3, double d4, double d5) {
        return this.moveTo(this.createPath(BlockPos.containing((double)d2, (double)d3, (double)d4), 1), d5);
    }

    public boolean moveTo(Entity entity, double d2) {
        Path path = this.createPath(entity, 1);
        return path != null && this.moveTo(path, d2);
    }

    public boolean moveTo(Path path, double d2) {
        if (path == null) {
            this.path = null;
            return false;
        }
        if (!path.sameAs(this.path)) {
            this.path = path;
        }
        if (this.isDone()) {
            return false;
        }
        this.trimPath();
        if (this.path.getNodeCount() <= 0) {
            return false;
        }
        this.speedModifier = d2;
        Vec3 vec3 = this.getTempMobPos();
        this.lastStuckCheck = this.tick;
        this.lastStuckCheckPos = vec3;
        return true;
    }

    public void recomputePath() {
        if (this.level.getGameTime() - this.timeLastRecompute > 20L && this.canUpdatePath()) {
            if (this.bSG != null) {
                this.path = null;
                this.path = this.createPath(this.bSG, this.bOO);
                this.timeLastRecompute = this.level.getGameTime();
                this.hasDelayedRecomputation = false;
            }
        } else {
            this.hasDelayedRecomputation = true;
        }
    }

    public void resetMaxVisitedNodesMultiplier() {
        this.bOM = 1.0f;
    }

    private void tg() {
        this.timeoutCachedNode = Vec3i.ZERO;
        this.timeoutTimer = 0L;
        this.timeoutLimit = 0.0;
        this.bOL = false;
    }

    public void setAvoidSun(boolean bl2) {
        this.bOJ = bl2;
    }

    public void setCanFloat(boolean bl2) {
        this.nodeEvaluator.setCanFloat(bl2);
    }

    public void setCanOpenDoors(boolean bl2) {
        this.nodeEvaluator.setCanOpenDoors(bl2);
    }

    public void setCanPassDoors(boolean bl2) {
        this.nodeEvaluator.setCanPassDoors(bl2);
    }

    public void setMaxVisitedNodesMultiplier(float f2) {
        this.bOM = f2;
    }

    public void setRequiredPathLength(float f2) {
        this.bSF = f2;
        this.updatePathfinderMaxVisitedNodes();
    }

    public void setSpeedModifier(double d2) {
        this.speedModifier = d2;
    }

    public boolean shouldRecomputePath(BlockPos blockPos) {
        if (this.hasDelayedRecomputation) {
            return false;
        }
        if (this.path != null && !this.path.isDone() && this.path.getNodeCount() != 0) {
            Node node = this.path.getEndNode();
            Vec3 vec3 = new Vec3(((double)node.x + this.bWM.getX()) / 2.0, ((double)node.y + this.bWM.getY()) / 2.0, ((double)node.z + this.bWM.getZ()) / 2.0);
            return blockPos.closerToCenterThan((Position)vec3, (double)(this.path.getNodeCount() - this.path.getNextNodeIndex()));
        }
        return false;
    }

    private boolean b(Vec3 vec3) {
        boolean bl2;
        if (this.path.getNextNodeIndex() + 1 >= this.path.getNodeCount()) {
            return false;
        }
        Vec3 vec32 = Vec3.atBottomCenterOf((Vec3i)this.path.getNextNodePos());
        if (!vec3.closerThan((Position)vec32, 2.0)) {
            return false;
        }
        if (this.canMoveDirectly(vec3, this.path.getNextEntityPos((Entity)this.bWM))) {
            return true;
        }
        Vec3 vec33 = Vec3.atBottomCenterOf((Vec3i)this.path.getNodePos(this.path.getNextNodeIndex() + 1));
        Vec3 vec34 = vec32.subtract(vec3);
        Vec3 vec35 = vec33.subtract(vec3);
        double d2 = vec34.lengthSqr();
        double d3 = vec35.lengthSqr();
        boolean bl3 = d3 < d2;
        boolean bl4 = bl2 = d2 < 0.5;
        if (!bl3 && !bl2) {
            return false;
        }
        Vec3 vec36 = vec34.normalize();
        Vec3 vec37 = vec35.normalize();
        return vec37.dot(vec36) < 0.0;
    }

    public void stop() {
        this.path = null;
    }

    public Path supercreatePath(BlockPos blockPos, int n2) {
        return this.createPath((Set<BlockPos>)ImmutableSet.of((Object)blockPos), 8, false, n2);
    }

    protected void supertrimPath() {
        if (this.path != null) {
            for (int i2 = 0; i2 < this.path.getNodeCount(); ++i2) {
                Node node = this.path.getNode(i2);
                Node node2 = i2 + 1 < this.path.getNodeCount() ? this.path.getNode(i2 + 1) : null;
                BlockState blockState = this.level.getBlockState(new BlockPos(node.x, node.y, node.z));
                if (!blockState.is(BlockTags.CAULDRONS)) continue;
                this.path.replaceNode(i2, node.cloneAndMove(node.x, node.y + 1, node.z));
                if (node2 == null || node.y < node2.y) continue;
                this.path.replaceNode(i2 + 1, node.cloneAndMove(node2.x, node.y + 1, node2.z));
            }
        }
    }

    public void tick() {
        ++this.tick;
        if (this.hasDelayedRecomputation) {
            this.recomputePath();
        }
        if (!this.isDone()) {
            Vec3 vec3;
            if (this.canUpdatePath()) {
                this.followThePath();
            } else if (this.path != null && !this.path.isDone()) {
                vec3 = this.getTempMobPos();
                Vec3 vec32 = this.path.getNextEntityPos((Entity)this.bWM);
                if (vec3.y > vec32.y && !this.bWM.onGround() && Mth.floor((double)vec3.x) == Mth.floor((double)vec32.x) && Mth.floor((double)vec3.z) == Mth.floor((double)vec32.z)) {
                    this.path.advance();
                }
            }
            if (!this.isDone()) {
                vec3 = this.path.getNextEntityPos((Entity)this.bWM);
                this.mvmt.getMoveControl().setWantedPosition(vec3.x, this.getGroundY(vec3), vec3.z, this.speedModifier);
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
            if (this.level.canSeeSky(BlockPos.containing((double)this.bWM.getX(), (double)(this.bWM.getY() + 0.5), (double)this.bWM.getZ()))) {
                return;
            }
            for (int i2 = 0; i2 < this.path.getNodeCount(); ++i2) {
                Node node = this.path.getNode(i2);
                if (!this.level.canSeeSky(new BlockPos(node.x, node.y, node.z))) continue;
                this.path.truncateNodes(i2);
                return;
            }
        }
    }

    public void updatePathfinderMaxVisitedNodes() {
        int n2 = Mth.floor((float)(this.tn() * 16.0f));
        this.bWN.setMaxVisitedNodes(n2);
    }

    static {
        bWO = nL.h("3pykfSCbTjo=", 1071451292);
    }
}

