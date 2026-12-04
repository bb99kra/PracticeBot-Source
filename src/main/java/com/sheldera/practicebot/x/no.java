/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.level.PathNavigationRegion
 *  net.minecraft.world.level.pathfinder.BinaryHeap
 *  net.minecraft.world.level.pathfinder.Node
 *  net.minecraft.world.level.pathfinder.NodeEvaluator
 *  net.minecraft.world.level.pathfinder.Path
 *  net.minecraft.world.level.pathfinder.PathFinder
 *  net.minecraft.world.level.pathfinder.Target
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.nl;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.pathfinder.BinaryHeap;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.Target;

public class no
extends PathFinder {
    private final int bWT;
    private final Node[] bWU = new Node[32];
    private final nl bWV;
    private final BinaryHeap bWW = new BinaryHeap();

    public no(nl nl2, int n2) {
        super((NodeEvaluator)nl2, n2);
        this.bWV = nl2;
        this.bWT = n2;
    }

    /*
     * Could not resolve type clashes
     */
    private Path a(Node node, List<Map.Entry<Target, BlockPos>> list, float f2, int n2, float f3) {
        Comparator<Path> comparator;
        int n3;
        Node node2;
        node.g = 0.0f;
        node.f = node.h = this.a(node, list);
        this.bWW.clear();
        this.bWW.insert(node);
        int n4 = 0;
        ArrayList arrayList = Lists.newArrayListWithExpectedSize((int)list.size());
        int n5 = (int)((float)this.bWT * f3);
        while (!this.bWW.isEmpty() && ++n4 < n5) {
            Map.Entry<Target, BlockPos> entry;
            node2 = this.bWW.pop();
            node2.closed = true;
            int n6 = list.size();
            for (n3 = 0; n3 < n6; ++n3) {
                entry = list.get(n3);
                Target target = (Target)entry.getKey();
                if (!(node2.distanceManhattan((Node)target) <= (float)n2)) continue;
                target.setReached();
                arrayList.add(entry);
            }
            if (!arrayList.isEmpty()) break;
            if (node2.distanceTo(node) >= f2) continue;
            n3 = this.bWV.getNeighbors(this.bWU, node2);
            for (n6 = 0; n6 < n3; ++n6) {
                entry = this.bWU[n6];
                float f4 = this.distance(node2, (Node)entry);
                ((Node)entry).walkedDistance = node2.walkedDistance + f4;
                float f5 = node2.g + f4 + ((Node)entry).costMalus;
                if (!(((Node)entry).walkedDistance < f2) || entry.inOpenSet() && !(f5 < ((Node)entry).g)) continue;
                ((Node)entry).cameFrom = node2;
                ((Node)entry).g = f5;
                ((Node)entry).h = this.a((Node)entry, list) * 1.5f;
                if (entry.inOpenSet()) {
                    this.bWW.changeCost((Node)entry, ((Node)entry).g + ((Node)entry).h);
                    continue;
                }
                ((Node)entry).f = ((Node)entry).g + ((Node)entry).h;
                this.bWW.insert((Node)entry);
            }
        }
        node2 = null;
        n3 = arrayList.isEmpty();
        Comparator<Path> comparator2 = comparator = n3 != 0 ? Comparator.comparingInt(Path::getNodeCount) : Comparator.comparingDouble(Path::getDistToTarget).thenComparingInt(Path::getNodeCount);
        for (Target target : n3 == 0 ? list : (gw.DISABLE_MC_NAVIGATION_FALLBACK.asBoolean() ? List.of() : arrayList)) {
            Path path = this.a(target.getKey().getBestNode(), (BlockPos)target.getValue(), n3 == 0);
            if (node2 != null && comparator.compare(path, (Path)node2) >= 0) continue;
            node2 = path;
        }
        return node2;
    }

    public Path findPath(PathNavigationRegion pathNavigationRegion, LivingEntity livingEntity, Set<BlockPos> set, float f2, int n2, float f3) {
        BlockPos blockPos2;
        this.bWW.clear();
        this.bWV.prepare(pathNavigationRegion, livingEntity);
        Node node = this.bWV.getStart();
        if (node == null) {
            return null;
        }
        ArrayList arrayList = Lists.newArrayList();
        for (BlockPos blockPos2 : set) {
            arrayList.add(new AbstractMap.SimpleEntry<Target, BlockPos>(this.bWV.getTarget(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ()), blockPos2));
        }
        blockPos2 = this.a(node, arrayList, f2, n2, f3);
        this.bWV.done();
        return blockPos2;
    }

    public Path findPath(PathNavigationRegion pathNavigationRegion, Mob mob, Set<BlockPos> set, float f2, int n2, float f3) {
        BlockPos blockPos2;
        this.bWW.clear();
        this.bWV.prepare(pathNavigationRegion, mob);
        Node node = this.bWV.getStart();
        if (node == null) {
            return null;
        }
        ArrayList arrayList = Lists.newArrayList();
        for (BlockPos blockPos2 : set) {
            arrayList.add(new AbstractMap.SimpleEntry<Target, BlockPos>(this.bWV.getTarget(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ()), blockPos2));
        }
        blockPos2 = this.a(node, arrayList, f2, n2, f3);
        this.bWV.done();
        return blockPos2;
    }

    private float a(Node node, List<Map.Entry<Target, BlockPos>> list) {
        float f2 = Float.MAX_VALUE;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            Target target = list.get(i2).getKey();
            float f3 = node.distanceTo((Node)target);
            target.updateBest(f3, node);
            f2 = Math.min(f3, f2);
        }
        return f2;
    }

    private Path a(Node node, BlockPos blockPos, boolean bl2) {
        ArrayList<Node> arrayList = new ArrayList<Node>();
        Node node2 = node;
        arrayList.add(0, node);
        while (node2.cameFrom != null) {
            node2 = node2.cameFrom;
            arrayList.add(0, node2);
        }
        return new Path(arrayList, blockPos, bl2);
    }
}

