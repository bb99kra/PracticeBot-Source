/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.practicebot.x.gh;
import java.util.Arrays;
import java.util.Iterator;

class gj
implements Iterator<NPCRegistry> {
    Iterator<NPCRegistry> aTj;
    final /* synthetic */ gh aTk;

    gj(gh gh2) {
        this.aTk = gh2;
    }

    @Override
    public boolean hasNext() {
        return this.aTj == null ? true : this.aTj.hasNext();
    }

    public NPCRegistry pu() {
        if (this.aTj == null) {
            this.aTj = Iterables.concat(this.aTk.aRH.values(), this.aTk.aRs, Arrays.asList(this.aTk.aRJ)).iterator();
            return this.aTk.aRz;
        }
        return this.aTj.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override
    public /* synthetic */ Object next() {
        return this.pu();
    }
}

