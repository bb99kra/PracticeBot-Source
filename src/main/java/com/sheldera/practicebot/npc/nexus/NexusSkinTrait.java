/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.practicebot.x.uo;

final class NexusSkinTrait
implements uo {
    private final SkinTrait delegate;

    NexusSkinTrait(SkinTrait skinTrait) {
        this.delegate = skinTrait;
    }

    @Override
    public void setFetchDefaultSkin(boolean bl2) {
        this.delegate.setFetchDefaultSkin(bl2);
    }

    @Override
    public void setShouldUpdateSkins(boolean bl2) {
        this.delegate.setShouldUpdateSkins(bl2);
    }

    @Override
    public void setSkinName(String string) {
        this.delegate.setSkinName(string);
    }

    @Override
    public void setSkinPersistent(String string, String string2, String string3) {
        this.delegate.setSkinPersistent(string, string2, string3);
    }
}

