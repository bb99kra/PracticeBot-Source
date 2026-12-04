/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.Composite;
import com.sheldera.nexusnpc.api.ai.tree.Selector$1;
import com.sheldera.nexusnpc.api.ai.tree.Selector$Builder;
import com.sheldera.practicebot.x.nL;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

public class Selector
extends Composite {
    private Behavior asn;
    private final Function<List<Behavior>, Behavior> asA;
    private static final Random asB;
    static final Function<List<Behavior>, Behavior> asC;
    private static final /* synthetic */ String asD;
    private static final /* synthetic */ String asE;
    private static final /* synthetic */ String asF;
    private static final /* synthetic */ String asG;

    Selector(Function<List<Behavior>, Behavior> function, Collection<Behavior> collection) {
        super(collection);
        this.asA = function;
    }

    public Behavior jK() {
        return this.asA.apply(this.jG());
    }

    public Function<List<Behavior>, Behavior> jL() {
        return this.asA;
    }

    @Override
    public void reset() {
        super.reset();
        if (this.asn != null) {
            this.c(this.asn);
        }
        this.asn = null;
    }

    @Override
    public BehaviorStatus run() {
        this.jH();
        Enum enum_ = null;
        if (this.asn == null) {
            this.asn = this.jK();
            if (this.asn == null) {
                return BehaviorStatus.FAILURE;
            }
            if (!this.asn.shouldExecute()) {
                enum_ = BehaviorStatus.FAILURE;
            }
        }
        if (enum_ == null) {
            enum_ = this.asn.run();
        }
        switch (Selector$1.asH[enum_.ordinal()]) {
            case 1: {
                this.jG().remove(this.asn);
                this.c(this.asn);
                this.asn = null;
                return BehaviorStatus.SUCCESS;
            }
            case 2: 
            case 3: {
                this.c(this.asn);
                this.asn = null;
            }
        }
        return enum_;
    }

    public String toString() {
        return asD + this.asn + asE + this.asA + asF + this.jG() + asG;
    }

    public static Selector$Builder a(Behavior ... behaviorArray) {
        return Selector.b(Arrays.asList(behaviorArray));
    }

    public static Selector$Builder b(Collection<Behavior> collection) {
        return new Selector$Builder(collection);
    }

    static {
        asD = nL.h("6kuxR+8NK7RbIWqmTJmAyQiP6Ng=", 2092432308);
        asE = nL.h("tAhIcgVqjWtKoJ7N6E/+EYG9wek=", 569555718);
        asF = nL.h("VyM5aISgqaQqtblDZsLwZHY=", -832737890);
        asG = nL.h("Cw==", 480779301);
        asB = new Random();
        asC = list -> list.isEmpty() ? null : (Behavior)list.get(asB.nextInt(list.size()));
    }
}

