/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.BlockVector
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.astar.AStarNode;
import com.sheldera.nexusnpc.api.astar.Plan;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$AdditionalNeighbourGenerator;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$ReplacementNeighbourGenerator;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$StandableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint$PathCallback;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorGoal;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode$PathInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.util.BlockVector;
import org.bukkit.util.Vector;

public class VectorNode
extends AStarNode
implements PathPoint {
    private float awa = -1.0f;
    List<PathPoint$PathCallback> aoP;
    private final VectorNode$PathInfo awb;
    Vector awc;
    Vector awd;
    List<Vector> awe;
    private static final float awf = 1.01f;

    public VectorNode(VectorGoal vectorGoal, Location location, BlockSource blockSource, NavigatorParameters navigatorParameters) {
        this(null, (Vector)new BlockVector(location.getBlockX(), location.getBlockY(), location.getBlockZ()), new VectorNode$PathInfo(blockSource, navigatorParameters, vectorGoal));
    }

    public VectorNode(VectorNode vectorNode, Vector vector, VectorNode$PathInfo vectorNode$PathInfo) {
        super(vectorNode);
        this.awc = vector;
        this.awb = vectorNode$PathInfo;
    }

    @Override
    public void a(PathPoint$PathCallback pathPoint$PathCallback) {
        if (this.aoP == null) {
            this.aoP = new ArrayList<PathPoint$PathCallback>();
        }
        this.aoP.add(pathPoint$PathCallback);
    }

    @Override
    public Plan jS() {
        return new Path(this.jW(), this.awb.awh.kg());
    }

    public VectorNode s(int n2, int n3, int n4) {
        return new VectorNode(this, (Vector)new BlockVector(n2, n3, n4), this.awb);
    }

    @Override
    public PathPoint a(int n2, int n3, int n4, float f2) {
        VectorNode vectorNode = this.s(n2, n3, n4);
        vectorNode.awa = vectorNode.kh() + f2;
        return vectorNode;
    }

    public float g(Vector vector) {
        int n2 = Math.abs(this.awc.getBlockX() - vector.getBlockX());
        int n3 = Math.abs(this.awc.getBlockY() - vector.getBlockY());
        int n4 = Math.abs(this.awc.getBlockZ() - vector.getBlockZ());
        return Math.max(n2, Math.max(n3, n4));
    }

    public float e(VectorNode vectorNode) {
        return this.g(vectorNode.awc);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        VectorNode vectorNode = (VectorNode)object;
        return Objects.equals(this.awc, vectorNode.awc);
    }

    private float kh() {
        if (this.awa == -1.0f) {
            this.awa = 0.0f;
            for (BlockExaminer blockExaminer : this.awb.awi.iZ()) {
                this.awa += blockExaminer.b(this.awb.awg, this);
            }
        }
        return this.awa;
    }

    @Override
    public Vector kb() {
        return this.awb.awh.kg();
    }

    @Override
    public Iterable<AStarNode> jT() {
        List<PathPoint> list = null;
        for (BlockExaminer blockExaminer : this.awb.awi.iZ()) {
            if (!(blockExaminer instanceof BlockExaminer$ReplacementNeighbourGenerator)) continue;
            list = ((BlockExaminer$ReplacementNeighbourGenerator)blockExaminer).d(this.awb.awg, this);
            break;
        }
        if (list == null) {
            list = this.d(this.awb.awg, this);
        }
        for (BlockExaminer blockExaminer : this.awb.awi.iZ()) {
            if (!(blockExaminer instanceof BlockExaminer$AdditionalNeighbourGenerator)) continue;
            ((BlockExaminer$AdditionalNeighbourGenerator)blockExaminer).a(this.awb.awg, this, list);
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (PathPoint pathPoint : list) {
            if (!this.a(pathPoint)) continue;
            arrayList.add((AStarNode)((Object)pathPoint));
        }
        return arrayList;
    }

    public List<PathPoint> d(BlockSource blockSource, PathPoint pathPoint) {
        return this.a(blockSource, pathPoint, true);
    }

    public List<PathPoint> a(BlockSource blockSource, PathPoint pathPoint, boolean bl2) {
        ArrayList<PathPoint> arrayList = new ArrayList<PathPoint>(26);
        for (int i2 = -1; i2 <= 1; ++i2) {
            for (int i3 = -1; i3 <= 1; ++i3) {
                int n2 = this.awc.getBlockY() + i3;
                if (!blockSource.B(n2)) continue;
                for (int i4 = -1; i4 <= 1; ++i4) {
                    if (i2 == 0 && i3 == 0 && i4 == 0 || bl2 && i2 != 0 && i4 != 0 && (!this.a(pathPoint.r(this.awc.getBlockX() + i2, n2, this.awc.getBlockZ())) || !this.a(pathPoint.r(this.awc.getBlockX(), n2, this.awc.getBlockZ() + i4)))) continue;
                    arrayList.add(pathPoint.r(this.awc.getBlockX() + i2, n2, this.awc.getBlockZ() + i4));
                }
            }
        }
        return arrayList;
    }

    @Override
    public PathPoint kc() {
        return (PathPoint)((Object)this.jU());
    }

    @Override
    public List<Vector> kd() {
        return this.awe;
    }

    @Override
    public Vector ke() {
        if (this.awd == null) {
            this.awd = this.awc.clone();
        }
        return this.awd.setX(this.awc.getBlockX()).setY(this.awc.getBlockY()).setZ(this.awc.getBlockZ());
    }

    @Override
    public int hashCode() {
        return 31 + (this.awc == null ? 0 : this.awc.hashCode());
    }

    public float h(Vector vector) {
        return (this.g(vector) + this.kh()) * 1.01f;
    }

    private boolean a(PathPoint pathPoint) {
        boolean bl2 = false;
        BlockExaminer blockExaminer = null;
        for (BlockExaminer blockExaminer2 : this.awb.awi.iZ()) {
            BlockExaminer$StandableState object = blockExaminer2.a(this.awb.awg, pathPoint);
            if (object != BlockExaminer$StandableState.STANDABLE) continue;
            bl2 = true;
            if (blockExaminer2.c(this.awb.awg, pathPoint) == BlockExaminer$PassableState.PASSABLE) {
                return true;
            }
            blockExaminer = blockExaminer2;
            break;
        }
        if (!bl2) {
            return false;
        }
        boolean bl3 = false;
        for (BlockExaminer blockExaminer2 : this.awb.awi.iZ()) {
            BlockExaminer$PassableState blockExaminer$PassableState;
            if (blockExaminer2 == blockExaminer || (blockExaminer$PassableState = blockExaminer2.c(this.awb.awg, pathPoint)) != BlockExaminer$PassableState.PASSABLE) continue;
            bl3 = true;
            break;
        }
        return bl3;
    }

    @Override
    public void g(List<Vector> list) {
        this.awe = list;
    }

    @Override
    public void f(Vector vector) {
        this.awc = vector;
    }

    @Override
    public /* synthetic */ PathPoint r(int n2, int n3, int n4) {
        return this.s(n2, n3, n4);
    }
}

