/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Object2BooleanMap
 *  it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.core.Direction$Plane
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.CollisionGetter
 *  net.minecraft.world.level.PathNavigationRegion
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.Fluids
 *  net.minecraft.world.level.pathfinder.Node
 *  net.minecraft.world.level.pathfinder.PathComputationType
 *  net.minecraft.world.level.pathfinder.PathType
 *  net.minecraft.world.level.pathfinder.PathfindingContext
 *  net.minecraft.world.level.pathfinder.Target
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nn;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.level.pathfinder.Target;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class nl
extends nn {
    private final Object2BooleanMap bWP = new Object2BooleanOpenHashMap();
    protected float oldWaterCost;
    private final Long2ObjectMap bWQ = new Long2ObjectOpenHashMap();
    private final Node[] bWR = new Node[Direction.Plane.HORIZONTAL.length()];
    public static final double SPACE_BETWEEN_WALL_POSTS = 0.5;

    private boolean a(Node node) {
        AABB aABB = this.mob.getBoundingBox();
        Vec3 vec3 = new Vec3((double)node.x - this.mob.getX() + aABB.getXsize() / 2.0, (double)node.y - this.mob.getY() + aABB.getYsize() / 2.0, (double)node.z - this.mob.getZ() + aABB.getZsize() / 2.0);
        int n2 = Mth.ceil((double)(vec3.length() / aABB.getSize()));
        vec3 = vec3.scale((double)(1.0f / (float)n2));
        for (int i2 = 1; i2 <= n2; ++i2) {
            if (!this.a(aABB = aABB.move(vec3))) continue;
            return false;
        }
        return true;
    }

    protected boolean canStartAt(BlockPos blockPos) {
        PathType pathType = this.getCachedPathType(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        return pathType != PathType.OPEN && this.mvmt.getPathfindingMalus(pathType) >= 0.0f;
    }

    @Override
    public void done() {
        this.mvmt.setPathfindingMalus(PathType.WATER, this.oldWaterCost);
        this.bWQ.clear();
        this.bWP.clear();
        super.done();
    }

    protected Node findAcceptedNode(int n2, int n3, int n4, int n5, double d2, Direction direction, PathType pathType) {
        Node node = null;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        double d3 = this.getFloorLevel((BlockPos)mutableBlockPos.set(n2, n3, n4));
        if (d3 - d2 > this.ti()) {
            return null;
        }
        PathType pathType2 = this.getCachedPathType(n2, n3, n4);
        float f2 = this.mvmt.getPathfindingMalus(pathType2);
        if (f2 >= 0.0f) {
            node = this.b(n2, n3, n4, pathType2, f2);
        }
        if (nl.a(pathType) && node != null && node.costMalus >= 0.0f && !this.a(node)) {
            node = null;
        }
        if (!(pathType2 == PathType.WALKABLE || this.isAmphibious() && pathType2 == PathType.WATER)) {
            if ((node == null || node.costMalus < 0.0f) && n5 > 0 && (pathType2 != PathType.FENCE || this.canWalkOverFences()) && pathType2 != PathType.UNPASSABLE_RAIL && pathType2 != PathType.TRAPDOOR && pathType2 != PathType.POWDER_SNOW) {
                node = this.a(n2, n3, n4, n5, d2, direction, pathType, mutableBlockPos);
            } else if (!this.isAmphibious() && pathType2 == PathType.WATER && !this.canFloat()) {
                node = this.a(n2, n3, n4, node);
            } else if (pathType2 == PathType.OPEN) {
                node = this.ac(n2, n3, n4);
            } else if (nl.a(pathType2) && node == null) {
                node = this.b(n2, n3, n4, pathType2);
            }
        }
        return node;
    }

    private Node ab(int n2, int n3, int n4) {
        Node node = this.getNode(n2, n3, n4);
        node.type = PathType.BLOCKED;
        node.costMalus = -1.0f;
        return node;
    }

    protected PathType getCachedPathType(int n2, int n3, int n4) {
        return (PathType)this.bWQ.computeIfAbsent(BlockPos.asLong((int)n2, (int)n3, (int)n4), l2 -> this.getPathTypeOfMob(this.currentContext, n2, n3, n4, this.mob));
    }

    private Node b(int n2, int n3, int n4, PathType pathType) {
        Node node = this.getNode(n2, n3, n4);
        node.closed = true;
        node.type = pathType;
        node.costMalus = pathType.getMalus();
        return node;
    }

    protected double getFloorLevel(BlockPos blockPos) {
        CollisionGetter collisionGetter = this.currentContext.level();
        return (this.canFloat() || this.isAmphibious()) && collisionGetter.getFluidState(blockPos).is(FluidTags.WATER) ? (double)blockPos.getY() + 0.5 : nl.getFloorLevel((BlockGetter)collisionGetter, blockPos);
    }

    private double ti() {
        return Math.max(1.125, (double)this.mob.maxUpStep());
    }

    public int getNeighbors(Node[] nodeArray, Node node) {
        Direction direction;
        int n2 = 0;
        int n3 = 0;
        PathType pathType = this.getCachedPathType(node.x, node.y + 1, node.z);
        PathType pathType2 = this.getCachedPathType(node.x, node.y, node.z);
        if (this.mvmt.getPathfindingMalus(pathType) >= 0.0f && pathType2 != PathType.STICKY_HONEY) {
            n3 = Mth.floor((float)Math.max(1.0f, this.mob.maxUpStep()));
        }
        double d2 = this.getFloorLevel(new BlockPos(node.x, node.y, node.z));
        for (Direction direction2 : Direction.Plane.HORIZONTAL) {
            direction = this.findAcceptedNode(node.x + direction2.getStepX(), node.y, node.z + direction2.getStepZ(), n3, d2, direction2, pathType2);
            this.bWR[direction2.get2DDataValue()] = direction;
            if (!this.isNeighborValid((Node)direction, node)) continue;
            nodeArray[n2++] = direction;
        }
        for (Direction direction2 : Direction.Plane.HORIZONTAL) {
            Node node2;
            direction = direction2.getClockWise();
            if (!this.isDiagonalValid(node, this.bWR[direction2.get2DDataValue()], this.bWR[direction.get2DDataValue()]) || !this.isDiagonalValid(node2 = this.findAcceptedNode(node.x + direction2.getStepX() + direction.getStepX(), node.y, node.z + direction2.getStepZ() + direction.getStepZ(), n3, d2, direction2, pathType2))) continue;
            nodeArray[n2++] = node2;
        }
        return n2;
    }

    private Node b(int n2, int n3, int n4, PathType pathType, float f2) {
        Node node = this.getNode(n2, n3, n4);
        node.type = pathType;
        node.costMalus = Math.max(node.costMalus, f2);
        return node;
    }

    public PathType getPathType(PathfindingContext pathfindingContext, int n2, int n3, int n4) {
        return nl.getPathTypeStatic(pathfindingContext, new BlockPos.MutableBlockPos(n2, n3, n4));
    }

    public PathType getPathTypeOfMob(PathfindingContext pathfindingContext, int n2, int n3, int n4, LivingEntity livingEntity) {
        boolean bl2;
        PathType pathType3;
        Set<PathType> set = this.getPathTypeWithinMobBB(pathfindingContext, n2, n3, n4);
        if (set.size() == 1) {
            return set.iterator().next();
        }
        if (set.contains(PathType.FENCE)) {
            return PathType.FENCE;
        }
        if (set.contains(PathType.UNPASSABLE_RAIL)) {
            return PathType.UNPASSABLE_RAIL;
        }
        PathType pathType2 = PathType.BLOCKED;
        float f2 = this.mvmt.getPathfindingMalus(pathType2);
        for (PathType pathType3 : set) {
            float f3 = this.mvmt.getPathfindingMalus(pathType3);
            if (f3 < 0.0f) {
                return pathType3;
            }
            if (!(f3 >= f2)) continue;
            f2 = f3;
            pathType2 = pathType3;
        }
        pathType3 = this.getPathType(pathfindingContext, n2, n3, n4);
        boolean bl3 = bl2 = this.entityWidth > 1;
        if (bl2) {
            boolean bl4 = this.mvmt.getPathfindingMalus(pathType3) < f2;
            boolean bl5 = bl4 && this.mvmt.getPathfindingMalus(PathType.BIG_MOBS_CLOSE_TO_DANGER) < f2;
            return bl5 ? PathType.BIG_MOBS_CLOSE_TO_DANGER : pathType2;
        }
        return pathType3 == PathType.OPEN && pathType2 != PathType.OPEN && f2 == 0.0f ? PathType.OPEN : pathType2;
    }

    public PathType getPathTypeOfMob(PathfindingContext pathfindingContext, int n2, int n3, int n4, Mob mob) {
        boolean bl2;
        PathType pathType3;
        Set<PathType> set = this.getPathTypeWithinMobBB(pathfindingContext, n2, n3, n4);
        if (set.size() == 1) {
            return set.iterator().next();
        }
        if (set.contains(PathType.FENCE)) {
            return PathType.FENCE;
        }
        if (set.contains(PathType.UNPASSABLE_RAIL)) {
            return PathType.UNPASSABLE_RAIL;
        }
        PathType pathType2 = PathType.BLOCKED;
        float f2 = mob.getPathfindingMalus(pathType2);
        for (PathType pathType3 : set) {
            float f3 = mob.getPathfindingMalus(pathType3);
            if (f3 < 0.0f) {
                return pathType3;
            }
            if (!(f3 >= f2)) continue;
            f2 = f3;
            pathType2 = pathType3;
        }
        pathType3 = this.getPathType(pathfindingContext, n2, n3, n4);
        boolean bl3 = bl2 = this.entityWidth > 1;
        if (bl2) {
            boolean bl4 = mob.getPathfindingMalus(pathType3) < f2;
            boolean bl5 = bl4 && mob.getPathfindingMalus(PathType.BIG_MOBS_CLOSE_TO_DANGER) < f2;
            return bl5 ? PathType.BIG_MOBS_CLOSE_TO_DANGER : pathType2;
        }
        return pathType3 == PathType.OPEN && pathType2 != PathType.OPEN && f2 == 0.0f ? PathType.OPEN : pathType2;
    }

    public Set<PathType> getPathTypeWithinMobBB(PathfindingContext pathfindingContext, int n2, int n3, int n4) {
        EnumSet<PathType> enumSet = EnumSet.noneOf(PathType.class);
        for (int i2 = 0; i2 < this.entityWidth; ++i2) {
            for (int i3 = 0; i3 < this.entityHeight; ++i3) {
                for (int i4 = 0; i4 < this.entityDepth; ++i4) {
                    int n5 = i2 + n2;
                    int n6 = i3 + n3;
                    int n7 = i4 + n4;
                    PathType pathType = this.getPathType(pathfindingContext, n5, n6, n7);
                    BlockPos blockPos = this.mob.blockPosition();
                    boolean bl2 = this.canPassDoors();
                    if (pathType == PathType.DOOR_WOOD_CLOSED && this.canOpenDoors() && bl2) {
                        pathType = PathType.WALKABLE_DOOR;
                    }
                    if (pathType == PathType.DOOR_OPEN && !bl2) {
                        pathType = PathType.BLOCKED;
                    }
                    if (pathType == PathType.RAIL && this.getPathType(pathfindingContext, blockPos.getX(), blockPos.getY(), blockPos.getZ()) != PathType.RAIL && this.getPathType(pathfindingContext, blockPos.getX(), blockPos.getY() - 1, blockPos.getZ()) != PathType.RAIL) {
                        pathType = PathType.UNPASSABLE_RAIL;
                    }
                    enumSet.add(pathType);
                }
            }
        }
        return enumSet;
    }

    public Node getStart() {
        BlockPos blockPos;
        int n2;
        BlockPos.MutableBlockPos mutableBlockPos;
        block12: {
            mutableBlockPos = new BlockPos.MutableBlockPos();
            n2 = this.mob.getBlockY();
            BlockState blockState = this.currentContext.getBlockState((BlockPos)mutableBlockPos.set(this.mob.getX(), (double)n2, this.mob.getZ()));
            if (!this.mob.canStandOnFluid(blockState.getFluidState())) {
                if (this.canFloat() && this.mob.isInWater()) {
                    while (true) {
                        if (!blockState.is((Object)Blocks.WATER) && blockState.getFluidState() != Fluids.WATER.getSource(false)) {
                            --n2;
                            break block12;
                        }
                        PathfindingContext pathfindingContext = this.currentContext;
                        double d2 = this.mob.getX();
                        blockState = pathfindingContext.getBlockState((BlockPos)mutableBlockPos.set(d2, (double)(++n2), this.mob.getZ()));
                    }
                }
                if (this.mob.onGround()) {
                    n2 = Mth.floor((double)(this.mob.getY() + 0.5));
                } else {
                    mutableBlockPos.set(this.mob.getX(), this.mob.getY() + 1.0, this.mob.getZ());
                    while (mutableBlockPos.getY() > this.currentContext.level().getMinY()) {
                        n2 = mutableBlockPos.getY();
                        mutableBlockPos.setY(mutableBlockPos.getY() - 1);
                        blockPos = this.currentContext.getBlockState((BlockPos)mutableBlockPos);
                        if (blockPos.isAir() || blockPos.isPathfindable(PathComputationType.LAND)) continue;
                        break;
                    }
                }
            } else {
                while (true) {
                    if (!this.mob.canStandOnFluid(blockState.getFluidState())) {
                        --n2;
                        break;
                    }
                    PathfindingContext pathfindingContext = this.currentContext;
                    double d3 = this.mob.getX();
                    blockState = pathfindingContext.getBlockState((BlockPos)mutableBlockPos.set(d3, (double)(++n2), this.mob.getZ()));
                }
            }
        }
        blockPos = this.mob.blockPosition();
        if (!this.canStartAt((BlockPos)mutableBlockPos.set(blockPos.getX(), n2, blockPos.getZ()))) {
            AABB aABB = this.mob.getBoundingBox();
            if (this.canStartAt((BlockPos)mutableBlockPos.set(aABB.minX, (double)n2, aABB.minZ)) || this.canStartAt((BlockPos)mutableBlockPos.set(aABB.minX, (double)n2, aABB.maxZ)) || this.canStartAt((BlockPos)mutableBlockPos.set(aABB.maxX, (double)n2, aABB.minZ)) || this.canStartAt((BlockPos)mutableBlockPos.set(aABB.maxX, (double)n2, aABB.maxZ))) {
                return this.getStartNode((BlockPos)mutableBlockPos);
            }
        }
        return this.getStartNode(new BlockPos(blockPos.getX(), n2, blockPos.getZ()));
    }

    protected Node getStartNode(BlockPos blockPos) {
        Node node = this.getNode(blockPos);
        node.type = this.getCachedPathType(node.x, node.y, node.z);
        node.costMalus = this.mvmt.getPathfindingMalus(node.type);
        return node;
    }

    public Target getTarget(double d2, double d3, double d4) {
        return this.getTargetNodeAt(d2, d3, d4);
    }

    private boolean a(AABB aABB) {
        return this.bWP.computeIfAbsent((Object)aABB, object -> !this.currentContext.level().noCollision((Entity)this.mob, aABB));
    }

    protected boolean isAmphibious() {
        return false;
    }

    protected boolean isDiagonalValid(Node node) {
        return node != null && !node.closed && node.type != PathType.WALKABLE_DOOR && node.costMalus >= 0.0f;
    }

    protected boolean isDiagonalValid(Node node, Node node2, Node node3) {
        if (node3 != null && node2 != null && node3.y <= node.y && node2.y <= node.y) {
            if (node2.type != PathType.WALKABLE_DOOR && node3.type != PathType.WALKABLE_DOOR) {
                if (this.mob.getBbWidth() > 1.0f && (node2.costMalus > 0.0f || node3.costMalus > 0.0f)) {
                    return false;
                }
                boolean bl2 = node3.type == PathType.FENCE && node2.type == PathType.FENCE && (double)this.mob.getBbWidth() < 0.5;
                return (node3.y < node.y || node3.costMalus >= 0.0f || bl2) && (node2.y < node.y || node2.costMalus >= 0.0f || bl2);
            }
            return false;
        }
        return false;
    }

    protected boolean isNeighborValid(Node node, Node node2) {
        return node != null && !node.closed && (node.costMalus >= 0.0f || node2.costMalus < 0.0f);
    }

    @Override
    public void prepare(PathNavigationRegion pathNavigationRegion, LivingEntity livingEntity) {
        super.prepare(pathNavigationRegion, livingEntity);
        this.oldWaterCost = this.mvmt.getPathfindingMalus(PathType.WATER);
    }

    @Override
    public void prepare(PathNavigationRegion pathNavigationRegion, Mob mob) {
        super.prepare(pathNavigationRegion, mob);
        mob.onPathfindingStart();
        this.oldWaterCost = this.mvmt.getPathfindingMalus(PathType.WATER);
    }

    private Node ac(int n2, int n3, int n4) {
        for (int i2 = n3 - 1; i2 >= this.mob.level().getMinY(); --i2) {
            if (n3 - i2 > this.mob.getMaxFallDistance()) {
                return this.ab(n2, i2, n4);
            }
            PathType pathType = this.getCachedPathType(n2, i2, n4);
            float f2 = this.mvmt.getPathfindingMalus(pathType);
            if (pathType == PathType.OPEN) continue;
            if (f2 >= 0.0f) {
                return this.b(n2, i2, n4, pathType, f2);
            }
            return this.ab(n2, i2, n4);
        }
        return this.ab(n2, n3, n4);
    }

    private Node a(int n2, int n3, int n4, Node node) {
        --n3;
        while (n3 > this.mob.level().getMinY()) {
            PathType pathType = this.getCachedPathType(n2, n3, n4);
            if (pathType != PathType.WATER) {
                return node;
            }
            node = this.b(n2, n3, n4, pathType, this.mvmt.getPathfindingMalus(pathType));
            --n3;
        }
        return node;
    }

    private Node a(int n2, int n3, int n4, int n5, double d2, Direction direction, PathType pathType, BlockPos.MutableBlockPos mutableBlockPos) {
        Node node = this.findAcceptedNode(n2, n3 + 1, n4, n5 - 1, d2, direction, pathType);
        if (node == null) {
            return null;
        }
        if (this.mob.getBbWidth() >= 1.0f) {
            return node;
        }
        if (node.type != PathType.OPEN && node.type != PathType.WALKABLE) {
            return node;
        }
        double d3 = (double)(n2 - direction.getStepX()) + 0.5;
        double d4 = (double)(n4 - direction.getStepZ()) + 0.5;
        double d5 = (double)this.mob.getBbWidth() / 2.0;
        AABB aABB = new AABB(d3 - d5, this.getFloorLevel((BlockPos)mutableBlockPos.set(d3, (double)(n3 + 1), d4)) + 0.001, d4 - d5, d3 + d5, (double)this.mob.getBbHeight() + this.getFloorLevel((BlockPos)mutableBlockPos.set((double)node.x, (double)node.y, (double)node.z)) - 0.002, d4 + d5);
        return this.a(aABB) ? null : node;
    }

    public static PathType checkNeighbourBlocks(PathfindingContext pathfindingContext, int n2, int n3, int n4, PathType pathType) {
        for (int i2 = -1; i2 <= 1; ++i2) {
            for (int i3 = -1; i3 <= 1; ++i3) {
                for (int i4 = -1; i4 <= 1; ++i4) {
                    if (i2 == 0 && i4 == 0) continue;
                    PathType pathType2 = pathfindingContext.getPathTypeFromState(n2 + i2, n3 + i3, n4 + i4);
                    if (pathType2 == PathType.DAMAGING) {
                        return PathType.DAMAGING_IN_NEIGHBOR;
                    }
                    if (pathType2 == PathType.FIRE || pathType2 == PathType.LAVA) {
                        return PathType.FIRE_IN_NEIGHBOR;
                    }
                    if (pathType2 == PathType.WATER) {
                        return PathType.WATER_BORDER;
                    }
                    if (pathType2 != PathType.DAMAGE_CAUTIOUS) continue;
                    return PathType.DAMAGE_CAUTIOUS;
                }
            }
        }
        return pathType;
    }

    private static boolean a(PathType pathType) {
        return pathType == PathType.FENCE || pathType == PathType.DOOR_WOOD_CLOSED || pathType == PathType.DOOR_IRON_CLOSED;
    }

    public static double getFloorLevel(BlockGetter blockGetter, BlockPos blockPos) {
        BlockPos blockPos2 = blockPos.below();
        VoxelShape voxelShape = blockGetter.getBlockState(blockPos2).getCollisionShape(blockGetter, blockPos2);
        return (double)blockPos2.getY() + (voxelShape.isEmpty() ? 0.0 : voxelShape.max(Direction.Axis.Y));
    }

    public static PathType getPathTypeStatic(PathfindingContext pathfindingContext, BlockPos.MutableBlockPos mutableBlockPos) {
        int n2;
        int n3;
        int n4 = mutableBlockPos.getX();
        PathType pathType = pathfindingContext.getPathTypeFromState(n4, n3 = mutableBlockPos.getY(), n2 = mutableBlockPos.getZ());
        if (pathType == PathType.OPEN && n3 >= pathfindingContext.level().getMinY() + 1) {
            return switch (pathfindingContext.getPathTypeFromState(n4, n3 - 1, n2)) {
                case PathType.OPEN, PathType.WATER, PathType.LAVA, PathType.WALKABLE -> PathType.OPEN;
                case PathType.FIRE -> PathType.FIRE;
                case PathType.DAMAGING -> PathType.DAMAGING;
                case PathType.STICKY_HONEY -> PathType.STICKY_HONEY;
                case PathType.POWDER_SNOW -> PathType.ON_TOP_OF_POWDER_SNOW;
                case PathType.DAMAGE_CAUTIOUS -> PathType.DAMAGE_CAUTIOUS;
                case PathType.TRAPDOOR -> PathType.ON_TOP_OF_TRAPDOOR;
                default -> nl.checkNeighbourBlocks(pathfindingContext, n4, n3, n2, PathType.WALKABLE);
            };
        }
        return pathType;
    }
}

