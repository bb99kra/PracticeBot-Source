/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.Composite;
import com.sheldera.practicebot.x.nL;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class Sequence
extends Composite {
    private Behavior asn;
    private int asM = -1;
    private static final /* synthetic */ String asN;
    private static final /* synthetic */ String asO;
    private static final /* synthetic */ String asP;
    private static final /* synthetic */ String asQ;

    private Sequence(Behavior ... behaviorArray) {
        this(Arrays.asList(behaviorArray));
    }

    private Sequence(Collection<Behavior> collection) {
        super(collection);
    }

    @Override
    public void reset() {
        super.reset();
        this.jO();
        this.asM = -1;
    }

    private void jO() {
        this.c(this.asn);
        this.asn = null;
    }

    @Override
    public BehaviorStatus run() {
        BehaviorStatus behaviorStatus;
        this.jH();
        List<Behavior> list = this.jG();
        if (this.asn == null && (behaviorStatus = this.f(list)) != BehaviorStatus.RUNNING) {
            this.jO();
            return behaviorStatus;
        }
        behaviorStatus = this.asn.run();
        switch (behaviorStatus) {
            case FAILURE: {
                this.jO();
                return BehaviorStatus.FAILURE;
            }
            case RESET_AND_REMOVE: {
                list.remove(this.asM--);
                return this.f(list);
            }
            case SUCCESS: {
                this.jO();
                return this.f(list);
            }
        }
        return behaviorStatus;
    }

    private BehaviorStatus f(List<Behavior> list) {
        if (++this.asM >= list.size()) {
            return BehaviorStatus.SUCCESS;
        }
        this.asn = list.get(this.asM);
        if (!this.asn.shouldExecute()) {
            this.jO();
            return BehaviorStatus.FAILURE;
        }
        return BehaviorStatus.RUNNING;
    }

    public String toString() {
        return asN + this.asn + asO + this.asM + asP + this.jG() + asQ;
    }

    public static Sequence b(Behavior ... behaviorArray) {
        return Sequence.c(Arrays.asList(behaviorArray));
    }

    public static Sequence c(Collection<Behavior> collection) {
        return new Sequence(collection);
    }

    static {
        asN = nL.h("nJViNx5YHcMIb4jiLp+xsvP3u7U=", 965289475);
        asO = nL.h("WIQQHiN+4U7RyWpPrRXo7+I=", -1536402965);
        asP = nL.h("pUNlEo/D7eKREL0KKsnraaE=", 315438031);
        asQ = nL.h("gQ==", -559004109);
    }
}

