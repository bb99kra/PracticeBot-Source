/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.astar.Agent;
import com.sheldera.nexusnpc.api.astar.Plan;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path$PathEntry;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

public class Path
implements Plan {
    List<Block> avM;
    int index = 0;
    final Path$PathEntry[] avN;

    public Path(Collection<Vector> collection) {
        this.avN = (Path$PathEntry[])collection.stream().map(vector -> new Path$PathEntry(this, (Vector)vector, Collections.emptyList())).toArray(Path$PathEntry[]::new);
    }

    Path(Iterable<VectorNode> iterable, Vector vector) {
        VectorNode vectorNode2;
        List<Path$PathEntry> list = new ArrayList<Path$PathEntry>();
        for (VectorNode vectorNode2 : iterable) {
            if (vectorNode2.kd() != null) {
                for (Vector vector2 : vectorNode2.kd()) {
                    list.add(new Path$PathEntry(this, vector2, vectorNode2.aoP));
                }
                continue;
            }
            list.add(new Path$PathEntry(this, vectorNode2.ke().clone().add(new Vector(0.5, 0.0, 0.5)), vectorNode2.aoP));
        }
        Path$PathEntry path$PathEntry = new Path$PathEntry(this, vector, ((Path$PathEntry)list.get((int)(list.size() - 1))).avP);
        vectorNode2 = ((Path$PathEntry)list.get((int)(list.size() - 1))).avQ;
        if (vectorNode2.getBlockX() == vector.getBlockX() && vectorNode2.getBlockY() == vector.getBlockY() && vectorNode2.getBlockZ() == vector.getBlockZ()) {
            list.set(list.size() - 1, path$PathEntry);
        } else {
            list.add(path$PathEntry);
        }
        list = Path.a(list, 0.75);
        this.avN = list.toArray(new Path$PathEntry[0]);
    }

    public List<Block> b(World world) {
        return Arrays.stream(this.avN).map(path$PathEntry -> world.getBlockAt(path$PathEntry.avQ.getBlockX(), path$PathEntry.avQ.getBlockY(), path$PathEntry.avQ.getBlockZ())).collect(Collectors.toList());
    }

    public Vector ka() {
        return this.avN[this.index].avQ;
    }

    public Iterable<Vector> getPath() {
        return Iterables.transform(Arrays.asList(this.avN), path$PathEntry -> path$PathEntry.avQ);
    }

    @Override
    public boolean jY() {
        return this.index >= this.avN.length;
    }

    public void run(NPC nPC) {
        this.avN[this.index].run(nPC);
    }

    public String toString() {
        return Arrays.toString(this.avN);
    }

    @Override
    public void a(Agent agent) {
        if (this.jY()) {
            return;
        }
        this.avN[this.index++].ae((NPC)agent);
    }

    private static List<Path$PathEntry> a(List<Path$PathEntry> list, double d2) {
        if (list.size() < 3) {
            return list;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        arrayList.add(0);
        for (int i2 = 1; i2 < list.size() - 1; ++i2) {
            if (list.get((int)i2).avP == null || list.get((int)i2).avP.isEmpty()) continue;
            arrayList.add(i2);
        }
        arrayList.add(list.size() - 1);
        ArrayList<Path$PathEntry> arrayList2 = new ArrayList<Path$PathEntry>();
        for (int i3 = 0; i3 < arrayList.size() - 1; ++i3) {
            int n2 = (Integer)arrayList.get(i3);
            int n3 = (Integer)arrayList.get(i3 + 1);
            List<Path$PathEntry> list2 = list.subList(n2, n3 + 1);
            List<Path$PathEntry> list3 = Path.b(list2, d2);
            if (i3 == arrayList.size() - 2) {
                arrayList2.addAll(list3);
                continue;
            }
            arrayList2.addAll(list3.subList(0, list3.size() - 1));
        }
        return arrayList2;
    }

    private static List<Path$PathEntry> b(List<Path$PathEntry> list, double d2) {
        int n2;
        Object object;
        if (list.size() < 3) {
            return new ArrayList<Path$PathEntry>(list);
        }
        int n3 = list.size();
        boolean[] blArray = new boolean[n3];
        blArray[0] = true;
        blArray[n3 - 1] = true;
        ArrayDeque<int[]> arrayDeque = new ArrayDeque<int[]>();
        arrayDeque.push(new int[]{0, n3 - 1});
        while (!arrayDeque.isEmpty()) {
            object = (int[])arrayDeque.pop();
            n2 = object[0];
            int n4 = object[1];
            double d3 = 0.0;
            int n5 = -1;
            Vector vector = list.get((int)n2).avQ;
            Vector vector2 = list.get((int)n4).avQ;
            double d4 = vector2.getX() - vector.getX();
            double d5 = vector2.getY() - vector.getY();
            double d6 = vector2.getZ() - vector.getZ();
            double d7 = d4 * d4 + d5 * d5 + d6 * d6;
            for (int i2 = n2 + 1; i2 < n4; ++i2) {
                double d8;
                Vector vector3 = list.get((int)i2).avQ;
                if (d7 < 1.0E-9) {
                    var26_19 = vector3.getX() - vector.getX();
                    var28_20 = vector3.getY() - vector.getY();
                    var30_21 = vector3.getZ() - vector.getZ();
                    d8 = Math.sqrt(var26_19 * var26_19 + var28_20 * var28_20 + var30_21 * var30_21);
                } else {
                    double d9;
                    double d10;
                    var26_19 = vector3.getX() - vector.getX();
                    var28_20 = vector3.getY() - vector.getY();
                    double d11 = var28_20 * d6 - (var30_21 = vector3.getZ() - vector.getZ()) * d5;
                    double d12 = d11 * d11 + (d10 = var30_21 * d4 - var26_19 * d6) * d10 + (d9 = var26_19 * d5 - var28_20 * d4) * d9;
                    if (d12 <= d2 * d2 * d7) continue;
                    d8 = Math.sqrt(d12 / d7);
                }
                if (!(d8 > d3)) continue;
                d3 = d8;
                n5 = i2;
            }
            if (!(d3 > d2) || n5 == -1) continue;
            blArray[n5] = true;
            arrayDeque.push(new int[]{n2, n5});
            arrayDeque.push(new int[]{n5, n4});
        }
        object = new ArrayList();
        for (n2 = 0; n2 < n3; ++n2) {
            if (!blArray[n2]) continue;
            object.add(list.get(n2));
        }
        return object;
    }
}

