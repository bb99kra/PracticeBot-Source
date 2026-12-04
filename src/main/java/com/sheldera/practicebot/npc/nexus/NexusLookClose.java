/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.practicebot.x.uc;

final class NexusLookClose
implements uc {
    private final LookClose delegate;

    NexusLookClose(LookClose lookClose) {
        this.delegate = lookClose;
    }

    @Override
    public void lookClose(boolean bl2) {
        this.delegate.lookClose(bl2);
    }

    @Override
    public void setRange(float f2) {
        this.delegate.setRange(f2);
    }

    @Override
    public void setRealisticLooking(boolean bl2) {
        this.delegate.setRealisticLooking(bl2);
    }

    @Override
    public void setRandomLook(boolean bl2) {
        this.delegate.setRandomLook(bl2);
    }
}

