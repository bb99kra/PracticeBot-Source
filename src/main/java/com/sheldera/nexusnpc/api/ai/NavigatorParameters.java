/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.AttackStrategy;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters$PathStrategyFactory;
import com.sheldera.nexusnpc.api.ai.PathfinderType;
import com.sheldera.nexusnpc.api.ai.StuckAction;
import com.sheldera.nexusnpc.api.ai.event.NavigatorCallback;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class NavigatorParameters
implements Cloneable {
    private int aoK = 20;
    private double aoL;
    private AttackStrategy aoM;
    private boolean aoN;
    private float aoO = 1.0f;
    private List<NavigatorCallback> aoP = new ArrayList<NavigatorCallback>();
    private boolean aoQ;
    private AttackStrategy aoR;
    private double aoS = -1.0;
    private double aoT = 2.0;
    private BlockExaminer[] aoU;
    private int aoV = -1;
    private NavigatorParameters$PathStrategyFactory aoW;
    private Function<Navigator, Location> aoX;
    private Function<Entity, Location> aoY;
    private double aoZ = 1.0;
    private PathfinderType apa;
    private float apb;
    private List<Runnable> apc = new ArrayList<Runnable>();
    private float apd = 1.0f;
    private int ape = -1;
    private float apf;
    private StuckAction apg;
    private int aph;
    private static final Function<Entity, Location> api = Entity::getLocation;
    private static final BlockExaminer[] apj = new BlockExaminer[0];

    public NavigatorParameters a(Runnable runnable) {
        this.apc.add(runnable);
        return this;
    }

    public NavigatorParameters a(NavigatorCallback navigatorCallback) {
        this.aoP.add(navigatorCallback);
        return this;
    }

    public int iM() {
        return this.aoK;
    }

    public NavigatorParameters x0(int n2) {
        this.aoK = n2;
        return this;
    }

    public double iN() {
        return this.aoL;
    }

    public NavigatorParameters h(double d2) {
        this.aoL = d2;
        return this;
    }

    public AttackStrategy iO() {
        return this.aoM == null ? this.aoR : this.aoM;
    }

    public void a(AttackStrategy attackStrategy) {
        this.aoM = attackStrategy;
    }

    public boolean iP() {
        return this.aoN;
    }

    public NavigatorParameters r(boolean bl2) {
        this.aoN = bl2;
        return this;
    }

    public float iQ() {
        return this.aoO;
    }

    public NavigatorParameters c(float f2) {
        this.aoO = f2;
        return this;
    }

    public Iterable<NavigatorCallback> iR() {
        return this.aoP;
    }

    public NavigatorParameters iS() {
        this.aoU = null;
        return this;
    }

    public NavigatorParameters iT() {
        try {
            NavigatorParameters navigatorParameters = (NavigatorParameters)super.clone();
            if (this.aoP instanceof ArrayList) {
                navigatorParameters.aoP = (List)((ArrayList)this.aoP).clone();
            }
            if (this.aoU != null) {
                navigatorParameters.aoU = Arrays.copyOf(this.aoU, this.aoU.length);
            }
            if (this.apc instanceof ArrayList) {
                navigatorParameters.apc = (List)((ArrayList)this.apc).clone();
            }
            return navigatorParameters;
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            return null;
        }
    }

    public boolean iU() {
        return this.aoQ;
    }

    public NavigatorParameters s(boolean bl2) {
        this.aoQ = bl2;
        return this;
    }

    public AttackStrategy iV() {
        return this.aoR;
    }

    public NavigatorParameters b(AttackStrategy attackStrategy) {
        this.aoR = attackStrategy;
        return this;
    }

    public double iW() {
        return this.aoS;
    }

    public NavigatorParameters i(double d2) {
        this.aoS = d2;
        return this;
    }

    public double iX() {
        return this.aoT;
    }

    public NavigatorParameters j(double d2) {
        this.aoT = d2;
        return this;
    }

    public Function<Entity, Location> iY() {
        return this.aoY != null ? this.aoY : api;
    }

    public NavigatorParameters b(Function<Entity, Location> function) {
        this.aoY = function;
        return this;
    }

    public NavigatorParameters a(BlockExaminer blockExaminer) {
        if (this.aoU == null) {
            this.aoU = new BlockExaminer[]{blockExaminer};
            return this;
        }
        this.aoU = Arrays.copyOf(this.aoU, this.aoU.length + 1);
        this.aoU[this.aoU.length - 1] = blockExaminer;
        return this;
    }

    public BlockExaminer[] iZ() {
        return this.aoU == null ? apj : this.aoU;
    }

    public int ja() {
        return this.aoV;
    }

    public NavigatorParameters x1(int n2) {
        this.aoV = n2;
        return this;
    }

    public boolean c(Class<? extends BlockExaminer> clazz) {
        if (this.aoU == null) {
            return false;
        }
        for (BlockExaminer blockExaminer : this.aoU) {
            if (!clazz.isAssignableFrom(blockExaminer.getClass())) continue;
            return true;
        }
        return false;
    }

    public NavigatorParameters$PathStrategyFactory jb() {
        return this.aoW;
    }

    public NavigatorParameters a(NavigatorParameters$PathStrategyFactory navigatorParameters$PathStrategyFactory) {
        this.aoW = navigatorParameters$PathStrategyFactory;
        return this;
    }

    public Function<Navigator, Location> jc() {
        return this.aoX;
    }

    public NavigatorParameters c(Function<Navigator, Location> function) {
        this.aoX = function;
        return this;
    }

    public float d(float f2) {
        return f2 * this.jh();
    }

    public double jd() {
        return this.aoZ;
    }

    public NavigatorParameters k(double d2) {
        this.aoZ = d2;
        return this;
    }

    public PathfinderType je() {
        return this.apa;
    }

    public NavigatorParameters a(PathfinderType pathfinderType) {
        this.apa = pathfinderType;
        return this;
    }

    public float jf() {
        return this.apb;
    }

    public NavigatorParameters e(float f2) {
        this.apb = f2;
        return this;
    }

    public NavigatorParameters b(Runnable runnable) {
        this.apc.remove(runnable);
        return this;
    }

    public void run() {
        for (int i2 = 0; i2 < this.apc.size(); ++i2) {
            this.apc.get(i2).run();
        }
    }

    public float jg() {
        return this.d(this.aoO);
    }

    @Deprecated
    public NavigatorParameters f(float f2) {
        this.aoO = f2;
        return this;
    }

    public float jh() {
        return this.apd;
    }

    public NavigatorParameters g(float f2) {
        this.apd = f2;
        return this;
    }

    public int ji() {
        return this.ape;
    }

    public NavigatorParameters y0(int n2) {
        this.ape = n2;
        return this;
    }

    public float jj() {
        return this.apf;
    }

    public NavigatorParameters h(float f2) {
        this.apf = f2;
        return this;
    }

    public StuckAction jk() {
        return this.apg;
    }

    public NavigatorParameters a(StuckAction stuckAction) {
        this.apg = stuckAction;
        return this;
    }

    public int jl() {
        return this.aph;
    }

    public NavigatorParameters y1(int n2) {
        this.aph = n2;
        return this;
    }

    @Deprecated
    public boolean jm() {
        return this.je() == PathfinderType.NEXUS;
    }

    @Deprecated
    public NavigatorParameters t(boolean bl2) {
        if (bl2) {
            this.a(PathfinderType.NEXUS);
        } else {
            this.a(PathfinderType.MINECRAFT);
        }
        return this;
    }

    public boolean a(Location location, Location location2) {
        return this.a(location, location2, this.iX());
    }

    public boolean a(Location location, Location location2, double d2) {
        double d3 = location.getX() - location2.getX();
        double d4 = location.getY() - location2.getY();
        double d5 = location.getZ() - location2.getZ();
        return Math.abs(d4) < 1.0 && Math.sqrt(d3 * d3 + d5 * d5) <= d2;
    }

    public boolean a(Vector vector, Vector vector2) {
        double d2 = vector.getX() - vector2.getX();
        double d3 = vector.getY() - vector2.getY();
        double d4 = vector.getZ() - vector2.getZ();
        return Math.abs(d3) < 1.0 && Math.sqrt(d2 * d2 + d4 * d4) <= this.iX();
    }

    public /* synthetic */ Object clone() {
        return this.iT();
    }
}

