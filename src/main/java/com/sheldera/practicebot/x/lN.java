/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Sets
 *  net.minecraft.core.BlockPosition
 *  net.minecraft.util.profiling.GameProfilerFiller
 *  net.minecraft.util.profiling.Profiler
 *  net.minecraft.util.profiling.metrics.MetricCategory
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.level.ChunkCache
 *  net.minecraft.world.level.pathfinder.Path
 *  net.minecraft.world.level.pathfinder.PathDestination
 *  net.minecraft.world.level.pathfinder.PathEntity
 *  net.minecraft.world.level.pathfinder.PathPoint
 *  net.minecraft.world.level.pathfinder.Pathfinder
 *  net.minecraft.world.level.pathfinder.PathfinderAbstract
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lK;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.minecraft.core.BlockPosition;
import net.minecraft.util.profiling.GameProfilerFiller;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.metrics.MetricCategory;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathDestination;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.Pathfinder;
import net.minecraft.world.level.pathfinder.PathfinderAbstract;

public class lN
extends Pathfinder {
    private final int bOU;
    private final PathPoint[] bOV = new PathPoint[32];
    private final lK bOW;
    private final Path bOX = new Path();
    private static final /* synthetic */ String bOY;

    public lN(lK lK2, int n2) {
        super((PathfinderAbstract)lK2, n2);
        this.bOW = lK2;
        this.bOU = n2;
    }

    private PathEntity a(PathPoint pathPoint, Map<PathDestination, BlockPosition> map, float f2, int n2, float f3) {
        Object object;
        GameProfilerFiller gameProfilerFiller = Profiler.a();
        gameProfilerFiller.a(bOY);
        gameProfilerFiller.a(MetricCategory.a);
        Set<PathDestination> set = map.keySet();
        pathPoint.e = 0.0f;
        pathPoint.g = pathPoint.f = this.a(pathPoint, set);
        this.bOX.a();
        this.bOX.a(pathPoint);
        ImmutableSet immutableSet = ImmutableSet.of();
        int n3 = 0;
        HashSet hashSet = Sets.newHashSetWithExpectedSize((int)set.size());
        int n4 = (int)((float)this.bOU * f3);
        while (!this.bOX.e() && ++n3 < n4) {
            object = this.bOX.c();
            ((PathPoint)object).i = true;
            for (PathDestination pathDestination2 : set) {
                if (!(object.d((PathPoint)pathDestination2) <= (float)n2)) continue;
                pathDestination2.e();
                hashSet.add(pathDestination2);
            }
            if (!hashSet.isEmpty()) break;
            if (object.a(pathPoint) >= f2) continue;
            int n5 = this.bOW.a(this.bOV, (PathPoint)object);
            for (int i2 = 0; i2 < n5; ++i2) {
                PathPoint pathPoint2 = this.bOV[i2];
                float f4 = this.a((PathPoint)object, pathPoint2);
                pathPoint2.j = ((PathPoint)object).j + f4;
                float f5 = ((PathPoint)object).e + f4 + pathPoint2.k;
                if (!(pathPoint2.j < f2) || pathPoint2.c() && !(f5 < pathPoint2.e)) continue;
                pathPoint2.h = object;
                pathPoint2.e = f5;
                pathPoint2.f = this.a(pathPoint2, set) * 1.5f;
                if (pathPoint2.c()) {
                    this.bOX.a(pathPoint2, pathPoint2.e + pathPoint2.f);
                    continue;
                }
                pathPoint2.g = pathPoint2.e + pathPoint2.f;
                this.bOX.a(pathPoint2);
            }
        }
        object = !hashSet.isEmpty() ? hashSet.stream().map(pathDestination -> this.a(pathDestination.d(), (BlockPosition)map.get(pathDestination), true)).min(Comparator.comparingInt(PathEntity::e)) : this.getFallbackDestinations(map, set);
        gameProfilerFiller.c();
        if (((Optional)object).isEmpty()) {
            return null;
        }
        PathEntity pathEntity = (PathEntity)((Optional)object).get();
        return pathEntity;
    }

    public PathEntity findPath(ChunkCache chunkCache, EntityLiving entityLiving, Set<BlockPosition> set, float f2, int n2, float f3) {
        this.bOX.a();
        this.bOW.prepare(chunkCache, entityLiving);
        PathPoint pathPoint = this.bOW.a();
        if (pathPoint == null) {
            return null;
        }
        Map<PathDestination, BlockPosition> map = set.stream().collect(Collectors.toMap(blockPosition -> this.bOW.a(blockPosition.u(), blockPosition.v(), blockPosition.w()), Function.identity()));
        PathEntity pathEntity = this.a(pathPoint, map, f2, n2, f3);
        this.bOW.b();
        return pathEntity;
    }

    public PathEntity a(ChunkCache chunkCache, EntityInsentient entityInsentient, Set<BlockPosition> set, float f2, int n2, float f3) {
        this.bOX.a();
        this.bOW.a(chunkCache, entityInsentient);
        PathPoint pathPoint = this.bOW.a();
        if (pathPoint == null) {
            return null;
        }
        Map<PathDestination, BlockPosition> map = set.stream().collect(Collectors.toMap(blockPosition -> this.bOW.a(blockPosition.u(), blockPosition.v(), blockPosition.w()), Function.identity()));
        PathEntity pathEntity = this.a(pathPoint, map, f2, n2, f3);
        this.bOW.b();
        return pathEntity;
    }

    private float a(PathPoint pathPoint, Set<PathDestination> set) {
        float f2 = Float.MAX_VALUE;
        for (PathDestination pathDestination : set) {
            float f3 = pathPoint.a((PathPoint)pathDestination);
            pathDestination.a(f3, pathPoint);
            f2 = Math.min(f3, f2);
        }
        return f2;
    }

    public Optional<PathEntity> getFallbackDestinations(Map<PathDestination, BlockPosition> map, Set<PathDestination> set) {
        if (gw.DISABLE_MC_NAVIGATION_FALLBACK.asBoolean()) {
            return Optional.empty();
        }
        return set.stream().map(pathDestination -> this.a(pathDestination.d(), (BlockPosition)map.get(pathDestination), false)).min(Comparator.comparingDouble(PathEntity::m).thenComparingInt(PathEntity::e));
    }

    private PathEntity a(PathPoint pathPoint, BlockPosition blockPosition, boolean bl2) {
        ArrayList<PathPoint> arrayList = new ArrayList<PathPoint>();
        PathPoint pathPoint2 = pathPoint;
        arrayList.add(0, pathPoint);
        while (pathPoint2.h != null) {
            pathPoint2 = pathPoint2.h;
            arrayList.add(0, pathPoint2);
        }
        return new PathEntity(arrayList, blockPosition, bl2);
    }

    static {
        bOY = nL.h("494GhZNY9so4", -1993601533);
    }
}

