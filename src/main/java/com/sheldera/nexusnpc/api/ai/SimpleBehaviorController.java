/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.BehaviorController;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.Selector;

public class SimpleBehaviorController
implements BehaviorController {
    private boolean apk;
    private boolean apl;
    private final Selector apm = Selector.a(new Behavior[0]).jM();

    @Override
    public void a(Behavior behavior) {
        this.apm.a(behavior);
    }

    @Override
    public void clear() {
        this.apm.reset();
        this.apm.jG().clear();
        this.apk = false;
    }

    @Override
    public boolean iH() {
        return this.apl;
    }

    @Override
    public void b(Behavior behavior) {
        this.apm.b(behavior);
    }

    @Override
    public void run() {
        if (this.apl || !this.apk && !this.apm.shouldExecute()) {
            return;
        }
        this.apk = true;
        switch (this.apm.run()) {
            case FAILURE: 
            case SUCCESS: {
                this.apm.reset();
                this.apk = false;
            }
        }
    }

    @Override
    public void q(boolean bl2) {
        this.apl = bl2;
    }
}

