/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap
 *  it.unimi.dsi.fastutil.longs.LongCollection
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  org.bukkit.Location
 */
package com.sheldera.nexusnpc.api.hpastar;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.astar.Plan;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.hpastar.AStarSolution;
import com.sheldera.nexusnpc.api.hpastar.HPACluster;
import com.sheldera.nexusnpc.api.hpastar.HPACluster$Direction;
import com.sheldera.nexusnpc.api.hpastar.HPAGraph$LazyHPAPath;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphAStarNode;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphEdge;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphNode;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.bg;
import com.sheldera.practicebot.x.bj;
import com.sheldera.practicebot.x.bk;
import com.sheldera.practicebot.x.nL;
import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import org.bukkit.Location;

public class HPAGraph {
    private final BlockSource aDr;
    public List<List<HPACluster>> aDs = new ArrayList<List<HPACluster>>();
    private final int aDt;
    private final int aDu;
    private final int aDv;
    private final LongOpenHashSet aDw = new LongOpenHashSet();
    private final LongOpenHashSet aDx = new LongOpenHashSet();
    private final List<bg<HPACluster>> aDy = new ArrayList<bg<HPACluster>>();
    private static final int aDz = 8;
    private static final int aDA = 16;
    private static final float aDB;
    static final float[] aDC;
    static final int[][] aDD;
    private static final int aDE = 64;
    private static final int aDF = 3;
    private static final int aDG = 255;
    private static final /* synthetic */ String aDH;
    private static final /* synthetic */ String aDI;
    private static final /* synthetic */ String aDJ;
    private static final /* synthetic */ String aDK;
    private static final /* synthetic */ String aDL;
    private static final /* synthetic */ String aDM;
    private static final /* synthetic */ String aDN;
    private static final /* synthetic */ String aDO;
    private static final /* synthetic */ String aDP;
    private static final /* synthetic */ String aDQ;

    public HPAGraph(BlockSource blockSource, int n2, int n3, int n4) {
        this.aDr = blockSource;
        this.aDt = n2;
        this.aDu = n3;
        this.aDv = n4;
        while (this.aDs.size() <= 3) {
            this.aDs.add(new ArrayList());
            if (this.aDs.size() == this.aDy.size()) continue;
            this.aDy.add(bg.n(3));
        }
    }

    public void ab(int n2, int n3) {
        Object object;
        int n4;
        int n5 = Math.floorDiv(n2 - this.aDt, 64);
        long l2 = HPAGraph.ag(n5, n4 = Math.floorDiv(n3 - this.aDv, 64));
        if (this.aDx.contains(l2)) {
            Messaging.d(aDH, n5, n4);
            return;
        }
        int n6 = n5 * 64 + this.aDt;
        int n7 = n4 * 64 + this.aDv;
        bg<HPACluster> bg2 = this.aDy.get(0);
        Messaging.d(aDI, n6, n7);
        ArrayList<HPACluster> arrayList = new ArrayList<HPACluster>();
        int n8 = 16;
        int n9 = 8;
        for (int i2 = 0; i2 <= 255; i2 += n9) {
            for (int i3 = 0; i3 < 64; i3 += n8) {
                for (int i4 = 0; i4 < 64; i4 += n8) {
                    object = new HPACluster(this, 0, n8, n9, n6 + i3, i2, n7 + i4);
                    if (!((HPACluster)object).mK()) continue;
                    arrayList.add((HPACluster)object);
                    bg2.b(new long[]{((HPACluster)object).aCT, ((HPACluster)object).aCU, ((HPACluster)object).aCV}, new long[]{((HPACluster)object).aCT + n8, ((HPACluster)object).aCU + n9, ((HPACluster)object).aCV + n8}, (HPACluster)object);
                    Messaging.d(object);
                }
            }
        }
        HashSet hashSet = new HashSet(arrayList);
        for (HPACluster hPACluster : arrayList) {
            object = bg2.k(new long[]{hPACluster.aCT - n8, hPACluster.aCU - n9, hPACluster.aCV - n8}, new long[]{hPACluster.aCT + n8, hPACluster.aCU + n9, hPACluster.aCV + n8});
            while (((bj)object).hasNext()) {
                HPACluster hPACluster2 = (HPACluster)((bj)object).ak();
                if (hPACluster2 == hPACluster || hashSet.contains(hPACluster2) && (hPACluster.aCT > hPACluster2.aCT || hPACluster.aCT == hPACluster2.aCT && (hPACluster.aCU > hPACluster2.aCU || hPACluster.aCU == hPACluster2.aCU && hPACluster.aCV > hPACluster2.aCV))) continue;
                int n10 = hPACluster2.aCT - hPACluster.aCT;
                int n11 = hPACluster2.aCU - hPACluster.aCU;
                int n12 = hPACluster2.aCV - hPACluster.aCV;
                if (n10 == n8 && n11 == 0 && n12 == 0) {
                    hPACluster.a(hPACluster2, HPACluster$Direction.EAST);
                    Messaging.d(aDJ, hPACluster, hPACluster2);
                    continue;
                }
                if (n10 == -n8 && n11 == 0 && n12 == 0) {
                    hPACluster.a(hPACluster2, HPACluster$Direction.WEST);
                    Messaging.d(aDJ, hPACluster, hPACluster2);
                    continue;
                }
                if (n12 == n8 && n10 == 0 && n11 == 0) {
                    hPACluster.a(hPACluster2, HPACluster$Direction.NORTH);
                    Messaging.d(aDJ, hPACluster, hPACluster2);
                    continue;
                }
                if (n12 == -n8 && n10 == 0 && n11 == 0) {
                    hPACluster.a(hPACluster2, HPACluster$Direction.SOUTH);
                    Messaging.d(aDJ, hPACluster, hPACluster2);
                    continue;
                }
                if (n11 == n9 && n10 == 0 && n12 == 0) {
                    hPACluster.a(hPACluster2, HPACluster$Direction.UP);
                    Messaging.d(aDJ, hPACluster, hPACluster2);
                    continue;
                }
                if (n11 == -n9 && n10 == 0 && n12 == 0) {
                    hPACluster.a(hPACluster2, HPACluster$Direction.DOWN);
                    Messaging.d(aDJ, hPACluster, hPACluster2);
                    continue;
                }
                if (Math.abs(n10) != n8 || Math.abs(n12) != n8 || n11 != 0) continue;
                hPACluster.a(hPACluster2, Integer.signum(n10), Integer.signum(n12), aDB);
                Messaging.d(aDK, hPACluster, hPACluster2);
            }
        }
        for (HPACluster hPACluster : arrayList) {
            hPACluster.mJ();
        }
        this.aDs.get(0).addAll(arrayList);
        for (int i5 = 1; i5 <= 3; ++i5) {
            arrayList = new ArrayList();
            n8 = 16 << i5;
            n9 = 8 << i5;
            for (int i6 = 0; i6 <= 255; i6 += n9) {
                for (int i7 = 0; i7 < 64; i7 += n8) {
                    for (int i8 = 0; i8 < 64; i8 += n8) {
                        HPACluster hPACluster = new HPACluster(this, i5, n8, n9, n6 + i7, i6, n7 + i8);
                        ArrayList arrayList2 = Lists.newArrayList(this.aDy.get(i5 - 1).j(new long[]{hPACluster.aCT, hPACluster.aCU, hPACluster.aCV}, new long[]{hPACluster.aCT + n8, hPACluster.aCU + n9, hPACluster.aCV + n8}));
                        if (arrayList2.size() == 0) continue;
                        hPACluster.h(arrayList2);
                        this.aDy.get(i5).b(new long[]{hPACluster.aCT, hPACluster.aCU, hPACluster.aCV}, new long[]{hPACluster.aCT + n8, hPACluster.aCU + n9, hPACluster.aCV + n8}, hPACluster);
                        Messaging.d(hPACluster);
                        arrayList.add(hPACluster);
                    }
                }
            }
            this.aDs.get(i5).addAll(arrayList);
        }
        this.aDx.add(l2);
    }

    public synchronized void mL() {
        if (this.aDw.isEmpty()) {
            return;
        }
        LongOpenHashSet longOpenHashSet = new LongOpenHashSet((LongCollection)this.aDx);
        longOpenHashSet.addAll((LongCollection)this.aDw);
        this.aDw.clear();
        this.a(longOpenHashSet);
    }

    private void mM() {
        for (int i2 = 0; i2 <= 3; ++i2) {
            this.aDs.set(i2, new ArrayList());
            this.aDy.set(i2, bg.n(3));
        }
        this.aDx.clear();
    }

    public Plan b(Location location, Location location2) {
        ArrayList<HPACluster> arrayList = new ArrayList<HPACluster>();
        HPAGraphNode hPAGraphNode = new HPAGraphNode(location.getBlockX(), location.getBlockY(), location.getBlockZ());
        HPAGraphNode hPAGraphNode2 = new HPAGraphNode(location2.getBlockX(), location2.getBlockY(), location2.getBlockZ());
        HPACluster hPACluster = this.a(0, hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm);
        HPACluster hPACluster2 = this.a(0, hPAGraphNode2.aEk, hPAGraphNode2.aEl, hPAGraphNode2.aEm);
        if (hPACluster == null || hPACluster2 == null) {
            Path path = new Path(Collections.emptyList());
            Messaging.d(aDL, location, aDM, location2, aDN);
            return path;
        }
        hPACluster.b(hPAGraphNode);
        arrayList.add(hPACluster);
        if (hPACluster2 != hPACluster) {
            hPACluster2.b(hPAGraphNode2);
            arrayList.add(hPACluster2);
        } else if (!hPAGraphNode2.equals(hPAGraphNode)) {
            hPACluster.b(hPAGraphNode2);
        }
        AStarSolution aStarSolution = this.a(hPAGraphNode, hPAGraphNode2, 0);
        Messaging.d(aDO, location, aDM, location2, aDP, Float.valueOf(aStarSolution.aCP));
        for (HPACluster hPACluster3 : arrayList) {
            hPACluster3.a(hPAGraphNode, hPAGraphNode2);
        }
        HPAGraph$LazyHPAPath hPAGraph$LazyHPAPath = new HPAGraph$LazyHPAPath(aStarSolution, this);
        Messaging.d(aDQ, location, aDM, location2, aDP, Float.valueOf(aStarSolution.aCP));
        return hPAGraph$LazyHPAPath;
    }

    HPACluster a(int n2, int n3, int n4, int n5) {
        bk<HPACluster> bk2 = this.aDy.get(n2).k(new long[]{n3, n4, n5}, new long[]{n3, n4, n5});
        return bk2.hasNext() ? (HPACluster)bk2.next() : null;
    }

    public void ac(int n2, int n3) {
        LongOpenHashSet longOpenHashSet = new LongOpenHashSet((LongCollection)this.aDx);
        longOpenHashSet.add(this.af(n2, n3));
        this.a(longOpenHashSet);
    }

    public synchronized void ad(int n2, int n3) {
        this.aDw.add(this.af(n2, n3));
    }

    public synchronized void ae(int n2, int n3) {
        this.ad(n2 << 4, n3 << 4);
    }

    AStarSolution a(HPAGraphNode hPAGraphNode, HPAGraphNode hPAGraphNode2, int n2) {
        if (hPAGraphNode.equals(hPAGraphNode2)) {
            return new AStarSolution(Lists.newArrayList((Object[])new HPAGraphAStarNode[]{new HPAGraphAStarNode(hPAGraphNode, null)}), 0.0f);
        }
        Long2FloatOpenHashMap long2FloatOpenHashMap = new Long2FloatOpenHashMap();
        Long2FloatOpenHashMap long2FloatOpenHashMap2 = new Long2FloatOpenHashMap();
        long2FloatOpenHashMap.defaultReturnValue(Float.POSITIVE_INFINITY);
        long2FloatOpenHashMap2.defaultReturnValue(Float.POSITIVE_INFINITY);
        PriorityQueue<HPAGraphAStarNode> priorityQueue = new PriorityQueue<HPAGraphAStarNode>();
        HPAGraphAStarNode hPAGraphAStarNode = new HPAGraphAStarNode(hPAGraphNode, null);
        priorityQueue.add(hPAGraphAStarNode);
        long2FloatOpenHashMap.put(HPAGraph.w(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm), hPAGraphAStarNode.atf);
        while (!priorityQueue.isEmpty()) {
            HPAGraphAStarNode hPAGraphAStarNode2 = (HPAGraphAStarNode)priorityQueue.poll();
            long l2 = HPAGraph.w(hPAGraphAStarNode2.aEc.aEk, hPAGraphAStarNode2.aEc.aEl, hPAGraphAStarNode2.aEc.aEm);
            float f2 = long2FloatOpenHashMap.get(l2);
            if (!Float.isFinite(f2) || hPAGraphAStarNode2.atf > f2) continue;
            List<HPAGraphEdge> list = hPAGraphAStarNode2.aEc.M(n2);
            if (hPAGraphNode != hPAGraphAStarNode2.aEc) {
                long2FloatOpenHashMap2.put(l2, hPAGraphAStarNode2.atf);
            }
            long2FloatOpenHashMap.remove(l2);
            for (HPAGraphEdge hPAGraphEdge : list) {
                float f3 = hPAGraphAStarNode2.atf + hPAGraphEdge.aEi;
                long l3 = HPAGraph.w(hPAGraphEdge.aEg.aEk, hPAGraphEdge.aEg.aEl, hPAGraphEdge.aEg.aEm);
                float f4 = long2FloatOpenHashMap2.get(l3);
                if (f3 >= f4) continue;
                if (Float.isFinite(f4)) {
                    long2FloatOpenHashMap2.remove(l3);
                }
                if (f3 >= long2FloatOpenHashMap.get(l3)) continue;
                HPAGraphAStarNode hPAGraphAStarNode3 = new HPAGraphAStarNode(hPAGraphEdge.aEg, hPAGraphEdge);
                hPAGraphAStarNode3.aEd = hPAGraphAStarNode2;
                hPAGraphAStarNode3.atf = f3;
                hPAGraphAStarNode3.atg = HPAGraph.a(hPAGraphEdge.aEg.aEk, hPAGraphEdge.aEg.aEl, hPAGraphEdge.aEg.aEm, hPAGraphNode2.aEk, hPAGraphNode2.aEl, hPAGraphNode2.aEm);
                if (hPAGraphEdge.aEg.equals(hPAGraphNode2)) {
                    return new AStarSolution(hPAGraphAStarNode3.mQ(), hPAGraphAStarNode3.atf);
                }
                long2FloatOpenHashMap.put(l3, hPAGraphAStarNode3.atf);
                priorityQueue.add(hPAGraphAStarNode3);
            }
        }
        return new AStarSolution(null, Float.POSITIVE_INFINITY);
    }

    private long af(int n2, int n3) {
        return HPAGraph.ag(Math.floorDiv(n2 - this.aDt, 64), Math.floorDiv(n3 - this.aDv, 64));
    }

    private void a(LongOpenHashSet longOpenHashSet) {
        this.mM();
        LongIterator longIterator = longOpenHashSet.iterator();
        while (longIterator.hasNext()) {
            long l2 = longIterator.nextLong();
            this.ab((int)(l2 >> 32) * 64 + this.aDt, (int)l2 * 64 + this.aDv);
        }
    }

    public boolean x(int n2, int n3, int n4) {
        if (!(this.aDr.B(n3 - 1) && this.aDr.B(n3) && this.aDr.B(n3 + 1))) {
            return false;
        }
        return MinecraftBlockExaminer.a(this.aDr.q(n2, n3, n4)) && MinecraftBlockExaminer.a(this.aDr.q(n2, n3 + 1, n4)) && MinecraftBlockExaminer.e(this.aDr.q(n2, n3 - 1, n4));
    }

    static float a(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = n2 - n5;
        int n9 = n3 - n6;
        int n10 = n4 - n7;
        return (float)Math.sqrt(n8 * n8 + n9 * n9 + n10 * n10);
    }

    static long w(int n2, int n3, int n4) {
        return ((long)n2 & 0x3FFFFFFL) << 34 | ((long)n4 & 0x3FFFFFFL) << 8 | (long)n3 & 0xFFL;
    }

    private static long ag(int n2, int n3) {
        return (long)n2 << 32 ^ (long)n3 & 0xFFFFFFFFL;
    }

    static {
        int n2;
        int n3;
        aDH = nL.h("DeS2DjKlZiGlKws4UZSPlEePKt3ehh1QohxCUkbGyxQriQ==", -1908121267);
        aDI = nL.h("M/adzEwxc+qtBtVqFXjAWVIxG7u15g==", -571799952);
        aDJ = nL.h("wk9iP2ZghDEF", 1120628813);
        aDK = nL.h("rUJn75EhRw2nbQM95pM1VU2X", 749211995);
        aDL = nL.h("a1nq4eHkjJA4t4oKC7ezz3zS1tbf7uaI", -650947731);
        aDM = nL.h("47A=", 1944986773);
        aDN = nL.h("XOqmiMntFfHv0rHM4KiVCQ8=", -1146526395);
        aDO = nL.h("Ex0bLK4VoZY=", 2126502964);
        aDP = nL.h("8w==", 558246938);
        aDQ = nL.h("Yp/HyXtOjpihUmzgUhPsT4BZ", 1853982780);
        aDB = (float)Math.sqrt(2.0);
        int[][] nArray = new int[26][3];
        int n4 = 0;
        for (int i2 = -1; i2 <= 1; ++i2) {
            for (n3 = -1; n3 <= 1; ++n3) {
                for (n2 = -1; n2 <= 1; ++n2) {
                    if (i2 == 0 && n3 == 0 && n2 == 0) continue;
                    nArray[n4][0] = i2;
                    nArray[n4][1] = n3;
                    nArray[n4][2] = n2;
                    ++n4;
                }
            }
        }
        aDD = nArray;
        float[] fArray = new float[aDD.length];
        for (n3 = 0; n3 < aDD.length; ++n3) {
            n2 = aDD[n3][0];
            int n5 = aDD[n3][1];
            int n6 = aDD[n3][2];
            fArray[n3] = (float)Math.sqrt(n2 * n2 + n5 * n5 + n6 * n6);
        }
        aDC = fArray;
    }
}

