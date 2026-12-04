/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.hh;
import java.util.Iterator;
import java.util.UUID;

class hi
implements Iterator<NPC> {
    Iterator<NPC> bhF;
    UUID bhG;
    final /* synthetic */ hh bhH;

    hi(hh hh2) {
        this.bhH = hh2;
        this.bhF = this.bhH.bhq.values().iterator();
    }

    @Override
    public boolean hasNext() {
        return this.bhF.hasNext();
    }

    public NPC pI() {
        NPC nPC = this.bhF.next();
        if (nPC != null && nPC.iE() != null) {
            this.bhG = nPC.iE();
        }
        return nPC;
    }

    @Override
    public void remove() {
        this.bhF.remove();
        if (this.bhG != null) {
            this.bhH.bht.remove(this.bhG);
            this.bhG = null;
        }
    }

    @Override
    public /* synthetic */ Object next() {
        return this.pI();
    }
}

