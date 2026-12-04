/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 */
package com.sheldera.nexusnpc.api.hpastar;

import com.sheldera.nexusnpc.api.hpastar.HPACluster$Direction;
import com.sheldera.nexusnpc.api.hpastar.HPACluster$GraphFrontierNode;
import com.sheldera.nexusnpc.api.hpastar.HPACluster$IntraFrontierNode;
import com.sheldera.nexusnpc.api.hpastar.HPAEntrance;
import com.sheldera.nexusnpc.api.hpastar.HPAGraph;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphEdge;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphEdge$EdgeType;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphNode;
import com.sheldera.practicebot.x.nL;
import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class HPACluster {
    final int aCR;
    final int aCS;
    final int aCT;
    final int aCU;
    final int aCV;
    private final HPAGraph aCW;
    private boolean aCX;
    private final int level;
    private final List<HPAGraphNode> aCY = new ArrayList<HPAGraphNode>();
    private final Long2ObjectOpenHashMap<HPAGraphNode> aCZ = new Long2ObjectOpenHashMap();
    private final byte[] aDa;
    private static final float[] aDb;
    private static final int[][] aDc;
    private static final float aDd;
    private static final /* synthetic */ String aDe;
    private static final /* synthetic */ String aDf;
    private static final /* synthetic */ String aDg;
    private static final /* synthetic */ String aDh;
    private static final /* synthetic */ String aDi;

    public HPACluster(HPAGraph hPAGraph, int n2, int n3, int n4, int n5, int n6, int n7) {
        this.aCW = hPAGraph;
        this.level = n2;
        this.aCS = n3;
        this.aCR = n4;
        this.aCT = n5;
        this.aCU = n6;
        this.aCV = n7;
        this.aDa = new byte[n3 * n4 * n3];
        Arrays.fill(this.aDa, (byte)-1);
    }

    private HPAGraphNode[] a(HPAEntrance hPAEntrance) {
        if (hPAEntrance.aDq == hPAEntrance.aDp) {
            if (hPAEntrance.aui - hPAEntrance.aug > 6) {
                return new HPAGraphNode[]{this.u(hPAEntrance.aug, hPAEntrance.aDq, hPAEntrance.auh), this.u(hPAEntrance.aui, hPAEntrance.aDq, hPAEntrance.auh)};
            }
            if (hPAEntrance.auj - hPAEntrance.auh > 6) {
                return new HPAGraphNode[]{this.u(hPAEntrance.aug, hPAEntrance.aDq, hPAEntrance.auh), this.u(hPAEntrance.aug, hPAEntrance.aDq, hPAEntrance.auj)};
            }
            int n2 = (int)(hPAEntrance.aug == hPAEntrance.aui ? (double)hPAEntrance.aug : Math.floor((double)(hPAEntrance.aug + hPAEntrance.aui) / 2.0));
            int n3 = (int)(hPAEntrance.auh == hPAEntrance.auj ? (double)hPAEntrance.auh : Math.floor((double)(hPAEntrance.auh + hPAEntrance.auj) / 2.0));
            return new HPAGraphNode[]{this.u(n2, hPAEntrance.aDq, n3)};
        }
        int n4 = (int)Math.floor((double)(hPAEntrance.aug + hPAEntrance.aui) / 2.0);
        int n5 = (int)Math.floor((double)(hPAEntrance.aDq + hPAEntrance.aDp) / 2.0);
        int n6 = (int)Math.floor((double)(hPAEntrance.auh + hPAEntrance.auj) / 2.0);
        return new HPAGraphNode[]{this.u(n4, n5, n6)};
    }

    private void a(HPAGraphNode hPAGraphNode) {
        long l2 = HPACluster.w(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm);
        HPAGraphNode hPAGraphNode2 = (HPAGraphNode)this.aCZ.put(l2, (Object)hPAGraphNode);
        if (hPAGraphNode2 != null) {
            throw new IllegalStateException();
        }
        this.aCY.add(hPAGraphNode);
    }

    public void h(List<HPACluster> list) {
        for (HPACluster object : list) {
            for (HPAGraphNode hPAGraphNode : object.aCY) {
                if (hPAGraphNode.aEk != this.aCT && hPAGraphNode.aEm != this.aCV && hPAGraphNode.aEl != this.aCU && hPAGraphNode.aEk != this.aCT + this.aCS - 1 && hPAGraphNode.aEm != this.aCV + this.aCS - 1 && hPAGraphNode.aEl != this.aCU + this.aCR - 1) continue;
                this.a(hPAGraphNode);
                for (HPAGraphEdge hPAGraphEdge : hPAGraphNode.M(this.level - 1)) {
                    if (hPAGraphEdge.aEh != HPAGraphEdge$EdgeType.INTER) continue;
                    hPAGraphEdge.aEf.a(this.level, hPAGraphEdge.aEg, hPAGraphEdge.aEh, hPAGraphEdge.aEi);
                }
            }
        }
        for (int i2 = 0; i2 < this.aCY.size(); ++i2) {
            HPAGraphNode hPAGraphNode = this.aCY.get(i2);
            Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
            for (int i3 = i2 + 1; i3 < this.aCY.size(); ++i3) {
                HPAGraphNode hPAGraphNode2 = this.aCY.get(i3);
                HPAGraphNode hPAGraphNode3 = (HPAGraphNode)long2ObjectOpenHashMap.put(HPACluster.w(hPAGraphNode2.aEk, hPAGraphNode2.aEl, hPAGraphNode2.aEm), (Object)hPAGraphNode2);
                if (hPAGraphNode3 == null) continue;
                throw new IllegalStateException();
            }
            if (long2ObjectOpenHashMap.isEmpty()) continue;
            this.b(hPAGraphNode, (Long2ObjectOpenHashMap<HPAGraphNode>)long2ObjectOpenHashMap);
        }
    }

    public void a(HPACluster hPACluster, HPACluster$Direction hPACluster$Direction) {
        HPAEntrance hPAEntrance = null;
        switch (hPACluster$Direction.ordinal()) {
            case 1: {
                int n2;
                int n3;
                for (n3 = 0; n3 < this.aCR; ++n3) {
                    for (n2 = 0; n2 < this.aCS; ++n2) {
                        if (this.v(this.aCS - 1, n3, n2) && hPACluster.v(0, n3, n2)) {
                            if (hPAEntrance == null) {
                                hPAEntrance = new HPAEntrance();
                                hPAEntrance.aDq = hPAEntrance.aDp = n3;
                                hPAEntrance.aug = hPAEntrance.aui = this.aCS - 1;
                                hPAEntrance.auh = n2;
                            }
                            hPAEntrance.auj = n2;
                            continue;
                        }
                        if (hPAEntrance == null) continue;
                        this.a(hPACluster, hPAEntrance, 0, 0, hPAEntrance.aDq, hPAEntrance.aDp, hPAEntrance.auh, hPAEntrance.auj);
                        hPAEntrance = null;
                    }
                    if (hPAEntrance == null) continue;
                    this.a(hPACluster, hPAEntrance, 0, 0, hPAEntrance.aDq, hPAEntrance.aDp, hPAEntrance.auh, hPAEntrance.auj);
                    hPAEntrance = null;
                }
                for (n3 = 0; n3 < this.aCR; ++n3) {
                    for (n2 = 0; n2 < this.aCS; ++n2) {
                        int n4;
                        HPAGraphNode hPAGraphNode;
                        if (!this.v(this.aCS - 1, n3, n2)) continue;
                        int n5 = n3 + 1;
                        if (n5 < this.aCR && hPACluster.v(0, n5, n2)) {
                            HPAGraphNode hPAGraphNode2 = this.u(this.aCS - 1, n3, n2);
                            hPAGraphNode = hPACluster.u(0, n5, n2);
                            hPAGraphNode2.a(this.level, hPAGraphNode, HPAGraphEdge$EdgeType.INTER, aDd);
                        }
                        if ((n4 = n3 - 1) < 0 || !hPACluster.v(0, n4, n2)) continue;
                        hPAGraphNode = this.u(this.aCS - 1, n3, n2);
                        HPAGraphNode hPAGraphNode3 = hPACluster.u(0, n4, n2);
                        hPAGraphNode.a(this.level, hPAGraphNode3, HPAGraphEdge$EdgeType.INTER, aDd);
                    }
                }
                break;
            }
            case 5: {
                int n6;
                int n7;
                for (n7 = 0; n7 < this.aCR; ++n7) {
                    for (n6 = 0; n6 < this.aCS; ++n6) {
                        if (this.v(0, n7, n6) && hPACluster.v(this.aCS - 1, n7, n6)) {
                            if (hPAEntrance == null) {
                                hPAEntrance = new HPAEntrance();
                                hPAEntrance.aDq = hPAEntrance.aDp = n7;
                                hPAEntrance.aui = 0;
                                hPAEntrance.aug = 0;
                                hPAEntrance.auh = n6;
                            }
                            hPAEntrance.auj = n6;
                            continue;
                        }
                        if (hPAEntrance == null) continue;
                        this.a(hPACluster, hPAEntrance, this.aCS - 1, this.aCS - 1, hPAEntrance.aDq, hPAEntrance.aDp, hPAEntrance.auh, hPAEntrance.auj);
                        hPAEntrance = null;
                    }
                    if (hPAEntrance == null) continue;
                    this.a(hPACluster, hPAEntrance, this.aCS - 1, this.aCS - 1, hPAEntrance.aDq, hPAEntrance.aDp, hPAEntrance.auh, hPAEntrance.auj);
                    hPAEntrance = null;
                }
                for (n7 = 0; n7 < this.aCR; ++n7) {
                    for (n6 = 0; n6 < this.aCS; ++n6) {
                        int n8;
                        HPAGraphNode hPAGraphNode;
                        if (!this.v(0, n7, n6)) continue;
                        int n9 = n7 + 1;
                        if (n9 < this.aCR && hPACluster.v(this.aCS - 1, n9, n6)) {
                            HPAGraphNode hPAGraphNode4 = this.u(0, n7, n6);
                            hPAGraphNode = hPACluster.u(this.aCS - 1, n9, n6);
                            hPAGraphNode4.a(this.level, hPAGraphNode, HPAGraphEdge$EdgeType.INTER, aDd);
                        }
                        if ((n8 = n7 - 1) < 0 || !hPACluster.v(this.aCS - 1, n8, n6)) continue;
                        hPAGraphNode = this.u(0, n7, n6);
                        HPAGraphNode hPAGraphNode5 = hPACluster.u(this.aCS - 1, n8, n6);
                        hPAGraphNode.a(this.level, hPAGraphNode5, HPAGraphEdge$EdgeType.INTER, aDd);
                    }
                }
                break;
            }
            case 2: {
                int n10;
                int n11;
                for (n11 = 0; n11 < this.aCR; ++n11) {
                    for (n10 = 0; n10 < this.aCS; ++n10) {
                        if (this.v(n10, n11, this.aCS - 1) && hPACluster.v(n10, n11, 0)) {
                            if (hPAEntrance == null) {
                                hPAEntrance = new HPAEntrance();
                                hPAEntrance.aDq = hPAEntrance.aDp = n11;
                                hPAEntrance.auh = hPAEntrance.auj = this.aCS - 1;
                                hPAEntrance.aug = n10;
                            }
                            hPAEntrance.aui = n10;
                            continue;
                        }
                        if (hPAEntrance == null) continue;
                        this.a(hPACluster, hPAEntrance, hPAEntrance.aug, hPAEntrance.aui, hPAEntrance.aDq, hPAEntrance.aDp, 0, 0);
                        hPAEntrance = null;
                    }
                    if (hPAEntrance == null) continue;
                    this.a(hPACluster, hPAEntrance, hPAEntrance.aug, hPAEntrance.aui, hPAEntrance.aDq, hPAEntrance.aDp, 0, 0);
                    hPAEntrance = null;
                }
                for (n11 = 0; n11 < this.aCR; ++n11) {
                    for (n10 = 0; n10 < this.aCS; ++n10) {
                        int n12;
                        HPAGraphNode hPAGraphNode;
                        if (!this.v(n10, n11, this.aCS - 1)) continue;
                        int n13 = n11 + 1;
                        if (n13 < this.aCR && hPACluster.v(n10, n13, 0)) {
                            HPAGraphNode hPAGraphNode6 = this.u(n10, n11, this.aCS - 1);
                            hPAGraphNode = hPACluster.u(n10, n13, 0);
                            hPAGraphNode6.a(this.level, hPAGraphNode, HPAGraphEdge$EdgeType.INTER, aDd);
                        }
                        if ((n12 = n11 - 1) < 0 || !hPACluster.v(n10, n12, 0)) continue;
                        hPAGraphNode = this.u(n10, n11, this.aCS - 1);
                        HPAGraphNode hPAGraphNode7 = hPACluster.u(n10, n12, 0);
                        hPAGraphNode.a(this.level, hPAGraphNode7, HPAGraphEdge$EdgeType.INTER, aDd);
                    }
                }
                break;
            }
            case 3: {
                int n14;
                int n15;
                for (n15 = 0; n15 < this.aCR; ++n15) {
                    for (n14 = 0; n14 < this.aCS; ++n14) {
                        if (this.v(n14, n15, 0) && hPACluster.v(n14, n15, this.aCS - 1)) {
                            if (hPAEntrance == null) {
                                hPAEntrance = new HPAEntrance();
                                hPAEntrance.aDq = hPAEntrance.aDp = n15;
                                hPAEntrance.auj = 0;
                                hPAEntrance.auh = 0;
                                hPAEntrance.aug = n14;
                            }
                            hPAEntrance.aui = n14;
                            continue;
                        }
                        if (hPAEntrance == null) continue;
                        this.a(hPACluster, hPAEntrance, hPAEntrance.aug, hPAEntrance.aui, hPAEntrance.aDq, hPAEntrance.aDp, this.aCS - 1, this.aCS - 1);
                        hPAEntrance = null;
                    }
                    if (hPAEntrance == null) continue;
                    this.a(hPACluster, hPAEntrance, hPAEntrance.aug, hPAEntrance.aui, hPAEntrance.aDq, hPAEntrance.aDp, this.aCS - 1, this.aCS - 1);
                    hPAEntrance = null;
                }
                for (n15 = 0; n15 < this.aCR; ++n15) {
                    for (n14 = 0; n14 < this.aCS; ++n14) {
                        int n16;
                        HPAGraphNode hPAGraphNode;
                        if (!this.v(n14, n15, 0)) continue;
                        int n17 = n15 + 1;
                        if (n17 < this.aCR && hPACluster.v(n14, n17, this.aCS - 1)) {
                            HPAGraphNode hPAGraphNode8 = this.u(n14, n15, 0);
                            hPAGraphNode = hPACluster.u(n14, n17, this.aCS - 1);
                            hPAGraphNode8.a(this.level, hPAGraphNode, HPAGraphEdge$EdgeType.INTER, aDd);
                        }
                        if ((n16 = n15 - 1) < 0 || !hPACluster.v(n14, n16, this.aCS - 1)) continue;
                        hPAGraphNode = this.u(n14, n15, 0);
                        HPAGraphNode hPAGraphNode9 = hPACluster.u(n14, n16, this.aCS - 1);
                        hPAGraphNode.a(this.level, hPAGraphNode9, HPAGraphEdge$EdgeType.INTER, aDd);
                    }
                }
                break;
            }
            case 4: {
                for (int i2 = 0; i2 < this.aCS; ++i2) {
                    for (int i3 = 0; i3 < this.aCS; ++i3) {
                        if (this.v(i2, this.aCR - 1, i3) && hPACluster.v(i2, 0, i3)) {
                            if (hPAEntrance == null) {
                                hPAEntrance = new HPAEntrance();
                                hPAEntrance.aDq = hPAEntrance.aDp = this.aCR - 1;
                                hPAEntrance.aug = i2;
                                hPAEntrance.auh = i3;
                            }
                            hPAEntrance.aui = i2;
                            hPAEntrance.auj = i3;
                            continue;
                        }
                        if (hPAEntrance == null) continue;
                        this.a(hPACluster, hPAEntrance, hPAEntrance.aug, hPAEntrance.aui, 0, 0, hPAEntrance.auh, hPAEntrance.auj);
                        hPAEntrance = null;
                    }
                }
                if (hPAEntrance == null) break;
                this.a(hPACluster, hPAEntrance, hPAEntrance.aug, hPAEntrance.aui, 0, 0, hPAEntrance.auh, hPAEntrance.auj);
                break;
            }
            case 0: {
                for (int i4 = 0; i4 < this.aCS; ++i4) {
                    for (int i5 = 0; i5 < this.aCS; ++i5) {
                        if (this.v(i4, 0, i5) && hPACluster.v(i4, this.aCR - 1, i5)) {
                            if (hPAEntrance == null) {
                                hPAEntrance = new HPAEntrance();
                                hPAEntrance.aDp = 0;
                                hPAEntrance.aDq = 0;
                                hPAEntrance.aug = i4;
                                hPAEntrance.auh = i5;
                            }
                            hPAEntrance.aui = i4;
                            hPAEntrance.auj = i5;
                            continue;
                        }
                        if (hPAEntrance == null) continue;
                        this.a(hPACluster, hPAEntrance, hPAEntrance.aug, hPAEntrance.aui, this.aCR - 1, this.aCR - 1, hPAEntrance.auh, hPAEntrance.auj);
                        hPAEntrance = null;
                    }
                }
                if (hPAEntrance == null) break;
                this.a(hPACluster, hPAEntrance, hPAEntrance.aug, hPAEntrance.aui, this.aCR - 1, this.aCR - 1, hPAEntrance.auh, hPAEntrance.auj);
            }
        }
    }

    public void a(HPACluster hPACluster, int n2, int n3, float f2) {
        int n4 = n2 > 0 ? this.aCS - 1 : 0;
        int n5 = n3 > 0 ? this.aCS - 1 : 0;
        int n6 = n2 > 0 ? 0 : hPACluster.aCS - 1;
        int n7 = n3 > 0 ? 0 : hPACluster.aCS - 1;
        for (int i2 = 0; i2 < this.aCR; ++i2) {
            if (!this.v(n4, i2, n5) || !hPACluster.v(n6, i2, n7)) continue;
            HPAGraphNode hPAGraphNode = this.u(n4, i2, n5);
            HPAGraphNode hPAGraphNode2 = hPACluster.u(n6, i2, n7);
            hPAGraphNode.a(this.level, hPAGraphNode2, HPAGraphEdge$EdgeType.INTER, f2);
        }
    }

    private void a(HPACluster hPACluster, HPAEntrance hPAEntrance, int n2, int n3, int n4, int n5, int n6, int n7) {
        HPAGraphNode[] hPAGraphNodeArray = this.a(hPAEntrance);
        HPAEntrance hPAEntrance2 = new HPAEntrance();
        hPAEntrance2.aug = n2;
        hPAEntrance2.aui = n3;
        hPAEntrance2.aDq = n4;
        hPAEntrance2.aDp = n5;
        hPAEntrance2.auh = n6;
        hPAEntrance2.auj = n7;
        HPAGraphNode[] hPAGraphNodeArray2 = hPACluster.a(hPAEntrance2);
        for (int i2 = 0; i2 < hPAGraphNodeArray.length; ++i2) {
            hPAGraphNodeArray[i2].a(this.level, hPAGraphNodeArray2[i2], HPAGraphEdge$EdgeType.INTER, 1.0f);
        }
    }

    public void mJ() {
        for (int i2 = 0; i2 < this.aCY.size(); ++i2) {
            HPAGraphNode hPAGraphNode = this.aCY.get(i2);
            Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
            for (int i3 = i2 + 1; i3 < this.aCY.size(); ++i3) {
                HPAGraphNode hPAGraphNode2 = this.aCY.get(i3);
                HPAGraphNode hPAGraphNode3 = (HPAGraphNode)long2ObjectOpenHashMap.put(HPACluster.w(hPAGraphNode2.aEk, hPAGraphNode2.aEl, hPAGraphNode2.aEm), (Object)hPAGraphNode2);
                if (hPAGraphNode3 == null) continue;
                throw new IllegalStateException();
            }
            if (long2ObjectOpenHashMap.isEmpty()) continue;
            this.a(hPAGraphNode, (Long2ObjectOpenHashMap<HPAGraphNode>)long2ObjectOpenHashMap);
        }
        this.aCX = true;
    }

    private void a(HPAGraphNode hPAGraphNode, Long2ObjectOpenHashMap<HPAGraphNode> long2ObjectOpenHashMap) {
        Long2FloatOpenHashMap long2FloatOpenHashMap = new Long2FloatOpenHashMap();
        long2FloatOpenHashMap.defaultReturnValue(Float.POSITIVE_INFINITY);
        PriorityQueue<HPACluster$IntraFrontierNode> priorityQueue = new PriorityQueue<HPACluster$IntraFrontierNode>();
        long l2 = HPACluster.w(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm);
        long2FloatOpenHashMap.put(l2, 0.0f);
        priorityQueue.add(new HPACluster$IntraFrontierNode(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm, 0.0f));
        while (!priorityQueue.isEmpty() && !long2ObjectOpenHashMap.isEmpty()) {
            HPACluster$IntraFrontierNode hPACluster$IntraFrontierNode = (HPACluster$IntraFrontierNode)priorityQueue.poll();
            long l3 = HPACluster.w(hPACluster$IntraFrontierNode.aDm, hPACluster$IntraFrontierNode.aDn, hPACluster$IntraFrontierNode.aDo);
            if (hPACluster$IntraFrontierNode.aDl > long2FloatOpenHashMap.get(l3)) continue;
            HPAGraphNode hPAGraphNode2 = (HPAGraphNode)long2ObjectOpenHashMap.remove(l3);
            if (hPAGraphNode2 != null) {
                hPAGraphNode.a(this.level, hPAGraphNode2, HPAGraphEdge$EdgeType.INTRA, hPACluster$IntraFrontierNode.aDl);
                if (long2ObjectOpenHashMap.isEmpty()) break;
            }
            for (int i2 = 0; i2 < aDc.length; ++i2) {
                long l4;
                float f2;
                int n2 = hPACluster$IntraFrontierNode.aDm + aDc[i2][0];
                int n3 = hPACluster$IntraFrontierNode.aDn + aDc[i2][1];
                int n4 = hPACluster$IntraFrontierNode.aDo + aDc[i2][2];
                if (n2 < this.aCT || n2 >= this.aCT + this.aCS || n3 < this.aCU || n3 >= this.aCU + this.aCR || n4 < this.aCV || n4 >= this.aCV + this.aCS || !this.v(n2 - this.aCT, n3 - this.aCU, n4 - this.aCV) || (f2 = hPACluster$IntraFrontierNode.aDl + aDb[i2]) >= long2FloatOpenHashMap.get(l4 = HPACluster.w(n2, n3, n4))) continue;
                long2FloatOpenHashMap.put(l4, f2);
                priorityQueue.add(new HPACluster$IntraFrontierNode(n2, n3, n4, f2));
            }
        }
    }

    private void b(HPAGraphNode hPAGraphNode, Long2ObjectOpenHashMap<HPAGraphNode> long2ObjectOpenHashMap) {
        Long2FloatOpenHashMap long2FloatOpenHashMap = new Long2FloatOpenHashMap();
        long2FloatOpenHashMap.defaultReturnValue(Float.POSITIVE_INFINITY);
        PriorityQueue<HPACluster$GraphFrontierNode> priorityQueue = new PriorityQueue<HPACluster$GraphFrontierNode>();
        long l2 = HPACluster.w(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm);
        long2FloatOpenHashMap.put(l2, 0.0f);
        priorityQueue.add(new HPACluster$GraphFrontierNode(hPAGraphNode, 0.0f));
        while (!priorityQueue.isEmpty() && !long2ObjectOpenHashMap.isEmpty()) {
            HPACluster$GraphFrontierNode hPACluster$GraphFrontierNode = (HPACluster$GraphFrontierNode)priorityQueue.poll();
            long l3 = HPACluster.w(hPACluster$GraphFrontierNode.aDk.aEk, hPACluster$GraphFrontierNode.aDk.aEl, hPACluster$GraphFrontierNode.aDk.aEm);
            if (hPACluster$GraphFrontierNode.aDj > long2FloatOpenHashMap.get(l3)) continue;
            HPAGraphNode hPAGraphNode2 = (HPAGraphNode)long2ObjectOpenHashMap.remove(l3);
            if (hPAGraphNode2 != null) {
                hPAGraphNode.a(this.level, hPAGraphNode2, HPAGraphEdge$EdgeType.INTRA, hPACluster$GraphFrontierNode.aDj);
                if (long2ObjectOpenHashMap.isEmpty()) break;
            }
            for (HPAGraphEdge hPAGraphEdge : hPACluster$GraphFrontierNode.aDk.M(this.level - 1)) {
                float f2 = hPACluster$GraphFrontierNode.aDj + hPAGraphEdge.aEi;
                long l4 = HPACluster.w(hPAGraphEdge.aEg.aEk, hPAGraphEdge.aEg.aEl, hPAGraphEdge.aEg.aEm);
                if (f2 >= long2FloatOpenHashMap.get(l4)) continue;
                long2FloatOpenHashMap.put(l4, f2);
                priorityQueue.add(new HPACluster$GraphFrontierNode(hPAGraphEdge.aEg, f2));
            }
        }
    }

    public boolean a(HPACluster hPACluster) {
        return this.aCT + this.aCS > hPACluster.aCT && this.aCU + this.aCR > hPACluster.aCU && this.aCV + this.aCS > hPACluster.aCV && hPACluster.aCT >= this.aCT && hPACluster.aCU >= this.aCU && hPACluster.aCV >= this.aCV;
    }

    public boolean t(int n2, int n3, int n4) {
        return n2 >= this.aCT && n2 < this.aCT + this.aCS && n3 >= this.aCU && n3 < this.aCU + this.aCR && n4 >= this.aCV && n4 < this.aCV + this.aCS;
    }

    private HPAGraphNode u(int n2, int n3, int n4) {
        long l2 = HPACluster.w(this.aCT + n2, this.aCU + n3, this.aCV + n4);
        HPAGraphNode hPAGraphNode = (HPAGraphNode)this.aCZ.get(l2);
        if (hPAGraphNode != null) {
            return hPAGraphNode;
        }
        HPAGraphNode hPAGraphNode2 = new HPAGraphNode(this.aCT + n2, this.aCU + n3, this.aCV + n4);
        this.a(hPAGraphNode2);
        if (this.aCX) {
            Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
            for (HPAGraphNode hPAGraphNode3 : this.aCY) {
                HPAGraphNode hPAGraphNode4;
                if (hPAGraphNode3 == hPAGraphNode2 || (hPAGraphNode4 = (HPAGraphNode)long2ObjectOpenHashMap.put(HPACluster.w(hPAGraphNode3.aEk, hPAGraphNode3.aEl, hPAGraphNode3.aEm), (Object)hPAGraphNode3)) == null) continue;
                throw new IllegalStateException();
            }
            if (!long2ObjectOpenHashMap.isEmpty()) {
                this.a(hPAGraphNode2, (Long2ObjectOpenHashMap<HPAGraphNode>)long2ObjectOpenHashMap);
            }
        }
        return hPAGraphNode2;
    }

    public boolean mK() {
        for (int i2 = 0; i2 < this.aCS; ++i2) {
            for (int i3 = 0; i3 < this.aCR; ++i3) {
                for (int i4 = 0; i4 < this.aCS; ++i4) {
                    if (!this.v(i2, i3, i4)) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public void b(HPAGraphNode hPAGraphNode) {
        this.a(hPAGraphNode);
        Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
        for (HPAGraphNode hPAGraphNode2 : this.aCY) {
            HPAGraphNode hPAGraphNode3;
            if (hPAGraphNode2 == hPAGraphNode || (hPAGraphNode3 = (HPAGraphNode)long2ObjectOpenHashMap.put(HPACluster.w(hPAGraphNode2.aEk, hPAGraphNode2.aEl, hPAGraphNode2.aEm), (Object)hPAGraphNode2)) == null) continue;
            throw new IllegalStateException();
        }
        if (!long2ObjectOpenHashMap.isEmpty()) {
            this.a(hPAGraphNode, (Long2ObjectOpenHashMap<HPAGraphNode>)long2ObjectOpenHashMap);
        }
    }

    private boolean v(int n2, int n3, int n4) {
        int n5 = (n3 * this.aCS + n4) * this.aCS + n2;
        byte by2 = this.aDa[n5];
        if (by2 == -1) {
            this.aDa[n5] = by2 = (byte)(this.aCW.x(this.aCT + n2, this.aCU + n3, this.aCV + n4) ? 1 : 0);
        }
        return by2 == 1;
    }

    public void a(HPAGraphNode ... hPAGraphNodeArray) {
        for (HPAGraphNode hPAGraphNode : hPAGraphNodeArray) {
            List<List<HPAGraphEdge>> list = hPAGraphNode.aEj;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                List<HPAGraphEdge> list2 = list.get(i2);
                for (HPAGraphEdge hPAGraphEdge2 : list2) {
                    if (i2 >= hPAGraphEdge2.aEg.aEj.size()) continue;
                    hPAGraphEdge2.aEg.aEj.get(i2).removeIf(hPAGraphEdge -> hPAGraphEdge.aEg == hPAGraphNode);
                }
                list2.clear();
            }
            this.c(hPAGraphNode);
        }
    }

    private void c(HPAGraphNode hPAGraphNode) {
        this.aCY.remove(hPAGraphNode);
        this.aCZ.remove(HPACluster.w(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm));
    }

    public String toString() {
        return aDe + this.level + aDf + this.aCT + aDg + this.aCU + aDg + this.aCV + aDh + (this.aCT + this.aCS - 1) + aDg + (this.aCU + this.aCR - 1) + aDg + (this.aCV + this.aCS - 1) + aDi;
    }

    private static long w(int n2, int n3, int n4) {
        return ((long)n2 & 0x3FFFFFFL) << 34 | ((long)n4 & 0x3FFFFFFL) << 8 | (long)n3 & 0xFFL;
    }

    static {
        int n2;
        int n3;
        aDe = nL.h("Ujg=", -1386032696);
        aDf = nL.h("Bg8O", 1691201867);
        aDg = nL.h("Ig==", -1866477894);
        aDh = nL.h("tbJPSA==", 747448828);
        aDi = nL.h("DQ==", -409755879);
        aDd = (float)Math.sqrt(2.0);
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
        aDc = nArray;
        float[] fArray = new float[aDc.length];
        for (n3 = 0; n3 < aDc.length; ++n3) {
            n2 = aDc[n3][0];
            int n5 = aDc[n3][1];
            int n6 = aDc[n3][2];
            fArray[n3] = (float)Math.sqrt(n2 * n2 + n5 * n5 + n6 * n6);
        }
        aDb = fArray;
    }
}

