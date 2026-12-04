/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Object2BooleanMap
 *  it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap
 *  net.minecraft.core.BlockPosition
 *  net.minecraft.core.BlockPosition$MutableBlockPosition
 *  net.minecraft.core.EnumDirection
 *  net.minecraft.core.EnumDirection$EnumAxis
 *  net.minecraft.core.EnumDirection$EnumDirectionLimit
 *  net.minecraft.tags.TagsFluid
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.level.ChunkCache
 *  net.minecraft.world.level.IBlockAccess
 *  net.minecraft.world.level.ICollisionAccess
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.IBlockData
 *  net.minecraft.world.level.material.FluidTypes
 *  net.minecraft.world.level.pathfinder.PathDestination
 *  net.minecraft.world.level.pathfinder.PathMode
 *  net.minecraft.world.level.pathfinder.PathPoint
 *  net.minecraft.world.level.pathfinder.PathType
 *  net.minecraft.world.level.pathfinder.PathfindingContext
 *  net.minecraft.world.phys.AxisAlignedBB
 *  net.minecraft.world.phys.Vec3D
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.lM;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.core.BlockPosition;
import net.minecraft.core.EnumDirection;
import net.minecraft.tags.TagsFluid;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.ICollisionAccess;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.material.FluidTypes;
import net.minecraft.world.level.pathfinder.PathDestination;
import net.minecraft.world.level.pathfinder.PathMode;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.phys.shapes.VoxelShape;

public class lK
extends lM {
    private final Object2BooleanMap bOQ = new Object2BooleanOpenHashMap();
    protected float oldWaterCost;
    private final Long2ObjectMap bOR = new Long2ObjectOpenHashMap();
    private final PathPoint[] bOS = new PathPoint[EnumDirection.EnumDirectionLimit.a.b()];
    public static final double SPACE_BETWEEN_WALL_POSTS = 0.5;

    private boolean a(PathPoint pathPoint) {
        AxisAlignedBB axisAlignedBB = this.mob.dj();
        Vec3D vec3D = new Vec3D((double)pathPoint.a - this.mob.dP() + axisAlignedBB.b() / 2.0, (double)pathPoint.b - this.mob.dR() + axisAlignedBB.c() / 2.0, (double)pathPoint.c - this.mob.dV() + axisAlignedBB.d() / 2.0);
        int n2 = MathHelper.e((double)(vec3D.g() / axisAlignedBB.a()));
        vec3D = vec3D.c((double)(1.0f / (float)n2));
        for (int i2 = 1; i2 <= n2; ++i2) {
            if (!this.a(axisAlignedBB = axisAlignedBB.c(vec3D))) continue;
            return false;
        }
        return true;
    }

    protected boolean canStartAt(BlockPosition blockPosition) {
        PathType pathType = this.getCachedPathType(blockPosition.u(), blockPosition.v(), blockPosition.w());
        return pathType != PathType.b && this.mvmt.getPathfindingMalus(pathType) >= 0.0f;
    }

    @Override
    public void b() {
        this.mvmt.setPathfindingMalus(PathType.j, this.oldWaterCost);
        this.bOR.clear();
        this.bOQ.clear();
        super.b();
    }

    protected PathPoint findAcceptedNode(int n2, int n3, int n4, int n5, double d2, EnumDirection enumDirection, PathType pathType) {
        PathPoint pathPoint = null;
        BlockPosition.MutableBlockPosition mutableBlockPosition = new BlockPosition.MutableBlockPosition();
        double d3 = this.getFloorLevel((BlockPosition)mutableBlockPosition.d(n2, n3, n4));
        if (d3 - d2 > this.ti()) {
            return null;
        }
        PathType pathType2 = this.getCachedPathType(n2, n3, n4);
        float f2 = this.mvmt.getPathfindingMalus(pathType2);
        if (f2 >= 0.0f) {
            pathPoint = this.a(n2, n3, n4, pathType2, f2);
        }
        if (lK.a(pathType) && pathPoint != null && pathPoint.k >= 0.0f && !this.a(pathPoint)) {
            pathPoint = null;
        }
        if (!(pathType2 == PathType.c || this.isAmphibious() && pathType2 == PathType.j)) {
            if ((pathPoint == null || pathPoint.k < 0.0f) && n5 > 0 && (pathType2 != PathType.h || this.g()) && pathType2 != PathType.m && pathType2 != PathType.e && pathType2 != PathType.f) {
                pathPoint = this.a(n2, n3, n4, n5, d2, enumDirection, pathType, mutableBlockPosition);
            } else if (!this.isAmphibious() && pathType2 == PathType.j && !this.f()) {
                pathPoint = this.a(n2, n3, n4, pathPoint);
            } else if (pathType2 == PathType.b) {
                pathPoint = this.aa(n2, n3, n4);
            } else if (lK.a(pathType2) && pathPoint == null) {
                pathPoint = this.a(n2, n3, n4, pathType2);
            }
        }
        return pathPoint;
    }

    private PathPoint z(int n2, int n3, int n4) {
        PathPoint pathPoint = this.c(n2, n3, n4);
        pathPoint.l = PathType.a;
        pathPoint.k = -1.0f;
        return pathPoint;
    }

    protected PathType getCachedPathType(int n2, int n3, int n4) {
        return (PathType)this.bOR.computeIfAbsent(BlockPosition.a((int)n2, (int)n3, (int)n4), l2 -> this.getPathTypeOfMob(this.b, n2, n3, n4, this.mob));
    }

    private PathPoint a(int n2, int n3, int n4, PathType pathType) {
        PathPoint pathPoint = this.c(n2, n3, n4);
        pathPoint.i = true;
        pathPoint.l = pathType;
        pathPoint.k = pathType.a();
        return pathPoint;
    }

    protected double getFloorLevel(BlockPosition blockPosition) {
        ICollisionAccess iCollisionAccess = this.b.a();
        return (this.f() || this.isAmphibious()) && iCollisionAccess.b_(blockPosition).a(TagsFluid.a) ? (double)blockPosition.v() + 0.5 : lK.getFloorLevel((IBlockAccess)iCollisionAccess, blockPosition);
    }

    private double ti() {
        return Math.max(1.125, (double)this.mob.eg());
    }

    public int a(PathPoint[] pathPointArray, PathPoint pathPoint) {
        EnumDirection enumDirection;
        int n2 = 0;
        int n3 = 0;
        PathType pathType = this.getCachedPathType(pathPoint.a, pathPoint.b + 1, pathPoint.c);
        PathType pathType2 = this.getCachedPathType(pathPoint.a, pathPoint.b, pathPoint.c);
        if (this.mvmt.getPathfindingMalus(pathType) >= 0.0f && pathType2 != PathType.w) {
            n3 = MathHelper.b((float)Math.max(1.0f, this.mob.eg()));
        }
        double d2 = this.getFloorLevel(new BlockPosition(pathPoint.a, pathPoint.b, pathPoint.c));
        for (EnumDirection enumDirection2 : EnumDirection.EnumDirectionLimit.a) {
            enumDirection = this.findAcceptedNode(pathPoint.a + enumDirection2.j(), pathPoint.b, pathPoint.c + enumDirection2.l(), n3, d2, enumDirection2, pathType2);
            this.bOS[enumDirection2.e()] = enumDirection;
            if (!this.isNeighborValid((PathPoint)enumDirection, pathPoint)) continue;
            pathPointArray[n2++] = enumDirection;
        }
        for (EnumDirection enumDirection2 : EnumDirection.EnumDirectionLimit.a) {
            PathPoint pathPoint2;
            enumDirection = enumDirection2.h();
            if (!this.isDiagonalValid(pathPoint, this.bOS[enumDirection2.e()], this.bOS[enumDirection.e()]) || !this.isDiagonalValid(pathPoint2 = this.findAcceptedNode(pathPoint.a + enumDirection2.j() + enumDirection.j(), pathPoint.b, pathPoint.c + enumDirection2.l() + enumDirection.l(), n3, d2, enumDirection2, pathType2))) continue;
            pathPointArray[n2++] = pathPoint2;
        }
        return n2;
    }

    private PathPoint a(int n2, int n3, int n4, PathType pathType, float f2) {
        PathPoint pathPoint = this.c(n2, n3, n4);
        pathPoint.l = pathType;
        pathPoint.k = Math.max(pathPoint.k, f2);
        return pathPoint;
    }

    public PathType a(PathfindingContext pathfindingContext, int n2, int n3, int n4) {
        return lK.getPathTypeStatic(pathfindingContext, new BlockPosition.MutableBlockPosition(n2, n3, n4));
    }

    public PathType getPathTypeOfMob(PathfindingContext pathfindingContext, int n2, int n3, int n4, EntityLiving entityLiving) {
        Set set = this.getPathTypeWithinMobBB(pathfindingContext, n2, n3, n4);
        if (set.contains(PathType.h)) {
            return PathType.h;
        }
        if (set.contains(PathType.m)) {
            return PathType.m;
        }
        PathType pathType = PathType.a;
        for (PathType pathType2 : set) {
            if (this.mvmt.getPathfindingMalus(pathType2) < 0.0f) {
                return pathType2;
            }
            if (!(this.mvmt.getPathfindingMalus(pathType2) >= this.mvmt.getPathfindingMalus(pathType))) continue;
            pathType = pathType2;
        }
        if (this.e <= 1 && pathType != PathType.b && this.mvmt.getPathfindingMalus(pathType) == 0.0f && this.a(pathfindingContext, n2, n3, n4) == PathType.b) {
            return PathType.b;
        }
        return pathType;
    }

    public PathType a(PathfindingContext pathfindingContext, int n2, int n3, int n4, EntityInsentient entityInsentient) {
        Set set = this.getPathTypeWithinMobBB(pathfindingContext, n2, n3, n4);
        if (set.contains(PathType.h)) {
            return PathType.h;
        }
        if (set.contains(PathType.m)) {
            return PathType.m;
        }
        PathType pathType = PathType.a;
        for (PathType pathType2 : set) {
            if (entityInsentient.a(pathType2) < 0.0f) {
                return pathType2;
            }
            if (!(entityInsentient.a(pathType2) >= entityInsentient.a(pathType))) continue;
            pathType = pathType2;
        }
        if (this.e <= 1 && pathType != PathType.b && entityInsentient.a(pathType) == 0.0f && this.a(pathfindingContext, n2, n3, n4) == PathType.b) {
            return PathType.b;
        }
        return pathType;
    }

    public Set getPathTypeWithinMobBB(PathfindingContext pathfindingContext, int n2, int n3, int n4) {
        EnumSet<PathType> enumSet = EnumSet.noneOf(PathType.class);
        for (int i2 = 0; i2 < this.e; ++i2) {
            for (int i3 = 0; i3 < this.f; ++i3) {
                for (int i4 = 0; i4 < this.g; ++i4) {
                    int n5 = i2 + n2;
                    int n6 = i3 + n3;
                    int n7 = i4 + n4;
                    PathType pathType = this.a(pathfindingContext, n5, n6, n7);
                    BlockPosition blockPosition = this.mob.dK();
                    boolean bl2 = this.d();
                    if (pathType == PathType.s && this.e() && bl2) {
                        pathType = PathType.d;
                    }
                    if (pathType == PathType.r && !bl2) {
                        pathType = PathType.a;
                    }
                    if (pathType == PathType.l && this.a(pathfindingContext, blockPosition.u(), blockPosition.v(), blockPosition.w()) != PathType.l && this.a(pathfindingContext, blockPosition.u(), blockPosition.v() - 1, blockPosition.w()) != PathType.l) {
                        pathType = PathType.m;
                    }
                    enumSet.add(pathType);
                }
            }
        }
        return enumSet;
    }

    public PathPoint a() {
        BlockPosition blockPosition;
        int n2;
        BlockPosition.MutableBlockPosition mutableBlockPosition;
        block12: {
            mutableBlockPosition = new BlockPosition.MutableBlockPosition();
            n2 = this.mob.dQ();
            IBlockData iBlockData = this.b.a((BlockPosition)mutableBlockPosition.b(this.mob.dP(), (double)n2, this.mob.dV()));
            if (!this.mob.a(iBlockData.y())) {
                if (this.f() && this.mob.by()) {
                    while (true) {
                        if (!iBlockData.a(Blocks.J) && iBlockData.y() != FluidTypes.c.a(false)) {
                            --n2;
                            break block12;
                        }
                        iBlockData = this.b.a((BlockPosition)mutableBlockPosition.b(this.mob.dP(), (double)(++n2), this.mob.dV()));
                    }
                }
                if (this.mob.aV()) {
                    n2 = MathHelper.c((double)(this.mob.dR() + 0.5));
                } else {
                    mutableBlockPosition.b(this.mob.dP(), this.mob.dR() + 1.0, this.mob.dV());
                    while (mutableBlockPosition.v() > this.b.a().K_()) {
                        n2 = mutableBlockPosition.v();
                        mutableBlockPosition.q(mutableBlockPosition.v() - 1);
                        blockPosition = this.b.a((BlockPosition)mutableBlockPosition);
                        if (blockPosition.l() || blockPosition.a(PathMode.a)) continue;
                        break;
                    }
                }
            } else {
                while (true) {
                    if (!this.mob.a(iBlockData.y())) {
                        --n2;
                        break;
                    }
                    iBlockData = this.b.a((BlockPosition)mutableBlockPosition.b(this.mob.dP(), (double)(++n2), this.mob.dV()));
                }
            }
        }
        blockPosition = this.mob.dK();
        if (!this.canStartAt((BlockPosition)mutableBlockPosition.d(blockPosition.u(), n2, blockPosition.w()))) {
            AxisAlignedBB axisAlignedBB = this.mob.dj();
            if (this.canStartAt((BlockPosition)mutableBlockPosition.b(axisAlignedBB.a, (double)n2, axisAlignedBB.c)) || this.canStartAt((BlockPosition)mutableBlockPosition.b(axisAlignedBB.a, (double)n2, axisAlignedBB.f)) || this.canStartAt((BlockPosition)mutableBlockPosition.b(axisAlignedBB.d, (double)n2, axisAlignedBB.c)) || this.canStartAt((BlockPosition)mutableBlockPosition.b(axisAlignedBB.d, (double)n2, axisAlignedBB.f))) {
                return this.getStartNode((BlockPosition)mutableBlockPosition);
            }
        }
        return this.getStartNode(new BlockPosition(blockPosition.u(), n2, blockPosition.w()));
    }

    protected PathPoint getStartNode(BlockPosition blockPosition) {
        PathPoint pathPoint = this.b(blockPosition);
        pathPoint.l = this.getCachedPathType(pathPoint.a, pathPoint.b, pathPoint.c);
        pathPoint.k = this.mvmt.getPathfindingMalus(pathPoint.l);
        return pathPoint;
    }

    public PathDestination a(double d2, double d3, double d4) {
        return this.b(d2, d3, d4);
    }

    private boolean a(AxisAlignedBB axisAlignedBB) {
        return this.bOQ.computeIfAbsent((Object)axisAlignedBB, object -> !this.b.a().a((Entity)this.mob, axisAlignedBB));
    }

    protected boolean isAmphibious() {
        return false;
    }

    protected boolean isDiagonalValid(PathPoint pathPoint) {
        if (pathPoint == null || pathPoint.i || pathPoint.l == PathType.d) {
            return false;
        }
        return pathPoint.k >= 0.0f;
    }

    protected boolean isDiagonalValid(PathPoint pathPoint, PathPoint pathPoint2, PathPoint pathPoint3) {
        if (pathPoint3 != null && pathPoint2 != null && pathPoint3.b <= pathPoint.b && pathPoint2.b <= pathPoint.b) {
            if (pathPoint2.l != PathType.d && pathPoint3.l != PathType.d) {
                boolean bl2 = pathPoint3.l == PathType.h && pathPoint2.l == PathType.h && (double)this.mob.dF() < 0.5;
                return (pathPoint3.b < pathPoint.b || pathPoint3.k >= 0.0f || bl2) && (pathPoint2.b < pathPoint.b || pathPoint2.k >= 0.0f || bl2);
            }
            return false;
        }
        return false;
    }

    protected boolean isNeighborValid(PathPoint pathPoint, PathPoint pathPoint2) {
        return pathPoint != null && !pathPoint.i && (pathPoint.k >= 0.0f || pathPoint2.k < 0.0f);
    }

    @Override
    public void prepare(ChunkCache chunkCache, EntityLiving entityLiving) {
        super.prepare(chunkCache, entityLiving);
        this.oldWaterCost = this.mvmt.getPathfindingMalus(PathType.j);
    }

    @Override
    public void a(ChunkCache chunkCache, EntityInsentient entityInsentient) {
        super.a(chunkCache, entityInsentient);
        this.oldWaterCost = this.mvmt.getPathfindingMalus(PathType.j);
    }

    private PathPoint aa(int n2, int n3, int n4) {
        for (int i2 = n3 - 1; i2 >= this.mob.ao().K_(); --i2) {
            if (n3 - i2 > this.mob.cW()) {
                return this.z(n2, i2, n4);
            }
            PathType pathType = this.getCachedPathType(n2, i2, n4);
            float f2 = this.mvmt.getPathfindingMalus(pathType);
            if (pathType == PathType.b) continue;
            if (f2 >= 0.0f) {
                return this.a(n2, i2, n4, pathType, f2);
            }
            return this.z(n2, i2, n4);
        }
        return this.z(n2, n3, n4);
    }

    private PathPoint a(int n2, int n3, int n4, PathPoint pathPoint) {
        --n3;
        while (n3 > this.mob.ao().K_()) {
            PathType pathType = this.getCachedPathType(n2, n3, n4);
            if (pathType != PathType.j) {
                return pathPoint;
            }
            pathPoint = this.a(n2, n3, n4, pathType, this.mvmt.getPathfindingMalus(pathType));
            --n3;
        }
        return pathPoint;
    }

    private PathPoint a(int n2, int n3, int n4, int n5, double d2, EnumDirection enumDirection, PathType pathType, BlockPosition.MutableBlockPosition mutableBlockPosition) {
        PathPoint pathPoint = this.findAcceptedNode(n2, n3 + 1, n4, n5 - 1, d2, enumDirection, pathType);
        if (pathPoint == null) {
            return null;
        }
        if (this.mob.dF() >= 1.0f || pathPoint.l != PathType.b && pathPoint.l != PathType.c) {
            return pathPoint;
        }
        double d3 = (double)(n2 - enumDirection.j()) + 0.5;
        double d4 = (double)(n4 - enumDirection.l()) + 0.5;
        double d5 = (double)this.mob.dF() / 2.0;
        AxisAlignedBB axisAlignedBB = new AxisAlignedBB(d3 - d5, this.getFloorLevel((BlockPosition)mutableBlockPosition.b(d3, (double)(n3 + 1), d4)) + 0.001, d4 - d5, d3 + d5, (double)this.mob.dG() + this.getFloorLevel((BlockPosition)mutableBlockPosition.b((double)pathPoint.a, (double)pathPoint.b, (double)pathPoint.c)) - 0.002, d4 + d5);
        return this.a(axisAlignedBB) ? null : pathPoint;
    }

    public static PathType checkNeighbourBlocks(PathfindingContext pathfindingContext, int n2, int n3, int n4, PathType pathType) {
        for (int i2 = -1; i2 <= 1; ++i2) {
            for (int i3 = -1; i3 <= 1; ++i3) {
                for (int i4 = -1; i4 <= 1; ++i4) {
                    if (i2 == 0 && i4 == 0) continue;
                    PathType pathType2 = pathfindingContext.a(n2 + i2, n3 + i3, n4 + i4);
                    if (pathType2 == PathType.q) {
                        return PathType.p;
                    }
                    if (pathType2 == PathType.o || pathType2 == PathType.i) {
                        return PathType.n;
                    }
                    if (pathType2 == PathType.j) {
                        return PathType.k;
                    }
                    if (pathType2 != PathType.y) continue;
                    return PathType.y;
                }
            }
        }
        return pathType;
    }

    private static boolean a(PathType pathType) {
        return pathType == PathType.h || pathType == PathType.s || pathType == PathType.t;
    }

    public static double getFloorLevel(IBlockAccess iBlockAccess, BlockPosition blockPosition) {
        BlockPosition blockPosition2 = blockPosition.e();
        VoxelShape voxelShape = iBlockAccess.a_(blockPosition2).g(iBlockAccess, blockPosition2);
        return (double)blockPosition2.v() + (voxelShape.c() ? 0.0 : voxelShape.c(EnumDirection.EnumAxis.b));
    }

    public static PathType getPathTypeStatic(PathfindingContext pathfindingContext, BlockPosition.MutableBlockPosition mutableBlockPosition) {
        int n2;
        int n3;
        int n4 = mutableBlockPosition.u();
        PathType pathType = pathfindingContext.a(n4, n3 = mutableBlockPosition.v(), n2 = mutableBlockPosition.w());
        if (pathType == PathType.b && n3 >= pathfindingContext.a().K_() + 1) {
            return switch (pathfindingContext.a(n4, n3 - 1, n2)) {
                case PathType.b, PathType.j, PathType.i, PathType.c -> PathType.b;
                case PathType.o -> PathType.o;
                case PathType.q -> PathType.q;
                case PathType.w -> PathType.w;
                case PathType.f -> PathType.g;
                case PathType.y -> PathType.y;
                case PathType.e -> PathType.z;
                default -> lK.checkNeighbourBlocks(pathfindingContext, n4, n3, n2, PathType.c);
            };
        }
        return pathType;
    }
}

