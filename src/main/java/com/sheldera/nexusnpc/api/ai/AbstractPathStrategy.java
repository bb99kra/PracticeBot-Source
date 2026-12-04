/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;

public abstract class AbstractPathStrategy
implements PathStrategy {
    private CancelReason cancelReason;
    private final TargetType type;

    public AbstractPathStrategy(TargetType targetType) {
        this.type = targetType;
    }

    @Override
    public void clearCancelReason() {
        this.cancelReason = null;
    }

    @Override
    public CancelReason getCancelReason() {
        return this.cancelReason;
    }

    @Override
    public TargetType getTargetType() {
        return this.type;
    }

    protected void setCancelReason(CancelReason cancelReason) {
        this.cancelReason = cancelReason;
    }
}

