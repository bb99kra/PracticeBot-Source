/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.hpastar;

import com.google.common.collect.ImmutableList;
import com.sheldera.nexusnpc.api.astar.Agent;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.hpastar.AStarSolution;
import com.sheldera.nexusnpc.api.hpastar.HPACluster;
import com.sheldera.nexusnpc.api.hpastar.HPAGraph;
import com.sheldera.nexusnpc.api.hpastar.HPAGraph$LocalPathNode;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphAStarNode;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphEdge;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphEdge$EdgeType;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphNode;
import com.sheldera.nexusnpc.api.npc.NPC;
import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collectors;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

class HPAGraph$LazyHPAPath
extends Path {
    private int aDR = 1;
    private final List<HPAGraphAStarNode> aDS;
    private final List<Vector> aDT = new ArrayList<Vector>();
    private final HPAGraph aDU;
    private int index = 0;

    HPAGraph$LazyHPAPath(AStarSolution aStarSolution, HPAGraph hPAGraph) {
        super(Collections.emptyList());
        this.aDU = hPAGraph;
        List<Object> list = this.aDS = aStarSolution.aCQ == null ? Collections.emptyList() : aStarSolution.aCQ;
        if (!this.aDS.isEmpty()) {
            this.aDT.add(this.aDS.get((int)0).aEc.mR());
        }
    }

    private void i(Vector vector) {
        Vector vector2 = this.aDT.get(this.aDT.size() - 1);
        if (!vector2.equals((Object)vector)) {
            this.aDT.add(vector);
        }
    }

    private void mN() {
        while (this.aDR < this.aDS.size()) {
            this.mO();
        }
    }

    private void mO() {
        HPAGraphAStarNode hPAGraphAStarNode;
        HPAGraphEdge hPAGraphEdge;
        if ((hPAGraphEdge = (hPAGraphAStarNode = this.aDS.get(this.aDR++)).mP()) != null && hPAGraphEdge.aEh == HPAGraphEdge$EdgeType.INTRA) {
            for (Vector vector : this.a(hPAGraphEdge.aEf, hPAGraphEdge.aEg)) {
                this.i(vector);
            }
        } else {
            this.i(hPAGraphAStarNode.aEc.mR());
        }
    }

    private void L(int n2) {
        while (this.aDT.size() <= n2 && this.aDR < this.aDS.size()) {
            this.mO();
        }
    }

    @Override
    public List<Block> b(World world) {
        this.mN();
        return this.aDT.stream().map(vector -> world.getBlockAt(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ())).collect(Collectors.toList());
    }

    @Override
    public Vector ka() {
        this.L(this.index);
        return this.aDT.get(this.index);
    }

    @Override
    public Iterable<Vector> getPath() {
        this.mN();
        return new ArrayList<Vector>(this.aDT);
    }

    private List<Vector> a(HPAGraphNode hPAGraphNode, HPAGraphNode hPAGraphNode2) {
        if (hPAGraphNode.equals(hPAGraphNode2)) {
            return ImmutableList.of((Object)hPAGraphNode.mR());
        }
        HPACluster hPACluster = this.aDU.a(0, hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm);
        if (hPACluster == null || !hPACluster.t(hPAGraphNode2.aEk, hPAGraphNode2.aEl, hPAGraphNode2.aEm)) {
            hPACluster = this.aDU.a(0, hPAGraphNode2.aEk, hPAGraphNode2.aEl, hPAGraphNode2.aEm);
        }
        if (hPACluster == null || !hPACluster.t(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm) || !hPACluster.t(hPAGraphNode2.aEk, hPAGraphNode2.aEl, hPAGraphNode2.aEm)) {
            return ImmutableList.of((Object)hPAGraphNode.mR(), (Object)hPAGraphNode2.mR());
        }
        Long2FloatOpenHashMap long2FloatOpenHashMap = new Long2FloatOpenHashMap();
        Long2FloatOpenHashMap long2FloatOpenHashMap2 = new Long2FloatOpenHashMap();
        long2FloatOpenHashMap.defaultReturnValue(Float.POSITIVE_INFINITY);
        long2FloatOpenHashMap2.defaultReturnValue(Float.POSITIVE_INFINITY);
        PriorityQueue<HPAGraph$LocalPathNode> priorityQueue = new PriorityQueue<HPAGraph$LocalPathNode>();
        HPAGraph$LocalPathNode hPAGraph$LocalPathNode = new HPAGraph$LocalPathNode(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm, 0.0f, HPAGraph.a(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm, hPAGraphNode2.aEk, hPAGraphNode2.aEl, hPAGraphNode2.aEm), null);
        priorityQueue.add(hPAGraph$LocalPathNode);
        long2FloatOpenHashMap.put(HPAGraph.w(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm), 0.0f);
        while (!priorityQueue.isEmpty()) {
            HPAGraph$LocalPathNode hPAGraph$LocalPathNode2 = (HPAGraph$LocalPathNode)priorityQueue.poll();
            long l2 = HPAGraph.w(hPAGraph$LocalPathNode2.aDY, hPAGraph$LocalPathNode2.aDZ, hPAGraph$LocalPathNode2.aEa);
            float f2 = long2FloatOpenHashMap.get(l2);
            if (!Float.isFinite(f2) || hPAGraph$LocalPathNode2.aDV > f2) continue;
            if (hPAGraph$LocalPathNode2.aDY == hPAGraphNode2.aEk && hPAGraph$LocalPathNode2.aDZ == hPAGraphNode2.aEl && hPAGraph$LocalPathNode2.aEa == hPAGraphNode2.aEm) {
                ArrayList<Vector> arrayList = new ArrayList<Vector>();
                while (hPAGraph$LocalPathNode2 != null) {
                    arrayList.add(new Vector(hPAGraph$LocalPathNode2.aDY, hPAGraph$LocalPathNode2.aDZ, hPAGraph$LocalPathNode2.aEa));
                    hPAGraph$LocalPathNode2 = hPAGraph$LocalPathNode2.aDX;
                }
                Collections.reverse(arrayList);
                return arrayList;
            }
            if (hPAGraph$LocalPathNode2.aDY != hPAGraphNode.aEk || hPAGraph$LocalPathNode2.aDZ != hPAGraphNode.aEl || hPAGraph$LocalPathNode2.aEa != hPAGraphNode.aEm) {
                long2FloatOpenHashMap2.put(l2, hPAGraph$LocalPathNode2.aDV);
            }
            long2FloatOpenHashMap.remove(l2);
            for (int i2 = 0; i2 < HPAGraph.aDD.length; ++i2) {
                long l3;
                float f3;
                float f4;
                boolean bl2;
                int n2 = hPAGraph$LocalPathNode2.aDY + HPAGraph.aDD[i2][0];
                int n3 = hPAGraph$LocalPathNode2.aDZ + HPAGraph.aDD[i2][1];
                int n4 = hPAGraph$LocalPathNode2.aEa + HPAGraph.aDD[i2][2];
                if (!hPACluster.t(n2, n3, n4)) continue;
                boolean bl3 = bl2 = n2 == hPAGraphNode2.aEk && n3 == hPAGraphNode2.aEl && n4 == hPAGraphNode2.aEm;
                if (!bl2 && !this.aDU.x(n2, n3, n4) || (f4 = hPAGraph$LocalPathNode2.aDV + HPAGraph.aDC[i2]) >= (f3 = long2FloatOpenHashMap2.get(l3 = HPAGraph.w(n2, n3, n4)))) continue;
                if (Float.isFinite(f3)) {
                    long2FloatOpenHashMap2.remove(l3);
                }
                if (f4 >= long2FloatOpenHashMap.get(l3)) continue;
                HPAGraph$LocalPathNode hPAGraph$LocalPathNode3 = new HPAGraph$LocalPathNode(n2, n3, n4, f4, HPAGraph.a(n2, n3, n4, hPAGraphNode2.aEk, hPAGraphNode2.aEl, hPAGraphNode2.aEm), hPAGraph$LocalPathNode2);
                long2FloatOpenHashMap.put(l3, hPAGraph$LocalPathNode3.aDV);
                priorityQueue.add(hPAGraph$LocalPathNode3);
            }
        }
        return ImmutableList.of((Object)hPAGraphNode.mR(), (Object)hPAGraphNode2.mR());
    }

    @Override
    public boolean jY() {
        this.L(this.index);
        return this.aDR >= this.aDS.size() && this.index >= this.aDT.size();
    }

    @Override
    public void run(NPC nPC) {
    }

    @Override
    public String toString() {
        this.mN();
        return this.aDT.toString();
    }

    @Override
    public void a(Agent agent) {
        if (this.jY()) {
            return;
        }
        ++this.index;
    }
}

