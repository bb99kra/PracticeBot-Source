/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar;

import com.sheldera.nexusnpc.api.astar.AStarGoal;
import com.sheldera.nexusnpc.api.astar.AStarMachine$AStarState;
import com.sheldera.nexusnpc.api.astar.AStarNode;
import com.sheldera.nexusnpc.api.astar.AStarStorage;
import com.sheldera.nexusnpc.api.astar.PackedAStarStorage;
import com.sheldera.nexusnpc.api.astar.Plan;
import com.sheldera.nexusnpc.api.astar.SimpleAStarStorage;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import java.util.Objects;
import java.util.function.Supplier;

public class AStarMachine<N extends AStarNode, P extends Plan> {
    private Supplier<AStarStorage> atb;

    private AStarMachine(Supplier<AStarStorage> supplier) {
        this.atb = supplier;
    }

    private void a(AStarGoal<N> aStarGoal, N n2, N n3) {
        float f2 = ((AStarNode)n2).atf + aStarGoal.a(n2, n3);
        float f3 = aStarGoal.b(n3);
        ((AStarNode)n3).atf = f2;
        ((AStarNode)n3).atg = f3;
    }

    private AStarStorage a(AStarGoal<N> aStarGoal, N n2) {
        AStarStorage aStarStorage = this.atb.get();
        aStarStorage.f((AStarNode)n2);
        ((AStarNode)n2).atf = aStarGoal.a(n2);
        ((AStarNode)n2).atg = 0.0f;
        return aStarStorage;
    }

    public AStarMachine$AStarState<N> b(AStarGoal<N> aStarGoal, N n2) {
        return new AStarMachine$AStarState<N>(aStarGoal, n2, this.a(aStarGoal, n2));
    }

    public P a(AStarMachine$AStarState<N> aStarMachine$AStarState) {
        return this.a(aStarMachine$AStarState, -1);
    }

    public P a(AStarMachine$AStarState<N> aStarMachine$AStarState, int n2) {
        return this.a(aStarMachine$AStarState.ate, aStarMachine$AStarState.atc, aStarMachine$AStarState.atd, n2);
    }

    private P a(AStarStorage aStarStorage, AStarGoal<N> aStarGoal, N n2, int n3) {
        Objects.requireNonNull(aStarGoal);
        Objects.requireNonNull(n2);
        Objects.requireNonNull(aStarStorage);
        int n4 = 0;
        do {
            AStarNode aStarNode;
            if ((aStarNode = aStarStorage.jX()) == null) {
                return null;
            }
            if (aStarGoal.c(aStarNode)) {
                return (P)aStarNode.jS();
            }
            aStarStorage.e(aStarNode);
            for (AStarNode aStarNode2 : aStarNode.jT()) {
                this.a(aStarGoal, aStarNode, aStarNode2);
                if (!aStarStorage.g(aStarNode2)) continue;
                aStarStorage.f(aStarNode2);
                aStarNode2.ath = aStarNode;
            }
        } while (n3 < 0 || n4++ < n3);
        return null;
    }

    public P c(AStarGoal<N> aStarGoal, N n2) {
        return this.a(aStarGoal, n2, -1);
    }

    public P a(AStarGoal<N> aStarGoal, N n2, int n3) {
        return this.a(this.a(aStarGoal, n2), aStarGoal, n2, n3);
    }

    public void i(Supplier<AStarStorage> supplier) {
        this.atb = supplier;
    }

    public static <N extends AStarNode, P extends Plan> AStarMachine<N, P> jP() {
        return AStarMachine.j(SimpleAStarStorage.atu);
    }

    public static <N extends AStarNode, P extends Plan> AStarMachine<N, P> j(Supplier<AStarStorage> supplier) {
        return new AStarMachine<N, P>(supplier);
    }

    public static <N extends VectorNode, P extends Plan> AStarMachine<N, P> jQ() {
        return AStarMachine.j(PackedAStarStorage.atm);
    }
}

